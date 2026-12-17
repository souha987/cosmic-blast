package com.cosmicblast.repository;

import com.cosmicblast.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PlayerRepository extends JpaRepository<Player, Long> {
    Optional<Player> findByPseudo(String pseudo);
    List<Player> findTop10ByOrderByBestScoreDesc();
}
