package gr.hua.dit.mycitygov.core.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Ραντεβού πολίτη με υπηρεσία του δήμου.
 * Κανόνας: δύο ραντεβού ΔΕΝ μπορούν να πάρουν την ίδια ώρα στην ίδια υπηρεσία.
 * Ο κανόνας επιβάλλεται ΚΑΙ από τη βάση (unique constraint), ώστε να ισχύει
 * ακόμα και όταν δύο πολίτες κλείνουν την ίδια στιγμή.
 */
@Entity
@Table(name = "appointments",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_appointment_service_slot",
                columnNames = {"service_type", "slot_start"}))
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "citizen_id", nullable = false)
    private User citizen;

    /** Η υπηρεσία / τμήμα (π.χ. "Ληξιαρχείο"). */
    @Column(name = "service_type", nullable = false, length = 60)
    private String serviceType;

    @Column(name = "slot_start", nullable = false)
    private LocalDateTime slotStart;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Appointment() {
    }

    public Appointment(User citizen, String serviceType, LocalDateTime slotStart) {
        this.citizen = citizen;
        this.serviceType = serviceType;
        this.slotStart = slotStart;
    }

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public User getCitizen() { return citizen; }
    public String getServiceType() { return serviceType; }
    public LocalDateTime getSlotStart() { return slotStart; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
