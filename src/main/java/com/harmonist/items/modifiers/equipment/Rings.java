package com.harmonist.items.modifiers.equipment;

import com.harmonist.items.HarmonistItems;
import com.harmonist.items.modifiers.RingItem;
import eu.pb4.trinkets.api.component.TrinketDataComponents;
import eu.pb4.trinkets.api.component.TrinketEquippable;
import eu.pb4.trinkets.api.component.TrinketsAttributeModifiersComponent;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class Rings {

    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HarmonistItems.MODID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HarmonistItems.MODID);

    // ── Tier 1 — Copper — Attack Speed ────────────────────────────────────────
    public static final DeferredItem<RingItem> COPPER_RING_COMMON   = reg("copper_ring_common",   Attributes.ATTACK_SPEED, 0.10, Rarity.COMMON);
    public static final DeferredItem<RingItem> COPPER_RING_UNCOMMON = reg("copper_ring_uncommon", Attributes.ATTACK_SPEED, 0.20, Rarity.UNCOMMON);
    public static final DeferredItem<RingItem> COPPER_RING_RARE     = reg("copper_ring_rare",     Attributes.ATTACK_SPEED, 0.30, Rarity.RARE);

    // ── Tier 2 — Iron — Attack Speed ──────────────────────────────────────────
    public static final DeferredItem<RingItem> IRON_RING_COMMON   = reg("iron_ring_common",   Attributes.ATTACK_SPEED, 0.20, Rarity.COMMON);
    public static final DeferredItem<RingItem> IRON_RING_UNCOMMON = reg("iron_ring_uncommon", Attributes.ATTACK_SPEED, 0.30, Rarity.UNCOMMON);
    public static final DeferredItem<RingItem> IRON_RING_RARE     = reg("iron_ring_rare",     Attributes.ATTACK_SPEED, 0.40, Rarity.RARE);

    // ── Tier 3 — Gold — Attack Speed ──────────────────────────────────────────
    public static final DeferredItem<RingItem> GOLDEN_RING_COMMON   = reg("golden_ring_common",   Attributes.ATTACK_SPEED, 0.30, Rarity.COMMON);
    public static final DeferredItem<RingItem> GOLDEN_RING_UNCOMMON = reg("golden_ring_uncommon", Attributes.ATTACK_SPEED, 0.40, Rarity.UNCOMMON);
    public static final DeferredItem<RingItem> GOLDEN_RING_RARE     = reg("golden_ring_rare",     Attributes.ATTACK_SPEED, 0.50, Rarity.RARE);

    // ── Creative Tab ──────────────────────────────────────────────────────────
    @SuppressWarnings("unused")
    private static final DeferredHolder<CreativeModeTab, CreativeModeTab> ACCESSORIES_TAB =
            TABS.register("rings", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.harmonistitems.rings"))
                    .icon(() -> GOLDEN_RING_RARE.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(COPPER_RING_COMMON.get());
                        output.accept(COPPER_RING_UNCOMMON.get());
                        output.accept(COPPER_RING_RARE.get());
                        output.accept(IRON_RING_COMMON.get());
                        output.accept(IRON_RING_UNCOMMON.get());
                        output.accept(IRON_RING_RARE.get());
                        output.accept(GOLDEN_RING_COMMON.get());
                        output.accept(GOLDEN_RING_UNCOMMON.get());
                        output.accept(GOLDEN_RING_RARE.get());
                        output.accept(Necklaces.COPPER_NECKLACE_COMMON.get());
                        output.accept(Necklaces.COPPER_NECKLACE_UNCOMMON.get());
                        output.accept(Necklaces.COPPER_NECKLACE_RARE.get());
                        output.accept(Necklaces.IRON_NECKLACE_COMMON.get());
                        output.accept(Necklaces.IRON_NECKLACE_UNCOMMON.get());
                        output.accept(Necklaces.IRON_NECKLACE_RARE.get());
                        output.accept(Necklaces.GOLDEN_NECKLACE_COMMON.get());
                        output.accept(Necklaces.GOLDEN_NECKLACE_UNCOMMON.get());
                        output.accept(Necklaces.GOLDEN_NECKLACE_RARE.get());
                        output.accept(Featherfall.RING.get());
                        output.accept(Featherfall.NECKLACE.get());
                        output.accept(Hellfire.RING.get());
                        output.accept(Hellfire.NECKLACE.get());
                    })
                    .build());

    // ── Bootstrap ─────────────────────────────────────────────────────────────
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        TABS.register(modEventBus);
    }

    // ── Registration helper ────────────────────────────────────────────────────
    private static DeferredItem<RingItem> reg(String id, Holder<Attribute> attr, double val, Rarity rarity) {
        return ITEMS.registerItem(id, props -> {
            TrinketsAttributeModifiersComponent mods = TrinketsAttributeModifiersComponent.builder()
                    .add(attr,
                            new AttributeModifier(
                                    Identifier.fromNamespaceAndPath(HarmonistItems.MODID, id),
                                    val, AttributeModifier.Operation.ADD_VALUE))
                    .build();
            TrinketEquippable equippable = TrinketEquippable.DEFAULT
                    .withSlots("trinkets:ring/ring");
            return new RingItem(props.stacksTo(1).rarity(rarity)
                    .component(TrinketDataComponents.ATTRIBUTE_MODIFIERS, mods)
                    .component(TrinketDataComponents.EQUIPMENT, equippable), null);
        });
    }

    private Rings() {}
}
