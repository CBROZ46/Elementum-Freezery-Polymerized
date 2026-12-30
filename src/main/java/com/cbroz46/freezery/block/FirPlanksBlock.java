package com.cbroz46.freezery.block;

import net.fabricmc.fabric.impl.datagen.client.SoundTypeBuilderImpl;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class FirPlanksBlock extends Block {
    public FirPlanksBlock(BlockBehaviour.Properties properties) {
        super(properties.sound(SoundTypeBuilderImpl.SoundType.WOOD).strength(2f, 3f).ignitedByLava().instrument(NoteBlockInstrument.BASS));
    }
}
