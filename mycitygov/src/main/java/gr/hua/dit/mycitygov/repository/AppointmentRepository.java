package gr.hua.dit.citygov.repository;

import gr.hua.dit.citygov.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    boolean existsByServiceTypeAndSlotStart(String serviceType, LocalDateTime slotStart);

    List<Appointment> findByCitizenIdOrderBySlotStartAsc(Long citizenId);

    /** Μόνο αν το ραντεβού ανήκει στον συγκεκριμένο πολίτη. */
    Optional<Appointment> findByIdAndCitizenId(Long id, Long citizenId);

    long countByServiceTypeAndSlotStart(String serviceType, LocalDateTime slotStart);
}
