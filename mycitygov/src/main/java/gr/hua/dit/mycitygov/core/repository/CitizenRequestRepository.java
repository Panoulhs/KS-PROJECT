package gr.hua.dit.mycitygov.core.repository;

import gr.hua.dit.mycitygov.model.CitizenRequest;
import gr.hua.dit.mycitygov.model.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CitizenRequestRepository extends JpaRepository<CitizenRequest, Long> {

    /** Τα αιτήματα ΕΝΟΣ πολίτη (ιδιοκτησία δεδομένων). */
    List<CitizenRequest> findByCitizenIdOrderByCreatedAtDesc(Long citizenId);

    /** Ανάκτηση αιτήματος μόνο αν ανήκει στον συγκεκριμένο πολίτη. */
    Optional<CitizenRequest> findByIdAndCitizenId(Long id, Long citizenId);

    /** Εντοπισμός εκπρόθεσμων αιτημάτων (ημερομηνία προθεσμίας πέρασε και δεν έχουν ολοκληρωθεί). */
    List<CitizenRequest> findByDueDateBeforeAndStatusIn(LocalDate date, Collection<RequestStatus> statuses);
}
