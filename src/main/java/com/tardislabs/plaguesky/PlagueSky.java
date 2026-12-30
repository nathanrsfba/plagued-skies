package com.tardislabs.plaguesky;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.logging.LogUtils;

import com.tardislabs.plaguesky.blocks.BlockRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import org.slf4j.Logger;


// The value here should match an entry in the META-INF/mods.toml file
@Mod(PlagueSky.MODID)
public class PlagueSky {
    /**
     * The unique identifier for this mod
     */
    public static final String MODID = "plaguesky";
    /**
     * The name of this mod
     */
    public static final String NAME = "Plagued Skies";
    /**
     * The version of this mod
     */
    public static final String VERSION = "1.5";
    /**
     * Event handler for dragon egg being placed
     */

    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public PlagueSky(IEventBus modEventBus, ModContainer modContainer) {
        BlockRegistry.register(modEventBus);
        ItemRegistry.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.COMMON_SPEC);

    }

    public static void mutter(String message) {
        if( Config.COMMON.debug.getAsBoolean() ) LOGGER.info(message);
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void RegisterClientCommandsEvent(RegisterCommandsEvent event) {
            CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

            CommandHandler.register(dispatcher);
        }
    }
}
