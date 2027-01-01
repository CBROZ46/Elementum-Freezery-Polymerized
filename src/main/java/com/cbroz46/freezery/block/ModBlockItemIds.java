package com.cbroz46.freezery.block;

import com.cbroz46.freezery.FreezeryPolymer;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

// Nơi khai tên cho các khối có kèm vật phẩm
public class ModBlockItemIds {
    public static final BlockItemId FIR_PLANKS = create("fir_planks");
    public static final BlockItemId FIR_LOG = create("fir_log");
    public static final BlockItemId STRIPPED_FIR_LOG = create("stripped_fir_log");

    private static BlockItemId create(String name) {
        Identifier id = FreezeryPolymer.id(name);
        return BlockItemId.create(id, id);
    }
}