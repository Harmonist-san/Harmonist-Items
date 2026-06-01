package com.harmonist.items;

import com.harmonist.items.modifiers.SetTooltipHandler;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = HarmonistItems.MODID, dist = Dist.CLIENT)
public class HarmonistItemsClient {

    public HarmonistItemsClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        NeoForge.EVENT_BUS.addListener(SetTooltipHandler::onTooltip);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, SetTooltipHandler::removeTrinketSlotTooltip);
    }
}