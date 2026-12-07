package gr.hua.dit.mycitygov.core.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "citizen_requests")
public class CitizenRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Μοναδικός αριθμός πρωτοκόλλου, π.χ. CG-2026-A1B2C3D4. */
    @Column(name = "protocol_number", nullable = false, unique = true, updatable = false, length = 30)
    private String protocolNumber;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    /** Τύπος αιτήματος (π.χ. "Πιστοποιητικό", "Βεβαίωση"). */
    @Column(name = "request_type", nullable = false, length = 60)
    private String requestType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RequestStatus status = RequestStatus.SUBMITTED;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /** Ο πολίτης που υπέβαλε το αίτημα (ιδιοκτήτης). */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "citizen_id", nullable = false)
    private User citizen;

    /** Ο υπάλληλος που χειρίζεται το αίτημα (null μέχρι να αναληφθεί). */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_employee_id")
    private User assignedEmployee;

    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("createdAt ASC")
    private List<RequestComment> comments = new ArrayList<>();

    protected CitizenRequest() {
    }

    public CitizenRequest(String protocolNumber, String title, String description,
                          String requestType, User citizen, LocalDate dueDate) {
        this.protocolNumber = protocolNumber;
        this.title = title;
        this.description = description;
        this.requestType = requestType;
        this.citizen = citizen;
        this.dueDate = dueDate;
    }

    @PrePersist
    void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void addComment(RequestComment comment) {
        comments.add(comment);
        comment.setRequest(this);
    }

    public Long getId() { return id; }
    public String getProtocolNumber() { return protocolNumber; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getRequestType() { return requestType; }
    public void setRequestType(String requestType) { this.requestType = requestType; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public User getCitizen() { return citizen; }
    public User getAssignedEmployee() { return assignedEmployee; }
    public void setAssignedEmployee(User assignedEmployee) { this.assignedEmployee = assignedEmployee; }
    public List<RequestComment> getComments() { return comments; }
}
