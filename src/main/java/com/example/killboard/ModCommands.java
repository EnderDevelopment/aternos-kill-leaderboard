package com.example.killboard;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;

import java.util.Comparator;
import java.util.List;

public final class ModCommands {
    private static final int TOP_COUNT = 10;
    private static final String[] MEDALS = {"\u00A76", "\u00A77", "\u00A78"}; // gold, silver, bronze-ish

    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("leaderboard")
                        .executes(context -> showLeaderboard(context.getSource()))));
    }

    private static int showLeaderboard(CommandSourceStack source) {
        MinecraftServer server = source.getServer();
        Objective objective = KillScoreboard.getOrCreateObjective(server);

        List<PlayerScoreEntry> entries = new java.util.ArrayList<>(server.overworld().getScoreboard()
                .listPlayerScores(objective));
        entries.removeIf(PlayerScoreEntry::isHidden);
        entries.sort(Comparator.comparingInt(PlayerScoreEntry::value).reversed());

        server.getPlayerList().broadcastSystemMessage(
                Component.literal("\u00A78[\u00A7bKillboard\u00A78] \u00A7e\u00A7lKill Leaderboard"), false);
        server.getPlayerList().broadcastSystemMessage(
                Component.literal("\u00A77\u00A7m------------------------"), false);

        if (entries.isEmpty()) {
            server.getPlayerList().broadcastSystemMessage(
                    Component.literal("\u00A77No kills recorded yet. Go get some!"), false);
        } else {
            int shown = 0;
            for (PlayerScoreEntry entry : entries) {
                if (entry.value() <= 0) {
                    continue;
                }
                if (shown >= TOP_COUNT) {
                    break;
                }
                String color = shown < MEDALS.length ? MEDALS[shown] : "\u00A7f";
                String name = entry.owner();
                String displayName = entry.display() != null ? entry.display().getString() : name;
                server.getPlayerList().broadcastSystemMessage(Component.literal(
                        color + "#" + (shown + 1) + " \u00A7f" + displayName + " \u00A7e- \u00A7a"
                                + entry.value() + (entry.value() == 1 ? " kill" : " kills")), false);
                shown++;
            }
            if (shown == 0) {
                server.getPlayerList().broadcastSystemMessage(
                        Component.literal("\u00A77No kills recorded yet. Go get some!"), false);
            }
        }
        server.getPlayerList().broadcastSystemMessage(
                Component.literal("\u00A77\u00A7m------------------------"), false);
        return Command.SINGLE_SUCCESS;
    }
}
