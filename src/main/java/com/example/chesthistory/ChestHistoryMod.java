package com.example.chesthistory;

import net.fabricmc.api.ModInitializer;

public class ChestHistoryMod implements ModInitializer {
    public static final String MOD_ID = "chesthistory";

    @Override
    public void onInitialize() {
        ModEvents.init();
        ModCommands.init();
    }
}