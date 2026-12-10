package net.hazen.mana_sub_zero.Registries;

import dev.obscuria.aquamirae.api.common.ability.AbilitySetComponent;
import dev.obscuria.aquamirae.common.component.ItemTooltip;
import dev.obscuria.aquamirae.registry.AquamiraeDataComponents;
import io.redspace.ironsspellbooks.render.CinderousRarity;
import net.hazen.mana_sub_zero.Items.Armor.AbyssalWarlockArmor.AbyssalWarlockArmorItem;
import net.hazen.mana_sub_zero.Items.Armor.TerribleWarlockArmor.TerribleWarlockArmorItem;
import net.hazen.mana_sub_zero.Items.Curios.Spellbooks.AbyssalSpellbook;
import net.hazen.mana_sub_zero.Items.Weapons.Chakrams.MithrilChakram.MithrilChakramItem;
import net.hazen.mana_sub_zero.MsZUtils.MsZAbilities;
import net.hazen.mana_sub_zero.Items.Weapons.Chakrams.PyriumChakram.PyriumChakramItem;
import net.hazen.mana_sub_zero.ManaSubZero;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collection;

public class MsZItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ManaSubZero.MOD_ID);

    /*
    *** Spellbooks
     */

    // Abyssal Spellbook
    public static final DeferredItem <AbyssalSpellbook> ABYSSAL_SPELLBOOK = ITEMS.register("abyssal_spellbook", AbyssalSpellbook::new);


    /*
    *** Weapons
     */

    public static final DeferredItem<Item> PYRIUM_CHAKRAM = ITEMS.register("pyrium_chakram",
            () -> new PyriumChakramItem(new Item.Properties()
                    .rarity(CinderousRarity.CINDEROUS_RARITY_PROXY.getValue())
                    .stacksTo(6)
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(true))
                    .component(AquamiraeDataComponents.TOOLTIP, ItemTooltip.translate("tooltip.mana_sub_zero.pyrium_chakram"))
    ));

    public static final DeferredItem<Item> MITHRIL_CHAKRAM = ITEMS.register("mithril_chakram",
            () -> new MithrilChakramItem(new Item.Properties()
                    .rarity(Rarity.RARE)
                    .stacksTo(5)
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(true))
                    .component(AquamiraeDataComponents.TOOLTIP, ItemTooltip.translate("tooltip.mana_sub_zero.mithril_chakram"))
    ));


    /*
    *** Armor
     */

    public static final DeferredHolder<Item, Item> TERRIBLE_WARLOCK_HELMET = ITEMS.register("terrible_warlock_helmet", () ->
            new TerribleWarlockArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
                    .durability(ArmorItem.Type.HELMET.getDurability(37))
                    .component(AquamiraeDataComponents.ABILITY_SET, AbilitySetComponent.of(MsZAbilities.TERRIBLE_WARLOCK_ARMOR))
            ));

    public static final DeferredHolder<Item, Item> TERRIBLE_WARLOCK_CHESTPLATE = ITEMS.register("terrible_warlock_chestplate", () ->
            new TerribleWarlockArmorItem(ArmorItem.Type.CHESTPLATE,new Item.Properties()
                    .durability(ArmorItem.Type.CHESTPLATE.getDurability(37))
                    .component(AquamiraeDataComponents.ABILITY_SET, AbilitySetComponent.of(MsZAbilities.TERRIBLE_WARLOCK_ARMOR))
            ));

    public static final DeferredHolder<Item, Item> TERRIBLE_WARLOCK_LEGGINGS = ITEMS.register("terrible_warlock_leggings", () ->
            new TerribleWarlockArmorItem(ArmorItem.Type.LEGGINGS,new Item.Properties()
                    .durability(ArmorItem.Type.LEGGINGS.getDurability(37))
                    .component(AquamiraeDataComponents.ABILITY_SET, AbilitySetComponent.of(MsZAbilities.TERRIBLE_WARLOCK_ARMOR))
            ));

    public static final DeferredHolder<Item, Item> TERRIBLE_WARLOCK_BOOTS = ITEMS.register("terrible_warlock_boots", () ->
            new TerribleWarlockArmorItem(ArmorItem.Type.BOOTS,new Item.Properties()
                    .durability(ArmorItem.Type.BOOTS.getDurability(37))
                    .component(AquamiraeDataComponents.ABILITY_SET, AbilitySetComponent.of(MsZAbilities.TERRIBLE_WARLOCK_ARMOR))
            ));


    public static final DeferredHolder<Item, Item> ABYSSAL_WARLOCK_HELMET = ITEMS.register("abyssal_warlock_helmet", () ->
            new AbyssalWarlockArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
                    .durability(ArmorItem.Type.HELMET.getDurability(64))
                    .component(AquamiraeDataComponents.ABILITY_SET, AbilitySetComponent.of(MsZAbilities.ABYSSAL_WARLOCK_ARMOR))
            ));
    public static final DeferredHolder<Item, Item> ABYSSAL_WARLOCK_CHESTPLATE = ITEMS.register("abyssal_warlock_chestplate", () ->
            new AbyssalWarlockArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
                    .durability(ArmorItem.Type.CHESTPLATE.getDurability(64))
                    .component(AquamiraeDataComponents.ABILITY_SET, AbilitySetComponent.of(MsZAbilities.ABYSSAL_WARLOCK_ARMOR))
            ));
    public static final DeferredHolder<Item, Item> ABYSSAL_WARLOCK_LEGGINGS = ITEMS.register("abyssal_warlock_leggings", () ->
            new AbyssalWarlockArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
                    .durability(ArmorItem.Type.LEGGINGS.getDurability(64))
                    .component(AquamiraeDataComponents.ABILITY_SET, AbilitySetComponent.of(MsZAbilities.ABYSSAL_WARLOCK_ARMOR))
            ));
    public static final DeferredHolder<Item, Item> ABYSSAL_WARLOCK_BOOTS = ITEMS.register("abyssal_warlock_boots", () ->
            new AbyssalWarlockArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
                    .durability(ArmorItem.Type.BOOTS.getDurability(64))
                    .component(AquamiraeDataComponents.ABILITY_SET, AbilitySetComponent.of(MsZAbilities.ABYSSAL_WARLOCK_ARMOR))
            ));

    public static Collection<DeferredHolder<Item, ? extends Item>> getMsZItems()
    {
        return ITEMS.getEntries();
    }

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

}
