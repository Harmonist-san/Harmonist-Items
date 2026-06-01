package com.harmonist.items.modifiers;

import com.harmonist.items.HarmonistItems;

import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

/**
 * Server-side event handler that applies or removes set-bonus attribute modifiers.
 *
 * Counts {@link AccessoryItem}s across all vanilla equipment slots (except MAINHAND)
 * AND across all Trinkets slots. Each {@link SetBonusEntry} has its own threshold.
 */
public final class SetBonusHandler {

    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            updateSetBonuses(player);
        }
    }

    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            updateSetBonuses(player);
        }
    }

    public static int countSetPieces(ServerPlayer player, String setId) {
        int count = 0;
        // Vanilla equipment slots (armor + offhand)
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot == EquipmentSlot.MAINHAND) continue;
            var item = player.getItemBySlot(slot).getItem();
            if (item instanceof AccessoryItem acc && setId.equals(acc.getSetId())) count++;
        }
        // Trinkets slots (rings, necklaces, etc.)
        TrinketAttachment trinkets = TrinketsApi.getAttachment(player);
        if (trinkets != null) {
            for (var entry : trinkets.getAllEquipped()) {
                var stack = entry.getB();
                if (stack.getItem() instanceof AccessoryItem acc && setId.equals(acc.getSetId())) count++;
            }
        }
        return count;
    }

    private static void updateSetBonuses(ServerPlayer player) {
        for (SetDefinition set : SetRegistry.allSets()) {
            int count = countSetPieces(player, set.id());

            for (int i = 0; i < set.bonuses().size(); i++) {
                SetBonusEntry bonus = set.bonuses().get(i);
                Identifier modId = Identifier.fromNamespaceAndPath(
                        HarmonistItems.MODID, "set_" + set.id() + "_" + i);
                AttributeInstance inst = player.getAttribute(bonus.attribute());
                if (inst == null) continue;

                boolean shouldBeActive = count >= bonus.threshold();
                boolean alreadyApplied = inst.getModifier(modId) != null;
                if (shouldBeActive && !alreadyApplied) {
                    inst.addTransientModifier(
                            new AttributeModifier(modId, bonus.value(), bonus.operation()));
                } else if (!shouldBeActive && alreadyApplied) {
                    inst.removeModifier(modId);
                }
            }
        }
    }

    private SetBonusHandler() {}
}
