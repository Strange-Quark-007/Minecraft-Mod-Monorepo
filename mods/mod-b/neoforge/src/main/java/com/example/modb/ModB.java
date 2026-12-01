package com.example.modb;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class ModB {

    public ModB(IEventBus eventBus) {
        CommonClass.init();
        eventBus.addListener(ModDataGenerator::gatherData);
    }
}
