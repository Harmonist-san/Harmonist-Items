package com.harmonist.items;

import org.slf4j.Logger;

import com.harmonist.items.modifiers.equipment.Armors;
import com.harmonist.items.modifiers.equipment.Featherfall;
import com.harmonist.items.modifiers.equipment.Hellfire;
import com.harmonist.items.modifiers.equipment.Necklaces;
import com.harmonist.items.modifiers.equipment.Rings;
import com.harmonist.items.modifiers.SetBonusHandler;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(HarmonistItems.MODID)
public class HarmonistItems {

    public static final String MODID = "harmonistitems";
    public static final Logger LOGGER = LogUtils.getLogger();

    public HarmonistItems(IEventBus modEventBus, ModContainer modContainer) {
        Rings.register(modEventBus);
        Necklaces.register(modEventBus);
        Armors.register(modEventBus);
        Featherfall.register(modEventBus);
        Hellfire.register(modEventBus);
        NeoForge.EVENT_BUS.addListener(SetBonusHandler::onEquipmentChange);
        NeoForge.EVENT_BUS.addListener(SetBonusHandler::onPlayerLogin);
    }
}