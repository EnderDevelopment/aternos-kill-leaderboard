package com.example.killboard;

import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;

/**
 * Ensures the vanilla playerKillCount-based objective exists and reads scores from it.
 */
public final class KillScoreboard {
    public static final String OBJECTIVE_NAME = "kills";

    private KillScoreboard() {
    }

    /** Gets or creates the "kills" objective backed by playerKillCount. */
    public static Objective getOrCreateObjective(MinecraftServer server) {
        Scoreboard scoreboard = server.overworld().getScoreboard();
        Objective objective = scoreboard.getObjective(OBJECTIVE_NAME);
        if (objective == null) {
            objective = scoreboard.addObjective(
                    OBJECTIVE_NAME,
                    ObjectiveCriteria.KILL_COUNT_PLAYERS,
                    Component.literal("Kills"),
                    ObjectiveCriteria.RenderType.INTEGER,
                    false,
                    null
            );
        }
        return objective;
    }

    /** Returns the current player kill count for the given name (0 if unknown). */
    public static int getKills(MinecraftServer server, String playerName) {
        Scoreboard scoreboard = server.overworld().getScoreboard();
        Objective objective = scoreboard.getObjective(OBJECTIVE_NAME);
        if (objective == null) {
            return 0;
        }
        var info = scoreboard.getPlayerScoreInfo(ScoreHolderName.of(playerName), objective);
        return info == null ? 0 : info.value();
    }
}
