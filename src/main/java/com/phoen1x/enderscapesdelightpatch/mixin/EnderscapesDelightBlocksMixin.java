package com.phoen1x.enderscapesdelightpatch.mixin;

import net.brixian.enderscapesdelight.block.EnderscapeDelightBlocks;
import com.phoen1x.enderscapesdelightpatch.impl.block.BaseFactoryBlock;
import com.phoen1x.enderscapesdelightpatch.impl.block.StatePolymerBlock;
import com.phoen1x.enderscapesdelightpatch.impl.item.PolyBaseItem;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModelManager;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.core.api.block.PolymerBlock;
import eu.pb4.polymer.core.api.item.PolymerItem;
import eu.pb4.polymer.core.api.utils.PolymerSyncedObject;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EnderscapeDelightBlocks.class, remap = false)
public class EnderscapesDelightBlocksMixin {

    @Inject(method = "registerEDBlocks", at = @At("TAIL"))
    private static void polymerifyAll(CallbackInfo ci) {
        Registries.BLOCK.getIds().forEach(id -> {
            if (id.getNamespace().equals("enderscapes-delight")) {
                Block block = Registries.BLOCK.get(id);
                polymerifyBlock(id, block);
            }
        });
        applyToAllModItems();
    }

    @Unique
    private static void polymerifyBlock(Identifier id, Block block) {
        BlockStateModelManager.addBlock(id, block);

        PolymerBlock overlay;
        String path = id.getPath();

        if (path.endsWith("_crate")) {
            overlay = StatePolymerBlock.of(block, BlockModelType.FULL_BLOCK);
        } else {
            overlay = BaseFactoryBlock.BARRIER;
        }
        PolymerBlock.registerOverlay(block, overlay);
    }

    @Unique
    private static void applyToAllModItems() {
        Registries.ITEM.getIds().forEach(id -> {
            if (id.getNamespace().equals("enderscapes-delight")) {
                Item item = Registries.ITEM.get(id);
                if (PolymerSyncedObject.getSyncedObject(Registries.ITEM, item) == null) {
                    PolymerItem.registerOverlay(item, new PolyBaseItem(item));
                }
            }
        });
    }
}