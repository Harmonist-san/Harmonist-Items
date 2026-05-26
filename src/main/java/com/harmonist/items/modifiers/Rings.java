package com.harmonist.items.modifiers;

import java.util.List;

import com.harmonist.items.HarmonistItems;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class Rings {

    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HarmonistItems.MODID);
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HarmonistItems.MODID);

    // TIER 1 (1 attribute)
    public static final DeferredItem<Item> COPPER_RING_MAX_HEALTH_TIER_1    = reg("copper_ring_max_health_tier_1",    Attributes.MAX_HEALTH,    0.10, Rarity.COMMON,   "Tier 1");
    public static final DeferredItem<Item> COPPER_RING_ATTACK_DAMAGE_TIER_1 = reg("copper_ring_attack_damage_tier_1", Attributes.ATTACK_DAMAGE, 0.10, Rarity.COMMON,   "Tier 1");
    public static final DeferredItem<Item> COPPER_RING_ATTACK_SPEED_TIER_1  = reg("copper_ring_attack_speed_tier_1",  Attributes.ATTACK_SPEED,  0.10, Rarity.COMMON,   "Tier 1");
    public static final DeferredItem<Item> IRON_RING_MAX_HEALTH_TIER_1      = reg("iron_ring_max_health_tier_1",      Attributes.MAX_HEALTH,    0.20, Rarity.UNCOMMON, "Tier 1");
    public static final DeferredItem<Item> IRON_RING_ATTACK_DAMAGE_TIER_1   = reg("iron_ring_attack_damage_tier_1",   Attributes.ATTACK_DAMAGE, 0.20, Rarity.UNCOMMON, "Tier 1");
    public static final DeferredItem<Item> IRON_RING_ATTACK_SPEED_TIER_1    = reg("iron_ring_attack_speed_tier_1",    Attributes.ATTACK_SPEED,  0.20, Rarity.UNCOMMON, "Tier 1");
    public static final DeferredItem<Item> GOLDEN_RING_MAX_HEALTH_TIER_1    = reg("golden_ring_max_health_tier_1",    Attributes.MAX_HEALTH,    0.30, Rarity.RARE,     "Tier 1");
    public static final DeferredItem<Item> GOLDEN_RING_ATTACK_DAMAGE_TIER_1 = reg("golden_ring_attack_damage_tier_1", Attributes.ATTACK_DAMAGE, 0.30, Rarity.RARE,     "Tier 1");
    public static final DeferredItem<Item> GOLDEN_RING_ATTACK_SPEED_TIER_1  = reg("golden_ring_attack_speed_tier_1",  Attributes.ATTACK_SPEED,  0.30, Rarity.RARE,     "Tier 1");

    // TIER 2 (2 attributes)
    public static final DeferredItem<Item> COPPER_RING_MAX_HEALTH_ATTACK_DAMAGE_TIER_2   = reg2("copper_ring_max_health_attack_damage_tier_2",   Attributes.MAX_HEALTH,    0.10, Attributes.ATTACK_DAMAGE, 0.10, Rarity.COMMON,   "Tier 2");
    public static final DeferredItem<Item> COPPER_RING_MAX_HEALTH_ATTACK_SPEED_TIER_2    = reg2("copper_ring_max_health_attack_speed_tier_2",    Attributes.MAX_HEALTH,    0.10, Attributes.ATTACK_SPEED,  0.10, Rarity.COMMON,   "Tier 2");
    public static final DeferredItem<Item> COPPER_RING_ATTACK_DAMAGE_ATTACK_SPEED_TIER_2 = reg2("copper_ring_attack_damage_attack_speed_tier_2", Attributes.ATTACK_DAMAGE, 0.10, Attributes.ATTACK_SPEED,  0.10, Rarity.COMMON,   "Tier 2");
    public static final DeferredItem<Item> IRON_RING_MAX_HEALTH_ATTACK_DAMAGE_TIER_2     = reg2("iron_ring_max_health_attack_damage_tier_2",     Attributes.MAX_HEALTH,    0.20, Attributes.ATTACK_DAMAGE, 0.20, Rarity.UNCOMMON, "Tier 2");
    public static final DeferredItem<Item> IRON_RING_MAX_HEALTH_ATTACK_SPEED_TIER_2      = reg2("iron_ring_max_health_attack_speed_tier_2",      Attributes.MAX_HEALTH,    0.20, Attributes.ATTACK_SPEED,  0.20, Rarity.UNCOMMON, "Tier 2");
    public static final DeferredItem<Item> IRON_RING_ATTACK_DAMAGE_ATTACK_SPEED_TIER_2   = reg2("iron_ring_attack_damage_attack_speed_tier_2",   Attributes.ATTACK_DAMAGE, 0.20, Attributes.ATTACK_SPEED,  0.20, Rarity.UNCOMMON, "Tier 2");
    public static final DeferredItem<Item> GOLDEN_RING_MAX_HEALTH_ATTACK_DAMAGE_TIER_2   = reg2("golden_ring_max_health_attack_damage_tier_2",   Attributes.MAX_HEALTH,    0.30, Attributes.ATTACK_DAMAGE, 0.30, Rarity.RARE,     "Tier 2");
    public static final DeferredItem<Item> GOLDEN_RING_MAX_HEALTH_ATTACK_SPEED_TIER_2    = reg2("golden_ring_max_health_attack_speed_tier_2",    Attributes.MAX_HEALTH,    0.30, Attributes.ATTACK_SPEED,  0.30, Rarity.RARE,     "Tier 2");
    public static final DeferredItem<Item> GOLDEN_RING_ATTACK_DAMAGE_ATTACK_SPEED_TIER_2 = reg2("golden_ring_attack_damage_attack_speed_tier_2", Attributes.ATTACK_DAMAGE, 0.30, Attributes.ATTACK_SPEED,  0.30, Rarity.RARE,     "Tier 2");

    // TIER 3 (3 attributes)
    public static final DeferredItem<Item> COPPER_RING_TIER_3 = reg3("copper_ring_tier_3", 0.10, 0.10, 0.10, Rarity.COMMON,   "Tier 3");
    public static final DeferredItem<Item> IRON_RING_TIER_3   = reg3("iron_ring_tier_3",   0.20, 0.20, 0.20, Rarity.UNCOMMON, "Tier 3");
    public static final DeferredItem<Item> GOLDEN_RING_TIER_3 = reg3("golden_ring_tier_3", 0.30, 0.30, 0.30, Rarity.RARE,     "Tier 3");

    private static final DeferredItem<Item> GOLDEN_RING_ICON = ITEMS.registerItem("golden_ring",
            props -> new Item(props.stacksTo(1)));

    private static final DeferredHolder<CreativeModeTab, CreativeModeTab> RINGS_TAB = TABS.register("rings", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.harmonistitems.rings"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> GOLDEN_RING_ICON.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                            ITEMS.getEntries().stream()
                                    .filter(h -> h != GOLDEN_RING_ICON)
                                    .forEach(h -> output.accept(h.get()));
                            Necklaces.ITEMS.getEntries().stream()
                                    .filter(h -> h != Necklaces.GOLDEN_NECKLACE_ICON)
                                    .forEach(h -> output.accept(h.get()));
                    })
                    .build());

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        TABS.register(modEventBus);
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
                    .add(Attributes.MAX_HEALTH,    new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_ring_0"), valHealth, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
                    .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_ring_1"), valDamage, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
                    .add(Attributes.ATTACK_SPEED,  new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_ring_2"), valSpeed,  AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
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
                    .add(attr1, new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_ring_0"), val1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
                    .add(attr2, new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_ring_1"), val2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.ANY)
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
                         new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id + "_ring_0"), value, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                         EquipmentSlotGroup.ANY)
                    .build();
            return new Item(props.stacksTo(1).rarity(rarity)
                    .component(DataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(DataComponents.LORE, loreOf(tier)));
        });
    }

    private Rings() {}
}