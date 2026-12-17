package com.cosmicblast.service;

import com.cosmicblast.entity.GameSession;
import com.cosmicblast.entity.Player;
import com.cosmicblast.repository.GameSessionRepository;
import com.cosmicblast.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class GameService {

    private final PlayerRepository playerRepository;
    private final GameSessionRepository gameSessionRepository;

    public GameService(PlayerRepository playerRepository,
                       GameSessionRepository gameSessionRepository) {
        this.playerRepository = playerRepository;
        this.gameSessionRepository = gameSessionRepository;
    }

    @Transactional
    public Player getOrCreatePlayer(String pseudo) {
        String clean = (pseudo == null || pseudo.trim().isEmpty()) ? "Joueur" : pseudo.trim();
        return playerRepository.findByPseudo(clean)
                .orElseGet(() -> {
                    Player p = Player.builder()
                            .pseudo(clean)
                            .bestScore(0)
                            .build();
                    return playerRepository.save(p);
                });
    }

    @Transactional
    public void saveScore(String pseudo, int score, int levelReached) {
        Player player = getOrCreatePlayer(pseudo);
        if (score > player.getBestScore()) {
            player.setBestScore(score);
            playerRepository.save(player);
        }
        GameSession session = GameSession.builder()
                .score(score)
                .levelReached(levelReached)
                .player(player)
                .build();
        gameSessionRepository.save(session);
    }

    @Transactional
    public List<Player> getLeaderboard() {
        return playerRepository.findTop10ByOrderByBestScoreDesc();
    }

    @Transactional
    public Map<String, Object> getPlayerStats(String pseudo) {
        return playerRepository.findByPseudo(pseudo)
                .map(p -> Map.<String, Object>of(
                        "pseudo", p.getPseudo(),
                        "bestScore", p.getBestScore(),
                        "exists", true))
                .orElse(Map.of("exists", false));
    }

    @Transactional
    public List<GameSession> getHistory(String pseudo) {
        return playerRepository.findByPseudo(pseudo)
                .map(p -> gameSessionRepository.findTop10ByPlayerIdOrderByPlayedAtDesc(p.getId()))
                .orElse(Collections.emptyList());
    }
}
