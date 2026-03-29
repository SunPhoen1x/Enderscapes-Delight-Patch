package com.phoen1x.enderscapesdelightpatch.mixin;

import net.brixian.enderscapesdelight.item.EnderscapesDelightItemGroup;
import eu.pb4.polymer.core.api.item.PolymerItemGroupUtils;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EnderscapesDelightItemGroup.class)
public class EnderscapesDelightItemGroupMixin {
    @Redirect(
        method = "<clinit>", 
        at = @At(value = "INVOKE", target = "Lnet/minecraft/registry/Registry;register(Lnet/minecraft/registry/Registry;Lnet/minecraft/util/Identifier;Ljava/lang/Object;)Ljava/lang/Object;"),
        remap = false
    )
    private static Object polymerifyGroup(Registry<ItemGroup> registry, Identifier id, Object entry) {
        ItemGroup group = (ItemGroup) entry;
        PolymerItemGroupUtils.registerPolymerItemGroup(id, group);
        return Registry.register(registry, id, group);
    }
}