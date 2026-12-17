package com.cosmicblast.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "game_sessions")
public class GameSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int score;

    @Column(name = "level_reached", nullable = false)
    private int levelReached;

    @Column(name = "played_at")
    private LocalDateTime playedAt;

    @ManyToOne
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    public GameSession() {}

    public GameSession(Long id, int score, int levelReached,
                       LocalDateTime playedAt, Player player) {
        this.id = id;
        this.score = score;
        this.levelReached = levelReached;
        this.playedAt = playedAt;
        this.player = player;
    }

    @PrePersist
    public void prePersist() {
        this.playedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public int getScore() {
        return score;
    }

    public int getLevelReached() {
        return levelReached;
    }

    public LocalDateTime getPlayedAt() {
        return playedAt;
    }

    public Player getPlayer() {
        return player;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setLevelReached(int levelReached) {
        this.levelReached = levelReached;
    }

    public void setPlayedAt(LocalDateTime playedAt) {
        this.playedAt = playedAt;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private Long id;
        private int score;
        private int levelReached;
        private LocalDateTime playedAt;
        private Player player;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder score(int score) {
            this.score = score;
            return this;
        }

        public Builder levelReached(int levelReached) {
            this.levelReached = levelReached;
            return this;
        }

        public Builder playedAt(LocalDateTime playedAt) {
            this.playedAt = playedAt;
            return this;
        }

        public Builder player(Player player) {
            this.player = player;
            return this;
        }

        public GameSession build() {
            GameSession session = new GameSession();
            session.id = this.id;
            session.score = this.score;
            session.levelReached = this.levelReached;
            session.playedAt = this.playedAt;
            session.player = this.player;
            return session;
        }
    }
}