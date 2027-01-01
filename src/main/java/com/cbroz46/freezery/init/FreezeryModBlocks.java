package com.cbroz46.freezery.init;

import com.cbroz46.freezery.block.FirLogBlock;
import com.cbroz46.freezery.block.FirPlanksBlock;
import com.cbroz46.freezery.block.ModBlockItemIds;
import eu.pb4.polymer.core.api.item.PolymerBlockItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;


public class FreezeryModBlocks {
    public static final Block FIR_PLANKS = register(ModBlockItemIds.FIR_PLANKS, FirPlanksBlock::new, BlockBehaviour.Properties.of());
    public static final Block FIR_LOG = register(ModBlockItemIds.FIR_LOG, FirLogBlock::new, BlockBehaviour.Properties.of());
    public static final Block STRIPPED_FIR_LOG = register(ModBlockItemIds.STRIPPED_FIR_LOG, FirLogBlock::new, BlockBehaviour.Properties.of());

    private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
            // Create the block instance
            Block block = blockFactory.apply(properties.setId(id));

            return Registry.register(BuiltInRegistries.BLOCK, id, block);
        }

        private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
            // Create the block instance
            Block block = register(id.block(), blockFactory, properties);

            // Create the block item instance
            BlockItem blockItem = new PolymerBlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
            Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

            return block;
        }
    public static void initialize() {
    }
}