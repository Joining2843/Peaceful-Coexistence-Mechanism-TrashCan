package com.dreamlidrays233.cnspe.mixin;

import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(NaturalSpawner.class)
public class NaturalSpawnerPeacefulMixin {
    @Redirect(method = "spawnForChunk", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;isPeaceful()Z"))
    private static boolean redirectPeacefulCheck(Level level) {
        return false;
    }
}