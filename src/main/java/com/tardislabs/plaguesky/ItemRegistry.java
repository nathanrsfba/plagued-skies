package com.tardislabs.plaguesky;

import java.util.function.Supplier;

import com.tardislabs.plaguesky.blocks.BlockRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PlagueSky.MODID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PlagueSky.MODID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PlagueSky.MODID);

        public static final Supplier<CreativeModeTab> BISMUTH_ITEMS_TAB = CREATIVE_MODE_TAB.register("creativetab.disneyland_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(BlockRegistry.DRAGONSTONE))
                        .title(Component.translatable("creativetab.disneyland_tab"))
                        .displayItems((itemDisplayParameters, output) -> {
                            output.accept(BlockRegistry.DRAGONSTONE.asItem());
                            output.accept(BlockRegistry.DRAGONSKIN.asItem());
                        }).build());
        
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
