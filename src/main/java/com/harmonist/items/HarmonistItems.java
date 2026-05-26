package com.harmonist.items;

import com.harmonist.items.modifiers.Necklaces;
import com.harmonist.items.modifiers.Rings;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(HarmonistItems.MODID)
public class HarmonistItems {

    public static final String MODID = "harmonistitems";
    public static final Logger LOGGER = LogUtils.getLogger();

    public HarmonistItems(IEventBus modEventBus, ModContainer modContainer) {
        Rings.register(modEventBus);
        Necklaces.register(modEventBus);
    }
}