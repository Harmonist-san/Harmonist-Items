package com.harmonist.items.modifiers;

import javax.annotation.Nullable;

/**
 * Armor piece item that can carry an optional set identifier.
 * Equipped in vanilla armor slots (HEAD, CHEST, LEGS, FEET) via
 * {@code DataComponents.EQUIPPABLE} set in the registration helpers.
 */
public final class ArmorPiece extends AccessoryItem {

    public ArmorPiece(Properties props, @Nullable String setId) {
        super(props, setId);
    }
}
