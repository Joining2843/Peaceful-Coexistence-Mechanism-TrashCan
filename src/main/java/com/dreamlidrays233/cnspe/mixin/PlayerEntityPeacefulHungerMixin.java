package com.dreamlidrays233.cnspe.mixin;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class PlayerEntityPeacefulHungerMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void peacefulHungerDamage(CallbackInfo ci) {
        Player player = (Player) (Object) this;
        if (player.level().isClientSide()) return;
        // 修改：用 Difficulty 判断
        if (player.level().getDifficulty() != Difficulty.PEACEFUL) return;
        if (player.getFoodData().getFoodLevel() > 0) return;
        if (player.getHealth() <= 12.0F) return;
        if (player.tickCount % 80 == 0) {
            player.hurt(player.damageSources().starve(), 1.0F);
        }
    }
}