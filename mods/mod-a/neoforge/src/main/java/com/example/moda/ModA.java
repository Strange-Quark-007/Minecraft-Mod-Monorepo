package com.example.moda;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class ModA {

    public ModA(IEventBus eventBus) {
        CommonClass.init();
        eventBus.addListener(ModDataGenerator::gatherData);
    }
}
