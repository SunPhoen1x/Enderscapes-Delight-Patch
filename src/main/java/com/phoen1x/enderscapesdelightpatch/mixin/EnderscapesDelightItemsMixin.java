package com.phoen1x.enderscapesdelightpatch.mixin;

import net.brixian.enderscapesdelight.item.EnderscapeDelightItems;
import com.phoen1x.enderscapesdelightpatch.impl.item.PolyBaseItem;
import eu.pb4.polymer.core.api.item.PolymerItem;
import eu.pb4.polymer.core.api.utils.PolymerSyncedObject;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EnderscapeDelightItems.class, remap = false)
public class EnderscapesDelightItemsMixin {

    @Inject(method = "registerEDItems", at = @At("TAIL"))
    private static void polymerifyNormalItems(CallbackInfo ci) {
        applyToAllModItems();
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