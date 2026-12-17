package com.cosmicblast.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "players")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String pseudo;

    @Column(name = "best_score")
    private int bestScore;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Player() {}

    public Player(Long id, String pseudo, int bestScore, LocalDateTime createdAt) {
        this.id = id;
        this.pseudo = pseudo;
        this.bestScore = bestScore;
        this.createdAt = createdAt;
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getPseudo() {
        return pseudo;
    }

    public int getBestScore() {
        return bestScore;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public void setBestScore(int bestScore) {
        this.bestScore = bestScore;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private Long id;
        private String pseudo;
        private int bestScore;
        private LocalDateTime createdAt;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder pseudo(String pseudo) {
            this.pseudo = pseudo;
            return this;
        }

        public Builder bestScore(int bestScore) {
            this.bestScore = bestScore;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Player build() {
            Player p = new Player();
            p.id = this.id;
            p.pseudo = this.pseudo;
            p.bestScore = this.bestScore;
            p.createdAt = this.createdAt;
            return p;
        }
    }
}