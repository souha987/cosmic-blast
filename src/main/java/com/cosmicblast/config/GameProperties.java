package com.cosmicblast.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "game")
public class GameProperties {

    private List<GameLevelConfig> levels;

    public List<GameLevelConfig> getLevels() {
        return levels;
    }
    public void setLevels(List<GameLevelConfig> levels) {
        this.levels = levels; }


    public GameLevelConfig getLevel(int level) {
        int index = Math.max(0, level - 1);
        index = Math.min(index, levels.size() - 1);
        return levels.get(index);
    }
}
