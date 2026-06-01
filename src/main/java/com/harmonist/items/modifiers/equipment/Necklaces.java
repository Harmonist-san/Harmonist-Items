package com.harmonist.items.modifiers.equipment;

import com.harmonist.items.HarmonistItems;
import com.harmonist.items.modifiers.NecklaceItem;

import eu.pb4.trinkets.api.component.TrinketDataComponents;
import eu.pb4.trinkets.api.component.TrinketEquippable;
import eu.pb4.trinkets.api.component.TrinketsAttributeModifiersComponent;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class Necklaces {

    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HarmonistItems.MODID);

    // ── Tier 1 — Copper — Attack Damage ───────────────────────────────────────
    public static final DeferredItem<NecklaceItem> COPPER_NECKLACE_COMMON   = reg("copper_necklace_common",   Attributes.ATTACK_DAMAGE, 1.0, Rarity.COMMON);
    public static final DeferredItem<NecklaceItem> COPPER_NECKLACE_UNCOMMON = reg("copper_necklace_uncommon", Attributes.ATTACK_DAMAGE, 2.0, Rarity.UNCOMMON);
    public static final DeferredItem<NecklaceItem> COPPER_NECKLACE_RARE     = reg("copper_necklace_rare",     Attributes.ATTACK_DAMAGE, 3.0, Rarity.RARE);

    // ── Tier 2 — Iron — Attack Damage ─────────────────────────────────────────
    public static final DeferredItem<NecklaceItem> IRON_NECKLACE_COMMON   = reg("iron_necklace_common",   Attributes.ATTACK_DAMAGE, 2.0, Rarity.COMMON);
    public static final DeferredItem<NecklaceItem> IRON_NECKLACE_UNCOMMON = reg("iron_necklace_uncommon", Attributes.ATTACK_DAMAGE, 3.0, Rarity.UNCOMMON);
    public static final DeferredItem<NecklaceItem> IRON_NECKLACE_RARE     = reg("iron_necklace_rare",     Attributes.ATTACK_DAMAGE, 4.0, Rarity.RARE);

    // ── Tier 3 — Gold — Attack Damage ─────────────────────────────────────────
    public static final DeferredItem<NecklaceItem> GOLDEN_NECKLACE_COMMON   = reg("golden_necklace_common",   Attributes.ATTACK_DAMAGE, 3.0, Rarity.COMMON);
    public static final DeferredItem<NecklaceItem> GOLDEN_NECKLACE_UNCOMMON = reg("golden_necklace_uncommon", Attributes.ATTACK_DAMAGE, 4.0, Rarity.UNCOMMON);
    public static final DeferredItem<NecklaceItem> GOLDEN_NECKLACE_RARE     = reg("golden_necklace_rare",     Attributes.ATTACK_DAMAGE, 5.0, Rarity.RARE);

    // ── Bootstrap ─────────────────────────────────────────────────────────────
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }

    // ── Registration helper ────────────────────────────────────────────────────
    private static DeferredItem<NecklaceItem> reg(String id, Holder<Attribute> attr, double val, Rarity rarity) {
        return ITEMS.registerItem(id, props -> {
            TrinketsAttributeModifiersComponent mods = TrinketsAttributeModifiersComponent.builder()
                    .add(attr,
                            new AttributeModifier(
                                    Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id),
                                    val, AttributeModifier.Operation.ADD_VALUE))
                    .build();
            TrinketEquippable equippable = TrinketEquippable.DEFAULT
                    .withSlots("trinkets:necklace/necklace");
            return new NecklaceItem(props.stacksTo(1).rarity(rarity)
                    .component(TrinketDataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(TrinketDataComponents.EQUIPMENT, equippable), null);
        });
    }

    private Necklaces() {}
}
