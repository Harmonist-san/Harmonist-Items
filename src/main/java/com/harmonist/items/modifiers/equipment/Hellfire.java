package com.harmonist.items.modifiers.equipment;

import com.harmonist.items.HarmonistItems;
import com.harmonist.items.modifiers.ArmorPiece;
import com.harmonist.items.modifiers.NecklaceItem;
import com.harmonist.items.modifiers.RingItem;
import com.harmonist.items.modifiers.SetRegistry;
import com.harmonist.items.modifiers.SetDefinition;
import com.harmonist.items.modifiers.SetBonusEntry;
import com.harmonist.api.mechanics.modifiers.AbsorbChance;
import com.harmonist.api.mechanics.modifiers.Barrier;
import com.harmonist.api.mechanics.modifiers.BlockChance;
import com.harmonist.api.mechanics.modifiers.DamageReduction;
import com.harmonist.api.mechanics.modifiers.DeflectChance;

import eu.pb4.trinkets.api.component.TrinketDataComponents;
import eu.pb4.trinkets.api.component.TrinketEquippable;
import eu.pb4.trinkets.api.component.TrinketsAttributeModifiersComponent;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE;

/**
 * Epic Hellfire 6-piece set: Helmet, Chestplate, Leggings, Boots, Ring, Necklace.
 *
 * Base stats (always active, independent of set):
 *  - Helmet/Chestplate/Leggings/Boots: +5 Max Health (ADD_VALUE)
 *  - Ring: +0.5 Attack Speed (ADD_VALUE via Trinkets)
 *  - Necklace: +5.0 Attack Damage (ADD_VALUE via Trinkets)
 *
 * Set bonuses (per-threshold):
 *  2-piece: +8% Damage Reduction
 *  3-piece: +8% Block Chance
 *  4-piece: +8% Barrier
 *  5-piece: +6% Deflect Chance
 *  6-piece: +6% Absorb Chance
 */
public final class Hellfire {

    static final DeferredRegister.Items HELMETS     = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items CHESTPLATES = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items LEGGINGS    = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items BOOTS       = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items TRINKETS    = DeferredRegister.createItems(HarmonistItems.MODID);

    private static final String SET_ID = "hellfire";

    public static final DeferredItem<ArmorPiece> HELMET     = regArmor("hellfire_helmet",     HELMETS,     EquipmentSlotGroup.HEAD,  Armors.HEAD_HELLFIRE);
    public static final DeferredItem<ArmorPiece> CHESTPLATE = regArmor("hellfire_chestplate", CHESTPLATES, EquipmentSlotGroup.CHEST, Armors.CHEST_HELLFIRE);
    public static final DeferredItem<ArmorPiece> LEGGINGS_  = regArmor("hellfire_leggings",   LEGGINGS,    EquipmentSlotGroup.LEGS,  Armors.LEGS_HELLFIRE);
    public static final DeferredItem<ArmorPiece> BOOTS_     = regArmor("hellfire_boots",      BOOTS,       EquipmentSlotGroup.FEET,  Armors.FEET_HELLFIRE);

    public static final DeferredItem<RingItem>     RING     = regRing();
    public static final DeferredItem<NecklaceItem> NECKLACE = regNecklace();

    private static void registerSet() {
        SetRegistry.register(new SetDefinition(SET_ID,
                Component.translatable("set.harmonistitems.hellfire"), 6,
                List.of(
                        new SetBonusEntry(2, DamageReduction.DAMAGE_REDUCTION, 0.08, ADD_VALUE),
                        new SetBonusEntry(3, BlockChance.BLOCK_CHANCE,         0.08, ADD_VALUE),
                        new SetBonusEntry(4, Barrier.BARRIER,                  0.08, ADD_VALUE),
                        new SetBonusEntry(5, DeflectChance.DEFLECT_CHANCE,     0.06, ADD_VALUE),
                        new SetBonusEntry(6, AbsorbChance.ABSORB_CHANCE,       0.06, ADD_VALUE)
                )));
    }

    public static void register(IEventBus modEventBus) {
        HELMETS.register(modEventBus);
        CHESTPLATES.register(modEventBus);
        LEGGINGS.register(modEventBus);
        BOOTS.register(modEventBus);
        TRINKETS.register(modEventBus);
        registerSet();
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private static DeferredItem<ArmorPiece> regArmor(String id, DeferredRegister.Items reg,
            EquipmentSlotGroup group, Equippable equippable) {
        return reg.registerItem(id, props -> {
            ItemAttributeModifiers mods = ItemAttributeModifiers.builder()
                    .add(Attributes.MAX_HEALTH,
                            new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id),
                                    5.0, ADD_VALUE),
                            group)
                    .build();
            return new ArmorPiece(props.stacksTo(1).rarity(Rarity.EPIC)
                    .component(DataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(DataComponents.EQUIPPABLE, equippable), SET_ID);
        });
    }

    private static DeferredItem<RingItem> regRing() {
        return TRINKETS.registerItem("hellfire_ring", props -> {
            TrinketsAttributeModifiersComponent mods = TrinketsAttributeModifiersComponent.builder()
                    .add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "hellfire_ring"),
                                    0.5, ADD_VALUE))
                    .build();
            TrinketEquippable equippable = TrinketEquippable.DEFAULT.withSlots("trinkets:ring/ring");
            return new RingItem(props.stacksTo(1).rarity(Rarity.EPIC)
                    .component(TrinketDataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(TrinketDataComponents.EQUIPMENT, equippable), SET_ID);
        });
    }

    private static DeferredItem<NecklaceItem> regNecklace() {
        return TRINKETS.registerItem("hellfire_necklace", props -> {
            TrinketsAttributeModifiersComponent mods = TrinketsAttributeModifiersComponent.builder()
                    .add(Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "hellfire_necklace"),
                                    5.0, ADD_VALUE))
                    .build();
            TrinketEquippable equippable = TrinketEquippable.DEFAULT.withSlots("trinkets:necklace/necklace");
            return new NecklaceItem(props.stacksTo(1).rarity(Rarity.EPIC)
                    .component(TrinketDataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(TrinketDataComponents.EQUIPMENT, equippable), SET_ID);
        });
    }

    private Hellfire() {}
}
