package com.harmonist.items.modifiers.equipment;

import com.harmonist.items.HarmonistItems;
import com.harmonist.items.modifiers.ArmorPiece;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class Armors {

    static final DeferredRegister.Items HELMETS     = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items CHESTPLATES = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items LEGGINGS    = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items BOOTS       = DeferredRegister.createItems(HarmonistItems.MODID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HarmonistItems.MODID);

    private static final ResourceKey<EquipmentAsset> COPPER_ASSET      = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "copper"));
    private static final ResourceKey<EquipmentAsset> IRON_ASSET        = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "iron"));
    private static final ResourceKey<EquipmentAsset> GOLDEN_ASSET      = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "golden"));
    public  static final ResourceKey<EquipmentAsset> FEATHERFALL_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "featherfall"));
    public  static final ResourceKey<EquipmentAsset> HELLFIRE_ASSET     = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "hellfire"));

    private static final Equippable HEAD_COPPER  = Equippable.builder(EquipmentSlot.HEAD).setAsset(COPPER_ASSET).build();
    private static final Equippable CHEST_COPPER = Equippable.builder(EquipmentSlot.CHEST).setAsset(COPPER_ASSET).build();
    private static final Equippable LEGS_COPPER  = Equippable.builder(EquipmentSlot.LEGS).setAsset(COPPER_ASSET).build();
    private static final Equippable FEET_COPPER  = Equippable.builder(EquipmentSlot.FEET).setAsset(COPPER_ASSET).build();

    private static final Equippable HEAD_IRON  = Equippable.builder(EquipmentSlot.HEAD).setAsset(IRON_ASSET).build();
    private static final Equippable CHEST_IRON = Equippable.builder(EquipmentSlot.CHEST).setAsset(IRON_ASSET).build();
    private static final Equippable LEGS_IRON  = Equippable.builder(EquipmentSlot.LEGS).setAsset(IRON_ASSET).build();
    private static final Equippable FEET_IRON  = Equippable.builder(EquipmentSlot.FEET).setAsset(IRON_ASSET).build();

    private static final Equippable HEAD_GOLDEN  = Equippable.builder(EquipmentSlot.HEAD).setAsset(GOLDEN_ASSET).build();
    private static final Equippable CHEST_GOLDEN = Equippable.builder(EquipmentSlot.CHEST).setAsset(GOLDEN_ASSET).build();
    private static final Equippable LEGS_GOLDEN  = Equippable.builder(EquipmentSlot.LEGS).setAsset(GOLDEN_ASSET).build();
    private static final Equippable FEET_GOLDEN  = Equippable.builder(EquipmentSlot.FEET).setAsset(GOLDEN_ASSET).build();

    public static final Equippable HEAD_FEATHERFALL  = Equippable.builder(EquipmentSlot.HEAD).setAsset(FEATHERFALL_ASSET).build();
    public static final Equippable CHEST_FEATHERFALL = Equippable.builder(EquipmentSlot.CHEST).setAsset(FEATHERFALL_ASSET).build();
    public static final Equippable LEGS_FEATHERFALL  = Equippable.builder(EquipmentSlot.LEGS).setAsset(FEATHERFALL_ASSET).build();
    public static final Equippable FEET_FEATHERFALL  = Equippable.builder(EquipmentSlot.FEET).setAsset(FEATHERFALL_ASSET).build();

    public static final Equippable HEAD_HELLFIRE  = Equippable.builder(EquipmentSlot.HEAD).setAsset(HELLFIRE_ASSET).build();
    public static final Equippable CHEST_HELLFIRE = Equippable.builder(EquipmentSlot.CHEST).setAsset(HELLFIRE_ASSET).build();
    public static final Equippable LEGS_HELLFIRE  = Equippable.builder(EquipmentSlot.LEGS).setAsset(HELLFIRE_ASSET).build();
    public static final Equippable FEET_HELLFIRE  = Equippable.builder(EquipmentSlot.FEET).setAsset(HELLFIRE_ASSET).build();

    // ── Helmets (9) ───────────────────────────────────────────────────────────
    public static final DeferredItem<ArmorPiece> COPPER_HELMET_COMMON   = reg("copper_helmet_common",   HELMETS, EquipmentSlotGroup.HEAD, HEAD_COPPER,  Attributes.MAX_HEALTH, 1.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> COPPER_HELMET_UNCOMMON = reg("copper_helmet_uncommon", HELMETS, EquipmentSlotGroup.HEAD, HEAD_COPPER,  Attributes.MAX_HEALTH, 2.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> COPPER_HELMET_RARE     = reg("copper_helmet_rare",     HELMETS, EquipmentSlotGroup.HEAD, HEAD_COPPER,  Attributes.MAX_HEALTH, 3.0, Rarity.RARE);

    public static final DeferredItem<ArmorPiece> IRON_HELMET_COMMON   = reg("iron_helmet_common",   HELMETS, EquipmentSlotGroup.HEAD, HEAD_IRON,  Attributes.MAX_HEALTH, 2.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> IRON_HELMET_UNCOMMON = reg("iron_helmet_uncommon", HELMETS, EquipmentSlotGroup.HEAD, HEAD_IRON,  Attributes.MAX_HEALTH, 3.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> IRON_HELMET_RARE     = reg("iron_helmet_rare",     HELMETS, EquipmentSlotGroup.HEAD, HEAD_IRON,  Attributes.MAX_HEALTH, 4.0, Rarity.RARE);

    public static final DeferredItem<ArmorPiece> GOLDEN_HELMET_COMMON   = reg("golden_helmet_common",   HELMETS, EquipmentSlotGroup.HEAD, HEAD_GOLDEN,  Attributes.MAX_HEALTH, 3.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> GOLDEN_HELMET_UNCOMMON = reg("golden_helmet_uncommon", HELMETS, EquipmentSlotGroup.HEAD, HEAD_GOLDEN,  Attributes.MAX_HEALTH, 4.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> GOLDEN_HELMET_RARE     = reg("golden_helmet_rare",     HELMETS, EquipmentSlotGroup.HEAD, HEAD_GOLDEN,  Attributes.MAX_HEALTH, 5.0, Rarity.RARE);

    // ── Chestplates (9) ───────────────────────────────────────────────────────
    public static final DeferredItem<ArmorPiece> COPPER_CHESTPLATE_COMMON   = reg("copper_chestplate_common",   CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_COPPER, Attributes.MAX_HEALTH, 1.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> COPPER_CHESTPLATE_UNCOMMON = reg("copper_chestplate_uncommon", CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_COPPER, Attributes.MAX_HEALTH, 2.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> COPPER_CHESTPLATE_RARE     = reg("copper_chestplate_rare",     CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_COPPER, Attributes.MAX_HEALTH, 3.0, Rarity.RARE);

    public static final DeferredItem<ArmorPiece> IRON_CHESTPLATE_COMMON   = reg("iron_chestplate_common",   CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_IRON, Attributes.MAX_HEALTH, 2.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> IRON_CHESTPLATE_UNCOMMON = reg("iron_chestplate_uncommon", CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_IRON, Attributes.MAX_HEALTH, 3.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> IRON_CHESTPLATE_RARE     = reg("iron_chestplate_rare",     CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_IRON, Attributes.MAX_HEALTH, 4.0, Rarity.RARE);

    public static final DeferredItem<ArmorPiece> GOLDEN_CHESTPLATE_COMMON   = reg("golden_chestplate_common",   CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_GOLDEN, Attributes.MAX_HEALTH, 3.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> GOLDEN_CHESTPLATE_UNCOMMON = reg("golden_chestplate_uncommon", CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_GOLDEN, Attributes.MAX_HEALTH, 4.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> GOLDEN_CHESTPLATE_RARE     = reg("golden_chestplate_rare",     CHESTPLATES, EquipmentSlotGroup.CHEST, CHEST_GOLDEN, Attributes.MAX_HEALTH, 5.0, Rarity.RARE);

    // ── Leggings (9) ──────────────────────────────────────────────────────────
    public static final DeferredItem<ArmorPiece> COPPER_LEGGINGS_COMMON   = reg("copper_leggings_common",   LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_COPPER, Attributes.MAX_HEALTH, 1.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> COPPER_LEGGINGS_UNCOMMON = reg("copper_leggings_uncommon", LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_COPPER, Attributes.MAX_HEALTH, 2.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> COPPER_LEGGINGS_RARE     = reg("copper_leggings_rare",     LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_COPPER, Attributes.MAX_HEALTH, 3.0, Rarity.RARE);

    public static final DeferredItem<ArmorPiece> IRON_LEGGINGS_COMMON   = reg("iron_leggings_common",   LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_IRON, Attributes.MAX_HEALTH, 2.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> IRON_LEGGINGS_UNCOMMON = reg("iron_leggings_uncommon", LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_IRON, Attributes.MAX_HEALTH, 3.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> IRON_LEGGINGS_RARE     = reg("iron_leggings_rare",     LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_IRON, Attributes.MAX_HEALTH, 4.0, Rarity.RARE);

    public static final DeferredItem<ArmorPiece> GOLDEN_LEGGINGS_COMMON   = reg("golden_leggings_common",   LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_GOLDEN, Attributes.MAX_HEALTH, 3.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> GOLDEN_LEGGINGS_UNCOMMON = reg("golden_leggings_uncommon", LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_GOLDEN, Attributes.MAX_HEALTH, 4.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> GOLDEN_LEGGINGS_RARE     = reg("golden_leggings_rare",     LEGGINGS, EquipmentSlotGroup.LEGS, LEGS_GOLDEN, Attributes.MAX_HEALTH, 5.0, Rarity.RARE);

    // ── Boots (9) ─────────────────────────────────────────────────────────────
    public static final DeferredItem<ArmorPiece> COPPER_BOOTS_COMMON   = reg("copper_boots_common",   BOOTS, EquipmentSlotGroup.FEET, FEET_COPPER, Attributes.MAX_HEALTH, 1.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> COPPER_BOOTS_UNCOMMON = reg("copper_boots_uncommon", BOOTS, EquipmentSlotGroup.FEET, FEET_COPPER, Attributes.MAX_HEALTH, 2.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> COPPER_BOOTS_RARE     = reg("copper_boots_rare",     BOOTS, EquipmentSlotGroup.FEET, FEET_COPPER, Attributes.MAX_HEALTH, 3.0, Rarity.RARE);

    public static final DeferredItem<ArmorPiece> IRON_BOOTS_COMMON   = reg("iron_boots_common",   BOOTS, EquipmentSlotGroup.FEET, FEET_IRON, Attributes.MAX_HEALTH, 2.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> IRON_BOOTS_UNCOMMON = reg("iron_boots_uncommon", BOOTS, EquipmentSlotGroup.FEET, FEET_IRON, Attributes.MAX_HEALTH, 3.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> IRON_BOOTS_RARE     = reg("iron_boots_rare",     BOOTS, EquipmentSlotGroup.FEET, FEET_IRON, Attributes.MAX_HEALTH, 4.0, Rarity.RARE);

    public static final DeferredItem<ArmorPiece> GOLDEN_BOOTS_COMMON   = reg("golden_boots_common",   BOOTS, EquipmentSlotGroup.FEET, FEET_GOLDEN, Attributes.MAX_HEALTH, 3.0, Rarity.COMMON);
    public static final DeferredItem<ArmorPiece> GOLDEN_BOOTS_UNCOMMON = reg("golden_boots_uncommon", BOOTS, EquipmentSlotGroup.FEET, FEET_GOLDEN, Attributes.MAX_HEALTH, 4.0, Rarity.UNCOMMON);
    public static final DeferredItem<ArmorPiece> GOLDEN_BOOTS_RARE     = reg("golden_boots_rare",     BOOTS, EquipmentSlotGroup.FEET, FEET_GOLDEN, Attributes.MAX_HEALTH, 5.0, Rarity.RARE);

    // ── Creative Tab ──────────────────────────────────────────────────────────
    @SuppressWarnings("unused")
    private static final DeferredHolder<CreativeModeTab, CreativeModeTab> ARMOR_TAB =
            TABS.register("armors", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.harmonistitems.armors"))
                    .withTabsBefore(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "rings"))
                    .icon(() -> GOLDEN_HELMET_RARE.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(COPPER_HELMET_COMMON.get());
                        output.accept(COPPER_HELMET_UNCOMMON.get());
                        output.accept(COPPER_HELMET_RARE.get());
                        output.accept(IRON_HELMET_COMMON.get());
                        output.accept(IRON_HELMET_UNCOMMON.get());
                        output.accept(IRON_HELMET_RARE.get());
                        output.accept(GOLDEN_HELMET_COMMON.get());
                        output.accept(GOLDEN_HELMET_UNCOMMON.get());
                        output.accept(GOLDEN_HELMET_RARE.get());
                        output.accept(COPPER_CHESTPLATE_COMMON.get());
                        output.accept(COPPER_CHESTPLATE_UNCOMMON.get());
                        output.accept(COPPER_CHESTPLATE_RARE.get());
                        output.accept(IRON_CHESTPLATE_COMMON.get());
                        output.accept(IRON_CHESTPLATE_UNCOMMON.get());
                        output.accept(IRON_CHESTPLATE_RARE.get());
                        output.accept(GOLDEN_CHESTPLATE_COMMON.get());
                        output.accept(GOLDEN_CHESTPLATE_UNCOMMON.get());
                        output.accept(GOLDEN_CHESTPLATE_RARE.get());
                        output.accept(COPPER_LEGGINGS_COMMON.get());
                        output.accept(COPPER_LEGGINGS_UNCOMMON.get());
                        output.accept(COPPER_LEGGINGS_RARE.get());
                        output.accept(IRON_LEGGINGS_COMMON.get());
                        output.accept(IRON_LEGGINGS_UNCOMMON.get());
                        output.accept(IRON_LEGGINGS_RARE.get());
                        output.accept(GOLDEN_LEGGINGS_COMMON.get());
                        output.accept(GOLDEN_LEGGINGS_UNCOMMON.get());
                        output.accept(GOLDEN_LEGGINGS_RARE.get());
                        output.accept(COPPER_BOOTS_COMMON.get());
                        output.accept(COPPER_BOOTS_UNCOMMON.get());
                        output.accept(COPPER_BOOTS_RARE.get());
                        output.accept(IRON_BOOTS_COMMON.get());
                        output.accept(IRON_BOOTS_UNCOMMON.get());
                        output.accept(IRON_BOOTS_RARE.get());
                        output.accept(GOLDEN_BOOTS_COMMON.get());
                        output.accept(GOLDEN_BOOTS_UNCOMMON.get());
                        output.accept(GOLDEN_BOOTS_RARE.get());
                        output.accept(Featherfall.HELMET.get());
                        output.accept(Featherfall.CHESTPLATE.get());
                        output.accept(Featherfall.LEGGINGS_.get());
                        output.accept(Featherfall.BOOTS_.get());
                        output.accept(Hellfire.HELMET.get());
                        output.accept(Hellfire.CHESTPLATE.get());
                        output.accept(Hellfire.LEGGINGS_.get());
                        output.accept(Hellfire.BOOTS_.get());
                    })
                    .build());

    // ── Bootstrap ─────────────────────────────────────────────────────────────
    public static void register(IEventBus modEventBus) {
        HELMETS.register(modEventBus);
        CHESTPLATES.register(modEventBus);
        LEGGINGS.register(modEventBus);
        BOOTS.register(modEventBus);
        TABS.register(modEventBus);
    }

    // ── Registration helper ────────────────────────────────────────────────────
    private static DeferredItem<ArmorPiece> reg(
            String id, DeferredRegister.Items reg,
            EquipmentSlotGroup group, Equippable equippable,
            Holder<Attribute> attr, double val, Rarity rarity) {
        return reg.registerItem(id, props -> {
            ItemAttributeModifiers mods = ItemAttributeModifiers.builder()
                    .add(attr,
                            new AttributeModifier(
                                    Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id),
                                    val, AttributeModifier.Operation.ADD_VALUE),
                            group)
                    .build();
            return new ArmorPiece(props.stacksTo(1).rarity(rarity)
                    .component(DataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(DataComponents.EQUIPPABLE, equippable), null);
        });
    }

    private Armors() {}
}
