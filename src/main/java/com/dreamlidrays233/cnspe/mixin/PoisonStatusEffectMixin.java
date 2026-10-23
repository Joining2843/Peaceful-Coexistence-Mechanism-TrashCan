package com.dreamlidrays233.cnspe.mixin;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MobEffect.class)
public class PoisonStatusEffectMixin {
    // 修改：把方法的返回值改成 void，并且目标描述符末尾改成 V (void)
    @Redirect(method = "applyEffectTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)V"))
    private void poisonFloor(LivingEntity entity, DamageSource source, float amount) {
        if (entity.getHealth() <= 12.0F) {
            return;
        }
        // 直接调用，不需要 return
        entity.hurt(source, amount);
    }
}