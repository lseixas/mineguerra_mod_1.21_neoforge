package com.leo.mineguerra.item;

import com.leo.mineguerra.MineGuerra;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MineGuerra.MODID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MineGuerra.MODID);

    public static final DeferredItem<ThunderMaceItem> THUNDER_MACE = ITEMS.register("thunder_mace",
            () -> new ThunderMaceItem(new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
            ));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MINEGUERRA_TAB =
            CREATIVE_MODE_TABS.register("mineguerra_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.mineguerra"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> THUNDER_MACE.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(THUNDER_MACE.get());
                    }).build());
}
