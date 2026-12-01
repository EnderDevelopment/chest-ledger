package com.example.chesthistory;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ModEvents {
    private static final String HISTORY_FILE = "chest_history.txt";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private ModEvents() {
    }

    public static void init() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (world.isClientSide()) return InteractionResult.PASS;

            BlockPos pos = hitResult.getBlockPos();
            BlockEntity blockEntity = world.getBlockEntity(pos);

            if (blockEntity instanceof ChestBlockEntity) {
                logChestInteraction(player, pos, world);
            }

            return InteractionResult.PASS;
        });
    }

    private static void logChestInteraction(Player player, BlockPos pos, Level world) {
        String playerName = player.getName().getString();
        String time = LocalDateTime.now().format(formatter);
        String logEntry = String.format("Player %s opened chest at %s, %s, %s at %s\n", playerName, pos.getX(), pos.getY(), pos.getZ(), time);

        File file = new File(HISTORY_FILE);
        try (FileWriter writer = new FileWriter(file, true)) {
            writer.write(logEntry);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}