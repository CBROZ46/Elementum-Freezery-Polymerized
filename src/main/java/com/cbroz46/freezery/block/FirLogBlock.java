package com.cbroz46.freezery.block;

import com.cbroz46.freezery.FreezeryPolymer;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.blocks.api.PolymerBlockModel;
import eu.pb4.polymer.blocks.api.PolymerBlockResourceUtils;
import eu.pb4.polymer.blocks.api.PolymerTexturedBlock;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import org.jspecify.annotations.Nullable;

public class FirLogBlock extends RotatedPillarBlock implements PolymerTexturedBlock {
    private final BlockState stateX;
    private final BlockState stateY;
    private final BlockState stateZ;
    private final BlockState polymerBlockState;

    public FirLogBlock(BlockBehaviour.Properties properties) {
        super(properties.sound(BlockSoundSets.WOOD).strength(2f).ignitedByLava().instrument(NoteBlockInstrument.BASS));

        this.polymerBlockState = PolymerBlockResourceUtils.requestBlock(
                BlockModelType.FULL_BLOCK,
                PolymerBlockModel.of(FreezeryPolymer.id("block/fir_log")));

        this.stateX = PolymerBlockResourceUtils.requestBlock(
                BlockModelType.FULL_BLOCK, PolymerBlockModel.of(model, 90, 90));
        this.stateY = PolymerBlockResourceUtils.requestBlock(
                BlockModelType.FULL_BLOCK, PolymerBlockModel.of(model));
        this.stateZ = PolymerBlockResourceUtils.requestBlock(
                BlockModelType.FULL_BLOCK, PolymerBlockModel.of(model, 90, 0));

        FlammableBlockRegistry.getDefaultInstance().add(this, 5, 5);
    }

    @Override
    public BlockState getPolymerBlockState(BlockState state, @Nullable PacketContext context) {
        return switch (state.getValue(AXIS)) {
            case X -> this.stateX;
            case Y -> this.stateY;
            case Z -> this.stateZ;
        };
    }
}