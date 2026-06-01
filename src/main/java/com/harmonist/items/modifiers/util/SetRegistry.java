package com.harmonist.items.modifiers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Nullable;

/**
 * Static registry for all {@link SetDefinition}s.
 * Populated at mod load time via each set class's {@code register(IEventBus)} method.
 */
public final class SetRegistry {

    private static final Map<String, SetDefinition> BY_ID = new HashMap<>();
    private static final List<SetDefinition> ALL = new ArrayList<>();

    public static void register(SetDefinition def) {
        BY_ID.put(def.id(), def);
        ALL.add(def);
    }

    @Nullable
    public static SetDefinition get(String id) {
        return BY_ID.get(id);
    }

    public static List<SetDefinition> allSets() {
        return Collections.unmodifiableList(ALL);
    }

    private SetRegistry() {}
}
