package gr.hua.dit.mycitygov.core.service;

import gr.hua.dit.mycitygov.exception.BusinessRuleException;
import gr.hua.dit.mycitygov.exception.ResourceNotFoundException;
import gr.hua.dit.mycitygov.model.*;
import gr.hua.dit.mycitygov.repository.CitizenRequestRepository;
import gr.hua.dit.mycitygov.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class CitizenRequestService {

    private static final int DEFAULT_DEADLINE_DAYS = 30;

    private final CitizenRequestRepository requestRepository;
    private final UserRepository userRepository;

    public CitizenRequestService(CitizenRequestRepository requestRepository,
                                 UserRepository userRepository) {
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    /** Υποβολή νέου αιτήματος από πολίτη. Παράγεται μοναδικός αριθμός πρωτοκόλλου. */
    @Transactional
    public CitizenRequest create(Long citizenId, String title, String description, String requestType) {
        User citizen = getUser(citizenId);
        CitizenRequest request = new CitizenRequest(
                generateProtocolNumber(), title, description, requestType,
                citizen, LocalDate.now().plusDays(DEFAULT_DEADLINE_DAYS));
        return requestRepository.save(request);
    }

    /** Μόνο τα δικά μου αιτήματα. */
    @Transactional(readOnly = true)
    public List<CitizenRequest> findByCitizen(Long citizenId) {
        return requestRepository.findByCitizenIdOrderByCreatedAtDesc(citizenId);
    }

    /** Αίτημα του πολίτη. Αν ανήκει σε άλλον, συμπεριφέρεται σαν να μην υπάρχει (404). */
    @Transactional(readOnly = true)
    public CitizenRequest getOwned(Long requestId, Long citizenId) {
        return requestRepository.findByIdAndCitizenId(requestId, citizenId)
                .orElseThrow(() -> new ResourceNotFoundException("Request " + requestId + " not found"));
    }

    /** Εκπρόθεσμα αιτήματα (δεν έχουν εγκριθεί/απορριφθεί και πέρασε η προθεσμία). */
    @Transactional(readOnly = true)
    public List<CitizenRequest> findOverdue() {
        return requestRepository.findByDueDateBeforeAndStatusIn(
                LocalDate.now(), Set.of(RequestStatus.SUBMITTED, RequestStatus.IN_PROGRESS));
    }

    /**
     * Αλλαγή κατάστασης αιτήματος (ποιος επιτρέπεται να την κάνει ελέγχει το Area 2 / security). ΜΙΑ συναλλαγή με ΔΥΟ σχετιζόμενες μεταβολές:
     * (1) ενημέρωση του αιτήματος (κατάσταση + υπεύθυνος υπάλληλος) και
     * (2) εισαγωγή σχολίου τεκμηρίωσης.
     * Αν οποιοδήποτε βήμα αποτύχει (π.χ. απόρριψη χωρίς σχόλιο), γίνεται rollback ΟΛΩΝ των αλλαγών.
     */
    @Transactional
    public CitizenRequest changeStatus(Long requestId, Long employeeId,
                                       RequestStatus newStatus, String commentText) {
        User employee = getUser(employeeId);

        CitizenRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Request " + requestId + " not found"));

        validateTransition(request.getStatus(), newStatus);

        // Μεταβολή 1: το ίδιο το αίτημα
        request.setStatus(newStatus);
        request.setAssignedEmployee(employee);

        // Μεταβολή 2: σχόλιο (cascade ALL -> αποθηκεύεται μαζί με το αίτημα)
        if (newStatus == RequestStatus.REJECTED && (commentText == null || commentText.isBlank())) {
            // Εδώ γίνεται ΑΝΑΓΚΑΣΤΙΚΗ αποτυχία ΜΕΤΑ την αλλαγή status -> rollback (απόδειξη ACID/atomicity)
            throw new BusinessRuleException("A rejection must include a comment");
        }
        if (commentText != null && !commentText.isBlank()) {
            request.addComment(new RequestComment(employee, commentText));
        }

        return requestRepository.save(request);
    }

    private void validateTransition(RequestStatus from, RequestStatus to) {
        if (from.isFinal()) {
            throw new BusinessRuleException("Request is already " + from + " and cannot be modified");
        }
        boolean allowed = switch (from) {
            case SUBMITTED -> to == RequestStatus.IN_PROGRESS || to == RequestStatus.REJECTED;
            case IN_PROGRESS -> to == RequestStatus.APPROVED || to == RequestStatus.REJECTED;
            default -> false;
        };
        if (!allowed) {
            throw new BusinessRuleException("Invalid status transition: " + from + " -> " + to);
        }
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User " + userId + " not found"));
    }

    private String generateProtocolNumber() {
        return "CG-" + LocalDate.now().getYear() + "-"
                + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
}
