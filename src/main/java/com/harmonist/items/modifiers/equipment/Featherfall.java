package com.harmonist.items.modifiers.equipment;

import com.harmonist.items.HarmonistItems;
import com.harmonist.items.modifiers.ArmorPiece;
import com.harmonist.items.modifiers.NecklaceItem;
import com.harmonist.items.modifiers.RingItem;
import com.harmonist.items.modifiers.SetRegistry;
import com.harmonist.items.modifiers.SetDefinition;
import com.harmonist.items.modifiers.SetBonusEntry;
import com.harmonist.api.mechanics.modifiers.DualStrike;
import com.harmonist.api.mechanics.modifiers.EmpowerChance;
import com.harmonist.api.mechanics.modifiers.QuadStrike;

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

import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE;
import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE;

/**
 * Epic Featherfall 6-piece set: Helmet, Chestplate, Leggings, Boots, Ring, Necklace.
 *
 * Base stats (always active, independent of set):
 *  - Helmet/Chestplate/Leggings/Boots: +5 Max Health (ADD_VALUE)
 *  - Ring: +0.5 Attack Speed (ADD_VALUE via Trinkets)
 *  - Necklace: +5.0 Attack Damage (ADD_VALUE via Trinkets)
 *
 * Set bonuses (per-threshold):
 *  2-piece: +8% Attack Damage
 *  3-piece: +8% Attack Speed
 *  4-piece: +8% Dual Strike
 *  5-piece: +8% Empower Chance
 *  6-piece: +4%  Quad Strike
 */
public final class Featherfall {

    static final DeferredRegister.Items HELMETS     = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items CHESTPLATES = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items LEGGINGS    = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items BOOTS       = DeferredRegister.createItems(HarmonistItems.MODID);
    static final DeferredRegister.Items TRINKETS    = DeferredRegister.createItems(HarmonistItems.MODID);

    private static final String SET_ID = "featherfall";

    public static final DeferredItem<ArmorPiece> HELMET     = regArmor("featherfall_helmet",     HELMETS,     EquipmentSlotGroup.HEAD,  Armors.HEAD_FEATHERFALL);
    public static final DeferredItem<ArmorPiece> CHESTPLATE = regArmor("featherfall_chestplate", CHESTPLATES, EquipmentSlotGroup.CHEST, Armors.CHEST_FEATHERFALL);
    public static final DeferredItem<ArmorPiece> LEGGINGS_  = regArmor("featherfall_leggings",   LEGGINGS,    EquipmentSlotGroup.LEGS,  Armors.LEGS_FEATHERFALL);
    public static final DeferredItem<ArmorPiece> BOOTS_     = regArmor("featherfall_boots",      BOOTS,       EquipmentSlotGroup.FEET,  Armors.FEET_FEATHERFALL);

    public static final DeferredItem<RingItem>     RING     = regRing();
    public static final DeferredItem<NecklaceItem> NECKLACE = regNecklace();

    private static void registerSet() {
        SetRegistry.register(new SetDefinition(SET_ID,
                Component.translatable("set.harmonistitems.featherfall"), 6,
                List.of(
                        new SetBonusEntry(2, Attributes.ATTACK_DAMAGE,     0.08, ADD_MULTIPLIED_BASE),
                        new SetBonusEntry(3, Attributes.ATTACK_SPEED,      0.08, ADD_MULTIPLIED_BASE),
                        new SetBonusEntry(4, DualStrike.DUAL_STRIKE,       0.08, ADD_VALUE),
                        new SetBonusEntry(5, EmpowerChance.EMPOWER_CHANCE, 0.08, ADD_VALUE),
                        new SetBonusEntry(6, QuadStrike.QUAD_STRIKE,       0.04, ADD_VALUE)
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
        return TRINKETS.registerItem("featherfall_ring", props -> {
            TrinketsAttributeModifiersComponent mods = TrinketsAttributeModifiersComponent.builder()
                    .add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "featherfall_ring"),
                                    0.5, ADD_VALUE))
                    .build();
            TrinketEquippable equippable = TrinketEquippable.DEFAULT.withSlots("trinkets:ring/ring");
            return new RingItem(props.stacksTo(1).rarity(Rarity.EPIC)
                    .component(TrinketDataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(TrinketDataComponents.EQUIPMENT, equippable), SET_ID);
        });
    }

    private static DeferredItem<NecklaceItem> regNecklace() {
        return TRINKETS.registerItem("featherfall_necklace", props -> {
            TrinketsAttributeModifiersComponent mods = TrinketsAttributeModifiersComponent.builder()
                    .add(Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Identifier.fromNamespaceAndPath(HarmonistItems.MODID, "featherfall_necklace"),
                                    5.0, ADD_VALUE))
                    .build();
            TrinketEquippable equippable = TrinketEquippable.DEFAULT.withSlots("trinkets:necklace/necklace");
            return new NecklaceItem(props.stacksTo(1).rarity(Rarity.EPIC)
                    .component(TrinketDataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(TrinketDataComponents.EQUIPMENT, equippable), SET_ID);
        });
    }

    private Featherfall() {}
}
