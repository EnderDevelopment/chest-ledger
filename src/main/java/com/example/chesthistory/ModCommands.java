package com.example.chesthistory;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class ModCommands {
    private static final String HISTORY_FILE = "chest_history.txt";

    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("chesthistory").executes(context -> {
                    try {
                        String history = new String(Files.readAllBytes(Paths.get(HISTORY_FILE)));
                        context.getSource().sendSuccess(() -> Component.literal(history), false);
                    } catch (IOException e) {
                        context.getSource().sendFailure(Component.literal("Failed to read chest history"));
                    }
                    return Command.SINGLE_SUCCESS;
                })));
    }
}