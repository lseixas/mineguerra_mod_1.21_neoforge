package com.leo.mineguerra;

import com.leo.mineguerra.network.SuperJumpPayload;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

@Mod(value = MineGuerra.MODID, dist = Dist.CLIENT)
public class MineGuerraClient {

    public static final KeyMapping SUPER_JUMP_KEY = new KeyMapping(
            "key.mineguerra.super_jump",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "key.categories.mineguerra"
    );

    public MineGuerraClient(IEventBus modEventBus, ModContainer container) {
        modEventBus.addListener(this::registerKeyMappings);
        NeoForge.EVENT_BUS.register(MineGuerraClient.class);
    }

    private void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(SUPER_JUMP_KEY);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (SUPER_JUMP_KEY.consumeClick()) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && MineGuerra.hasThunderMace(mc.player)) {
                PacketDistributor.sendToServer(new SuperJumpPayload());
            }
        }
    }
}
