package com.harmonist.items.modifiers;

import java.util.List;
import net.minecraft.network.chat.Component;

/**
 * Immutable definition of an N-piece accessory/armor set.
 * The set becomes active when {@code requiredPieces} items with matching setId
 * are equipped across all equipment slots.
 */
public record SetDefinition(
        String id,
        Component displayName,
        int requiredPieces,
        List<SetBonusEntry> bonuses) {}
