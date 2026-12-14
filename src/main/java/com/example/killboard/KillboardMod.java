package com.example.killboard;

import net.fabricmc.api.ModInitializer;

public final class KillboardMod implements ModInitializer {
    public static final String MOD_ID = "killboard";

    @Override
    public void onInitialize() {
        ModCommands.init();
        ModEvents.init();
    }
}
