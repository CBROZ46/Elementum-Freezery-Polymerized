package com.cbroz46.freezery.block;

import com.cbroz46.freezery.FreezeryPolymer;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.blocks.api.PolymerBlockModel;
import eu.pb4.polymer.blocks.api.PolymerBlockResourceUtils;
import eu.pb4.polymer.blocks.api.PolymerTexturedBlock;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

import static com.cbroz46.freezery.block.ModBlockItemIds.STRIPPED_FIR_LOG;

public class FirLogBlock extends RotatedPillarBlock implements PolymerTexturedBlock {
    private final BlockState stateX;
    private final BlockState stateY;
    private final BlockState stateZ;

    public FirLogBlock(BlockBehaviour.Properties properties) {
        super(properties.sound(BlockSoundSets.WOOD).strength(2f).ignitedByLava().instrument(NoteBlockInstrument.BASS));

        Identifier model = FreezeryPolymer.id("block/fir_log");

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
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!player.getAbilities().mayBuild) {
            // Skip if the player isn't allowed to modify the level.
            return InteractionResult.PASS;
        } else {
            // Get the current value of the "activated" property
            boolean activated = state.getValue(STRIPPED_FIR_LOG);

            // Flip the value of activated and save the new blockstate.
            level.setBlockAndUpdate(pos, state.setValue(STRIPPED_FIR_LOG, !activated));

            return InteractionResult.SUCCESS;
        }
    }
}