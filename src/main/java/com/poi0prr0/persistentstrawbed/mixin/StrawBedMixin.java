package com.poi0prr0.persistentstrawbed.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.blackgear.vanillabackport.common.level.blocks.StrawBedBlock", remap = false)
public class StrawBedMixin {

    @Inject(
        method = "onStopSleeping(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V",
        at = @At("HEAD"),
        cancellable = true,
        remap = false
    )
    private void cancelBreakOnWakeUp(Level level, BlockPos pos, CallbackInfo ci) {
        ci.cancel();
    }
}