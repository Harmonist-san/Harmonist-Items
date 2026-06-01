package com.harmonist.items.modifiers;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;

/**
 * One attribute bonus entry inside a set definition.
 * Becomes active when {@code threshold} or more set pieces are equipped.
 * e.g. (2, +10% Attack Damage, ADD_MULTIPLIED_BASE)
 */
public record SetBonusEntry(int threshold, Holder<Attribute> attribute, double value, Operation operation) {}
