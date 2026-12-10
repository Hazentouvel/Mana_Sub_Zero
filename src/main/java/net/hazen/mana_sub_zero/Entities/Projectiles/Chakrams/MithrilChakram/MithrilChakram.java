package net.hazen.mana_sub_zero.Entities.Projectiles.Chakrams.MithrilChakram;

import io.redspace.ironslib.soulfire.SoulFireHelper;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.acetheeldritchking.aces_spell_utils.utils.RibbonHandler;
import net.acetheeldritchking.aces_spell_utils.vfx.ribbon.ColorRamp;
import net.acetheeldritchking.aces_spell_utils.vfx.ribbon.Curve;
import net.acetheeldritchking.aces_spell_utils.vfx.ribbon.Easing;
import net.acetheeldritchking.aces_spell_utils.vfx.ribbon.RibbonConfig;
import net.hazen.mana_sub_zero.Entities.Projectiles.Chakrams.GeckolibChakram;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class MithrilChakram extends GeckolibChakram {

    public MithrilChakram(EntityType<? extends MithrilChakram> type, Level level) {
        super(type, level, 20);
    }

    @Override
    public void tick() {
        super.tick();

        if (!level.isClientSide) {
            if (tickCount == 1) {
                trail();
            }
        }
    }

    private void trail() {
        if (!level.isClientSide && !RibbonHandler.isAttached(this)) {
            RibbonHandler.attach(this, new RibbonConfig(
                    new ColorRamp(
                            new int[]{0xdcfffe, 0x99cdd9},
                            Easing.LINEAR
                    ),
                    new Curve(0.18F, 0.0F, Easing.EASE_OUT_QUAD),
                    new Curve(1.0F, 0.0F, Easing.LINEAR),
                    24,
                    true
            ));
        }
    }

    protected void onHurtEntity(EntityHitResult result) {
        Entity target = result.getEntity();
        DamageSource damageSource;
        if (target instanceof LivingEntity entity) {
            entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0));
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0));
        }

        if (target instanceof LivingEntity owner) {
            damageSource = this.damageSources().mobProjectile(this, owner);
        } else {
            damageSource = this.damageSources().generic();
        }

        if (target.hurt(damageSource, 6.0F)) {
            this.onHurtEntity(result);
        }

    }

}