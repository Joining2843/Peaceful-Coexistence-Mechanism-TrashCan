package com.dreamlidrays233.cnspe.mixin;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Monster.class)
public class HostileEntityAggroMixin {
    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    private void preventAggroInPeaceful(LivingEntity target, CallbackInfo ci) {
        Monster self = (Monster) (Object) this;
        Level level = self.level();
        // 用 Difficulty 判断
        if (level.getDifficulty() != Difficulty.PEACEFUL) return;
        if (!(target instanceof Player)) return;
        if (self.getHealth() >= self.getMaxHealth()) {
            ci.cancel();
        }
    }
}