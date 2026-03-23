package com.leo.mineguerra;

import com.leo.mineguerra.item.ModItems;
import com.leo.mineguerra.item.ThunderMaceItem;
import com.leo.mineguerra.network.SuperJumpPayload;
import com.mojang.logging.LogUtils;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.slf4j.Logger;

@Mod(MineGuerra.MODID)
public class MineGuerra {
    public static final String MODID = "mineguerra";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MineGuerra(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        ModItems.CREATIVE_MODE_TABS.register(modEventBus);
        modEventBus.addListener(this::registerPayloads);
        NeoForge.EVENT_BUS.register(this);
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                SuperJumpPayload.TYPE,
                SuperJumpPayload.STREAM_CODEC,
                this::handleSuperJump
        );
    }

    private void handleSuperJump(SuperJumpPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            Player player = context.player();
            if (hasThunderMace(player) && player.onGround()) {
                player.setDeltaMovement(player.getDeltaMovement().add(0, 1.35, 0));
                player.hurtMarked = true;
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.WIND_CHARGE_BURST, SoundSource.PLAYERS, 1.0F, 0.5F);
            }
        });
    }

    @SubscribeEvent
    public void onLivingFall(LivingFallEvent event) {
        if (event.getEntity() instanceof Player player && hasThunderMace(player)) {
            event.setDistance(0);
        }
    }

    public static boolean hasThunderMace(Player player) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (player.getInventory().getItem(i).getItem() instanceof ThunderMaceItem) {
                return true;
            }
        }
        return false;
    }
}
