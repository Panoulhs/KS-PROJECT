package gr.hua.dit.mycitygov.core.service;

import gr.hua.dit.mycitygov.exception.BusinessRuleException;
import gr.hua.dit.mycitygov.exception.ResourceNotFoundException;
import gr.hua.dit.mycitygov.model.Appointment;
import gr.hua.dit.mycitygov.model.User;
import gr.hua.dit.mycitygov.repository.AppointmentRepository;
import gr.hua.dit.mycitygov.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              UserRepository userRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
    }

    /**
     * Κλείσιμο ραντεβού. Δύο γραμμές άμυνας για τον κανόνα «ένα ραντεβού ανά slot»:
     * 1) γρήγορος έλεγχος με existsBy... (φιλικό μήνυμα στην κοινή περίπτωση),
     * 2) το unique constraint της βάσης, που κερδίζει όταν δύο αιτήματα φτάνουν ΤΑΥΤΟΧΡΟΝΑ
     *    (και τα δύο περνούν τον έλεγχο 1, αλλά μόνο το ένα μπορεί να κάνει insert).
     */
    @Transactional
    public Appointment book(Long citizenId, String serviceType, LocalDateTime slotStart) {
        if (!slotStart.isAfter(LocalDateTime.now())) {
            throw new BusinessRuleException("Appointment must be in the future");
        }
        User citizen = userRepository.findById(citizenId)
                .orElseThrow(() -> new ResourceNotFoundException("User " + citizenId + " not found"));

        if (appointmentRepository.existsByServiceTypeAndSlotStart(serviceType, slotStart)) {
            throw new BusinessRuleException("This time slot is already taken");
        }
        try {
            return appointmentRepository.saveAndFlush(new Appointment(citizen, serviceType, slotStart));
        } catch (DataIntegrityViolationException e) {
            throw new BusinessRuleException("This time slot is already taken");
        }
    }

    @Transactional(readOnly = true)
    public List<Appointment> findByCitizen(Long citizenId) {
        return appointmentRepository.findByCitizenIdOrderBySlotStartAsc(citizenId);
    }

    /** Ακύρωση: ο πολίτης ακυρώνει μόνο δικό του ραντεβού. Η ώρα ελευθερώνεται. */
    @Transactional
    public void cancel(Long appointmentId, Long citizenId) {
        Appointment appointment = appointmentRepository.findByIdAndCitizenId(appointmentId, citizenId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment " + appointmentId + " not found"));
        appointmentRepository.delete(appointment);
    }
}
