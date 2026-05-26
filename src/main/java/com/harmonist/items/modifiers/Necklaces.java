package com.harmonist.items.modifiers;

import java.util.List;

import com.harmonist.items.HarmonistItems;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class Necklaces {

    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HarmonistItems.MODID);

    // TIER 1 (1 attribute)
    public static final DeferredItem<Item> COPPER_NECKLACE_MAX_HEALTH_TIER_1    = reg("copper_necklace_max_health_tier_1",    Attributes.MAX_HEALTH,    0.10, Rarity.COMMON,   "Tier 1");
    public static final DeferredItem<Item> COPPER_NECKLACE_ATTACK_DAMAGE_TIER_1 = reg("copper_necklace_attack_damage_tier_1", Attributes.ATTACK_DAMAGE, 0.10, Rarity.COMMON,   "Tier 1");
    public static final DeferredItem<Item> COPPER_NECKLACE_ATTACK_SPEED_TIER_1  = reg("copper_necklace_attack_speed_tier_1",  Attributes.ATTACK_SPEED,  0.10, Rarity.COMMON,   "Tier 1");
    public static final DeferredItem<Item> IRON_NECKLACE_MAX_HEALTH_TIER_1      = reg("iron_necklace_max_health_tier_1",      Attributes.MAX_HEALTH,    0.20, Rarity.UNCOMMON, "Tier 1");
    public static final DeferredItem<Item> IRON_NECKLACE_ATTACK_DAMAGE_TIER_1   = reg("iron_necklace_attack_damage_tier_1",   Attributes.ATTACK_DAMAGE, 0.20, Rarity.UNCOMMON, "Tier 1");
    public static final DeferredItem<Item> IRON_NECKLACE_ATTACK_SPEED_TIER_1    = reg("iron_necklace_attack_speed_tier_1",    Attributes.ATTACK_SPEED,  0.20, Rarity.UNCOMMON, "Tier 1");
    public static final DeferredItem<Item> GOLDEN_NECKLACE_MAX_HEALTH_TIER_1    = reg("golden_necklace_max_health_tier_1",    Attributes.MAX_HEALTH,    0.30, Rarity.RARE,     "Tier 1");
    public static final DeferredItem<Item> GOLDEN_NECKLACE_ATTACK_DAMAGE_TIER_1 = reg("golden_necklace_attack_damage_tier_1", Attributes.ATTACK_DAMAGE, 0.30, Rarity.RARE,     "Tier 1");
    public static final DeferredItem<Item> GOLDEN_NECKLACE_ATTACK_SPEED_TIER_1  = reg("golden_necklace_attack_speed_tier_1",  Attributes.ATTACK_SPEED,  0.30, Rarity.RARE,     "Tier 1");

    // TIER 2 (2 attributes)
    public static final DeferredItem<Item> COPPER_NECKLACE_MAX_HEALTH_ATTACK_DAMAGE_TIER_2   = reg2("copper_necklace_max_health_attack_damage_tier_2",   Attributes.MAX_HEALTH,    0.10, Attributes.ATTACK_DAMAGE, 0.10, Rarity.COMMON,   "Tier 2");
    public static final DeferredItem<Item> COPPER_NECKLACE_MAX_HEALTH_ATTACK_SPEED_TIER_2    = reg2("copper_necklace_max_health_attack_speed_tier_2",    Attributes.MAX_HEALTH,    0.10, Attributes.ATTACK_SPEED,  0.10, Rarity.COMMON,   "Tier 2");
    public static final DeferredItem<Item> COPPER_NECKLACE_ATTACK_DAMAGE_ATTACK_SPEED_TIER_2 = reg2("copper_necklace_attack_damage_attack_speed_tier_2", Attributes.ATTACK_DAMAGE, 0.10, Attributes.ATTACK_SPEED,  0.10, Rarity.COMMON,   "Tier 2");
    public static final DeferredItem<Item> IRON_NECKLACE_MAX_HEALTH_ATTACK_DAMAGE_TIER_2     = reg2("iron_necklace_max_health_attack_damage_tier_2",     Attributes.MAX_HEALTH,    0.20, Attributes.ATTACK_DAMAGE, 0.20, Rarity.UNCOMMON, "Tier 2");
    public static final DeferredItem<Item> IRON_NECKLACE_MAX_HEALTH_ATTACK_SPEED_TIER_2      = reg2("iron_necklace_max_health_attack_speed_tier_2",      Attributes.MAX_HEALTH,    0.20, Attributes.ATTACK_SPEED,  0.20, Rarity.UNCOMMON, "Tier 2");
    public static final DeferredItem<Item> IRON_NECKLACE_ATTACK_DAMAGE_ATTACK_SPEED_TIER_2   = reg2("iron_necklace_attack_damage_attack_speed_tier_2",   Attributes.ATTACK_DAMAGE, 0.20, Attributes.ATTACK_SPEED,  0.20, Rarity.UNCOMMON, "Tier 2");
    public static final DeferredItem<Item> GOLDEN_NECKLACE_MAX_HEALTH_ATTACK_DAMAGE_TIER_2   = reg2("golden_necklace_max_health_attack_damage_tier_2",   Attributes.MAX_HEALTH,    0.30, Attributes.ATTACK_DAMAGE, 0.30, Rarity.RARE,     "Tier 2");
    public static final DeferredItem<Item> GOLDEN_NECKLACE_MAX_HEALTH_ATTACK_SPEED_TIER_2    = reg2("golden_necklace_max_health_attack_speed_tier_2",    Attributes.MAX_HEALTH,    0.30, Attributes.ATTACK_SPEED,  0.30, Rarity.RARE,     "Tier 2");
    public static final DeferredItem<Item> GOLDEN_NECKLACE_ATTACK_DAMAGE_ATTACK_SPEED_TIER_2 = reg2("golden_necklace_attack_damage_attack_speed_tier_2", Attributes.ATTACK_DAMAGE, 0.30, Attributes.ATTACK_SPEED,  0.30, Rarity.RARE,     "Tier 2");

    // TIER 3 (3 attributes)
    public static final DeferredItem<Item> COPPER_NECKLACE_TIER_3 = reg3("copper_necklace_tier_3", 0.10, 0.10, 0.10, Rarity.COMMON,   "Tier 3");
    public static final DeferredItem<Item> IRON_NECKLACE_TIER_3   = reg3("iron_necklace_tier_3",   0.20, 0.20, 0.20, Rarity.UNCOMMON, "Tier 3");
    public static final DeferredItem<Item> GOLDEN_NECKLACE_TIER_3 = reg3("golden_necklace_tier_3", 0.30, 0.30, 0.30, Rarity.RARE,     "Tier 3");

    static final DeferredItem<Item> GOLDEN_NECKLACE_ICON = ITEMS.registerItem("golden_necklace",
            props -> new Item(props.stacksTo(1)));

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }

    private static ItemLore loreOf(String tier) {
        return new ItemLore(List.of(
                Component.literal(tier).withStyle(s -> s.withColor(ChatFormatting.GRAY).withItalic(false))));
    }

    private static DeferredItem<Item> reg3(String id,
            double valHealth, double valDamage, double valSpeed,
            Rarity rarity, String tier) {
        return ITEMS.registerItem(id, props -> {
            ItemAttributeModifiers mods = ItemAttributeModifiers.builder()
                    .add(Attributes.MAX_HEALTH,    new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_necklace_0"), valHealth, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
                    .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_necklace_1"), valDamage, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
                    .add(Attributes.ATTACK_SPEED,  new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_necklace_2"), valSpeed,  AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
                    .build();
            return new Item(props.stacksTo(1).rarity(rarity)
                    .component(DataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(DataComponents.LORE, loreOf(tier)));
        });
    }

    private static DeferredItem<Item> reg2(String id,
            Holder<Attribute> attr1, double val1,
            Holder<Attribute> attr2, double val2,
            Rarity rarity, String tier) {
        return ITEMS.registerItem(id, props -> {
            ItemAttributeModifiers mods = ItemAttributeModifiers.builder()
                    .add(attr1, new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_necklace_0"), val1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
                    .add(attr2, new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_necklace_1"), val2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
                    .build();
            return new Item(props.stacksTo(1).rarity(rarity)
                    .component(DataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(DataComponents.LORE, loreOf(tier)));
        });
    }

    private static DeferredItem<Item> reg(String id, Holder<Attribute> attribute, double value, Rarity rarity, String tier) {
        return ITEMS.registerItem(id, props -> {
            ItemAttributeModifiers mods = ItemAttributeModifiers.builder()
                    .add(attribute,
                         new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_necklace_0"), value, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                         EquipmentSlotGroup.ANY)
                    .build();
            return new Item(props.stacksTo(1).rarity(rarity)
                    .component(DataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(DataComponents.LORE, loreOf(tier)));
        });
    }

    private Necklaces() {}
}
