package gr.hua.dit.mycitygov.core.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/** Σχόλιο / τεκμηρίωση απόφασης πάνω σε αίτημα (έγκριση, απόρριψη, αλλαγή κατάστασης). */
@Entity
@Table(name = "request_comments")
public class RequestComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "request_id", nullable = false)
    private CitizenRequest request;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @Column(nullable = false, length = 1000)
    private String text;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected RequestComment() {
    }

    public RequestComment(User author, String text) {
        this.author = author;
        this.text = text;
    }

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public CitizenRequest getRequest() { return request; }
    void setRequest(CitizenRequest request) { this.request = request; }
    public User getAuthor() { return author; }
    public String getText() { return text; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
