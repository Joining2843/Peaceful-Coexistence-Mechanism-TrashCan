package com.dreamlidrays233.cnspe.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Creeper.class)
public class CreeperEntityFireworkMixin {
    @Redirect(method = "explode", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;explode(Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)V"))
    private void creeperToFirework(Level level, Entity source, double x, double y, double z, float radius, Level.ExplosionInteraction interaction) {
        // 修改：加了括号 isClientSide()
        if (!level.isClientSide()) {
            ItemStack firework = new ItemStack(Items.FIREWORK_ROCKET);
            FireworkRocketEntity rocket = new FireworkRocketEntity(level, x, y, z, firework);
            level.addFreshEntity(rocket);
        }
        level.explode(source, x, y, z, 1.5F, Level.ExplosionInteraction.NONE);
    }
}