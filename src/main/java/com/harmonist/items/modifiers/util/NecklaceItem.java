package com.harmonist.items.modifiers;

import javax.annotation.Nullable;

/**
 * Necklace accessory — attributes apply when equipped in the CHEST armor slot.
 * The item is made equippable in the chest slot via {@code DataComponents.EQUIPPABLE}
 * set in the registration helpers in {@link Necklaces}.
 */
public final class NecklaceItem extends AccessoryItem {

    public NecklaceItem(Properties props, @Nullable String setId) {
        super(props, setId);
    }
}
