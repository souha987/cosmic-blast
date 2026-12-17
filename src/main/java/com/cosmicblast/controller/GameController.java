package com.cosmicblast.controller;

import com.cosmicblast.config.GameLevelConfig;
import com.cosmicblast.config.GameProperties;
import com.cosmicblast.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class GameController {

    private final GameService gameService;
    private final GameProperties gameProperties;

    public GameController(GameService gameService, GameProperties gameProperties) {
        this.gameService = gameService;
        this.gameProperties = gameProperties;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("levels", gameProperties.getLevels());
        return "index";
    }

    @GetMapping("/game")
    public String game(@RequestParam String pseudo,
                       @RequestParam(defaultValue = "1") int level,
                       Model model) {
        if (pseudo == null || pseudo.isBlank()) {
            return "redirect:/";
        }
        model.addAttribute("pseudo", pseudo);
        model.addAttribute("level", level);
        model.addAttribute("levelConfig", gameProperties.getLevel(level));
        model.addAttribute("allConfigs", gameProperties.getLevels());
        Map<String, Object> stats = gameService.getPlayerStats(pseudo);
        model.addAttribute("bestScore", stats.getOrDefault("bestScore", 0));
        return "game";
    }

    @GetMapping("/leaderboard")
    public String leaderboard(Model model) {
        model.addAttribute("players", gameService.getLeaderboard());
        return "leaderboard";
    }

    @GetMapping("/history")
    public String history(@RequestParam(required = false, defaultValue = "") String pseudo,
                          Model model) {
        model.addAttribute("pseudo", pseudo);
        model.addAttribute("sessions",
                pseudo.isBlank() ? List.of() : gameService.getHistory(pseudo));
        return "history";
    }


    @PostMapping("/api/save-score")
    @ResponseBody
    public ResponseEntity<Map<String, String>> saveScore(@RequestBody Map<String, Object> body) {
        gameService.saveScore(
                (String) body.get("pseudo"),
                ((Number) body.get("score")).intValue(),
                ((Number) body.get("level")).intValue()
        );
        return ResponseEntity.ok(Map.of("status", "saved"));
    }

    @GetMapping("/api/levels")
    @ResponseBody
    public ResponseEntity<List<GameLevelConfig>> getLevels() {
        return ResponseEntity.ok(gameProperties.getLevels());
    }
}
