package com.tardislabs.plaguesky.blocks;

import com.tardislabs.plaguesky.ItemRegistry;
import com.tardislabs.plaguesky.PlagueSky;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public class BlockRegistry {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(PlagueSky.MODID);
    
    public static final DeferredBlock<Block> DRAGONSTONE = registerBlock("dragonstone",
            registryName -> new DragonStone(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).isValidSpawn((blockState, blockGetter, blockPos, o) -> false)));

    public static final DeferredBlock<Block> DRAGONSKIN = registerBlock("dragonskin",
            registryName -> new DragonSkin(BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).randomTicks().isValidSpawn((blockState, blockGetter, blockPos, o) -> false)));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ItemRegistry.ITEMS.registerItem(name, (properties) -> new BlockItem(block.get(), properties));
    }

    public static void register(IEventBus event) {
        BLOCKS.register(event);
    }
}
