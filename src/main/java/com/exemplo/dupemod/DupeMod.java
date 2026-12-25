package com.exemplo.dupemod;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("dupemod")
public class DupeMod {
    public static final int MAX_VEZES = 64;

    public DupeMod() {
        MinecraftForge.EVENT_BUS.addListener(this::registrarComandos);
    }

    private void registrarComandos(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("dupe")
            .executes(ctx -> dupe(ctx.getSource().getPlayerOrException(), 1))
            .then(Commands.argument("vezes", IntegerArgumentType.integer(1, MAX_VEZES))
                .executes(ctx -> dupe(ctx.getSource().getPlayerOrException(),
                    IntegerArgumentType.getInteger(ctx, "vezes")))));
    }

    private int dupe(ServerPlayer jogador, int vezes) {
        ItemStack item = jogador.getMainHandItem();
        if (item.isEmpty()) {
            jogador.displayClientMessage(new TextComponent("Segure um item na mão principal."), false);
            return 0;
        }
        // Copia o original antes, porque Inventory.add altera a pilha recebida
        ItemStack modelo = item.copy();
        for (int i = 0; i < vezes; i++) {
            ItemStack copia = modelo.copy();
            if (!jogador.getInventory().add(copia)) {
                jogador.drop(copia, false);
            }
        }
        jogador.displayClientMessage(new TextComponent("Item duplicado " + vezes + "x."), false);
        return vezes;
    }
}
