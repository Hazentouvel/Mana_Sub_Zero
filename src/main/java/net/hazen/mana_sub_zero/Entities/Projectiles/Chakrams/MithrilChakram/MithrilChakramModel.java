package net.hazen.mana_sub_zero.Entities.Projectiles.Chakrams.MithrilChakram;

import net.hazen.mana_sub_zero.ManaSubZero;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MithrilChakramModel extends GeoModel<MithrilChakram> {

    @Override
    public ResourceLocation getModelResource(MithrilChakram animatable) {
        return ResourceLocation.fromNamespaceAndPath(ManaSubZero.MOD_ID, "geo/entities/projectiles/mithril_chakram.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(MithrilChakram animatable) {
        return ResourceLocation.fromNamespaceAndPath(ManaSubZero.MOD_ID, "textures/entities/projectiles/mithril_chakram.png");
    }

    @Override
    public ResourceLocation getAnimationResource(MithrilChakram animatable) {
        return ResourceLocation.fromNamespaceAndPath(ManaSubZero.MOD_ID, "animations/entities/projectiles/chakram.animation.json");
    }
}