package com.harmonist.items.modifiers;

import java.util.List;

import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

/**
 * Client-side handler that appends the set-bonus section to item tooltips.
 * Each bonus activates at its own piece threshold.
 */
public final class SetTooltipHandler {

    public static void onTooltip(ItemTooltipEvent event) {
        Item item = event.getItemStack().getItem();
        if (!(item instanceof AccessoryItem accessory)) return;
        String setId = accessory.getSetId();
        if (setId == null) return;

        SetDefinition set = SetRegistry.get(setId);
        if (set == null) return;

        // Count equipped pieces: vanilla slots + trinkets
        Player player = event.getEntity();
        int count = 0;
        if (player != null) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (slot == EquipmentSlot.MAINHAND) continue;
                Item slotItem = player.getItemBySlot(slot).getItem();
                if (slotItem instanceof AccessoryItem acc && setId.equals(acc.getSetId())) count++;
            }
            TrinketAttachment trinkets = TrinketsApi.getAttachment(player);
            if (trinkets != null) {
                for (var entry : trinkets.getAllEquipped()) {
                    var stack = entry.getB();
                    if (stack.getItem() instanceof AccessoryItem acc && setId.equals(acc.getSetId())) count++;
                }
            }
        }

        List<Component> tooltip = event.getToolTip();
        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("set_bonus.harmonistitems.header", count, set.requiredPieces())
                .withStyle(s -> s.withColor(ChatFormatting.GRAY).withItalic(false)));

        final int finalCount = count;
        for (SetBonusEntry bonus : set.bonuses()) {
            boolean active = finalCount >= bonus.threshold();
            ChatFormatting bonusColor = active ? ChatFormatting.LIGHT_PURPLE : ChatFormatting.DARK_GRAY;
            int pct = (int) (bonus.value() * 100);
            tooltip.add(
                    Component.literal("+" + pct + "% ")
                            .withStyle(s -> s.withColor(bonusColor).withItalic(false))
                            .append(Component.translatable(bonus.attribute().value().getDescriptionId())
                                    .withStyle(s -> s.withColor(bonusColor).withItalic(false))));
        }
    }

    /**
     * Removes the Trinkets "Equippable in the ... trinket slot" lines and
     * replaces the "When equipped:" header with a slot-specific label.
     * Registered at LOWEST priority so it runs after Trinkets has appended its lines.
     */
    public static void removeTrinketSlotTooltip(ItemTooltipEvent event) {
        Item item = event.getItemStack().getItem();
        if (!(item instanceof AccessoryItem)) return;

        List<Component> tooltip = event.getToolTip();
        tooltip.removeIf(SetTooltipHandler::isTrinketSlotLine);

        // Determine custom slot label key
        String labelKey = null;
        if (item instanceof RingItem)     labelKey = "item.modifiers.ring";
        else if (item instanceof NecklaceItem) labelKey = "item.modifiers.neck";

        if (labelKey != null) {
            final String key = labelKey;
            for (int i = 0; i < tooltip.size(); i++) {
                if (isTrinketAttributesLine(tooltip.get(i))) {
                    // Replace "When equipped:" with an empty line + custom label
                    tooltip.set(i, Component.empty());
                    tooltip.add(i + 1, Component.translatable(key)
                            .withStyle(s -> s.withColor(ChatFormatting.GRAY).withItalic(false)));
                    break;
                }
            }
        }
    }

    private static boolean isTrinketSlotLine(Component component) {
        if (component.getContents() instanceof TranslatableContents tc) {
            return tc.getKey().startsWith("trinkets.tooltip.slots");
        }
        return component.getSiblings().stream().anyMatch(SetTooltipHandler::isTrinketSlotLine);
    }

    private static boolean isTrinketAttributesLine(Component component) {
        if (component.getContents() instanceof TranslatableContents tc) {
            return tc.getKey().startsWith("trinkets.tooltip.attributes");
        }
        return component.getSiblings().stream().anyMatch(SetTooltipHandler::isTrinketAttributesLine);
    }

    private SetTooltipHandler() {}
}
