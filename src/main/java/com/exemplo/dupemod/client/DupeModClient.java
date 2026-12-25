package com.exemplo.dupemod.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.ClientRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = "dupemod", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DupeModClient {
    // 344 = Right Shift
    private static final KeyMapping TECLA_ABRIR = new KeyMapping(
        "key.dupemod.abrir", InputConstants.Type.KEYSYM, 344, "key.category.dupemod.geral");

    @SubscribeEvent
    public static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ClientRegistry.registerKeyBinding(TECLA_ABRIR));
        MinecraftForge.EVENT_BUS.addListener(DupeModClient::aoTick);
    }

    private static void aoTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        while (TECLA_ABRIR.consumeClick()) {
            if (mc.player != null) mc.setScreen(new DupeScreen());
        }
    }
}
