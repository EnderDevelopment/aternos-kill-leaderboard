package com.example.killboard;

/** Small helper so we can query scores by plain player name. */
public final class ScoreHolderName {
    private ScoreHolderName() {
    }

    public static net.minecraft.world.scores.ScoreHolder of(String name) {
        return net.minecraft.world.scores.ScoreHolder.forNameOnly(name);
    }
}
