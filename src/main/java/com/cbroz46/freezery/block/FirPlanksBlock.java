package com.cbroz46.freezery.block;

import com.cbroz46.freezery.FreezeryPolymer;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.blocks.api.PolymerBlockModel;
import eu.pb4.polymer.blocks.api.PolymerBlockResourceUtils;
import eu.pb4.polymer.blocks.api.PolymerTexturedBlock;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

import static javax.swing.event.HyperlinkEvent.EventType.ACTIVATED;

public class FirPlanksBlock extends Block implements PolymerTexturedBlock {
    private final BlockState polymerBlockState;

    public FirPlanksBlock(BlockBehaviour.Properties properties) {
        super(properties.sound(BlockSoundSets.WOOD).strength(2f, 3f).ignitedByLava().instrument(NoteBlockInstrument.BASS));

        this.polymerBlockState = PolymerBlockResourceUtils.requestBlock(
                BlockModelType.FULL_BLOCK,
                PolymerBlockModel.of(FreezeryPolymer.id("block/fir_planks")));

        FlammableBlockRegistry.getDefaultInstance().add(this, 5, 20);
    }
    @Override
    public BlockState getPolymerBlockState(BlockState state, @Nullable PacketContext context) {
        return this.polymerBlockState;
    }
}