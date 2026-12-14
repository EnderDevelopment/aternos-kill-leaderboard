package com.example.killboard;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.ScoreAccess;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ScoreHolder;

/**
 * Registers every player on the "kills" objective as they join so their
 * Minecraft name always shows up in /leaderboard.
 */
public final class ModEvents {
    private ModEvents() {
    }

    public static void init() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            registerPlayer(server, handler.getPlayer());
        });
    }

    private static void registerPlayer(MinecraftServer server, ServerPlayer player) {
        Scoreboard scoreboard = server.overworld().getScoreboard();
        Objective objective = KillScoreboard.getOrCreateObjective(server);
        ScoreHolder holder = ScoreHolder.fromGameProfile(player.getGameProfile());
        ScoreAccess access = scoreboard.getOrCreatePlayerScore(holder, objective);
        if (access.get() == 0) {
            access.set(0);
        }
        player.sendSystemMessage(Component.literal(
                "\u00A78[\u00A7bKillboard\u00A78] \u00A77Type \u00A7f/leaderboard \u00A77to see the top killers."));
    }
}
