package com.example.E_Marksheet.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "face_profiles")
public class FaceProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "faiss_index")
    private Integer faissIndex;

    @Column(insertable = false, updatable = false)
    private LocalDateTime createdAt;

    // getters & setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getFaissIndex() {
        return faissIndex;
    }

    public void setFaissIndex(Integer faissIndex) {
        this.faissIndex = faissIndex;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}