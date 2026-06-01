package com.harmonist.items.modifiers;

import javax.annotation.Nullable;
import net.minecraft.world.item.Item;

/**
 * Base class for all accessory items (rings and necklaces).
 * Holds an optional set identifier for set-bonus tracking.
 */
public class AccessoryItem extends Item {

    @Nullable private final String setId;

    public AccessoryItem(Properties props, @Nullable String setId) {
        super(props);
        this.setId = setId;
    }

    /** @return the set ID this item belongs to, or null if not a set item. */
    @Nullable
    public String getSetId() { return setId; }

    public boolean isSetItem() { return setId != null; }
}
