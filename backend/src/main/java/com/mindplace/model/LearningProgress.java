package com.mindplace.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "learning_progress")
public class LearningProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id", nullable = false)
    private Concept concept;

    @Column(name = "is_learned", nullable = false)
    private boolean isLearned = false;

    @Column(name = "last_studied", nullable = false)
    private LocalDateTime lastStudied;

    public LearningProgress() {
    }

    public LearningProgress(User user, Concept concept, boolean isLearned) {
        this.user = user;
        this.concept = concept;
        this.isLearned = isLearned;
        this.lastStudied = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Concept getConcept() {
        return concept;
    }

    public void setConcept(Concept concept) {
        this.concept = concept;
    }

    public boolean isLearned() {
        return isLearned;
    }

    public void setLearned(boolean learned) {
        isLearned = learned;
    }

    public LocalDateTime getLastStudied() {
        return lastStudied;
    }

    public void setLastStudied(LocalDateTime lastStudied) {
        this.lastStudied = lastStudied;
    }
}
