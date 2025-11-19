package me.nootnoot.api.entities;

import net.kyori.adventure.text.*;
import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.scoreboard.*;

import java.util.*;

public final class MinigameScoreboard {

    private final Scoreboard board;
    private final Objective obj;

    public MinigameScoreboard(String title) {
        ScoreboardManager mgr = Bukkit.getScoreboardManager();
        board = mgr.getNewScoreboard();
        obj = board.registerNewObjective("minigame", "dummy", Component.text(title));
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);
    }

    public void set(List<String> lines) {
        board.getEntries().forEach(board::resetScores);
        int score = lines.size();
        for (String s : lines) obj.getScore(s).setScore(score--);
    }

    public void apply(Player p) {
        p.setScoreboard(board);
    }
}