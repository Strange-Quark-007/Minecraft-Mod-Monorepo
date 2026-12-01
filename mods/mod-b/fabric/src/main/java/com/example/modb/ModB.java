package com.example.modb;

import net.fabricmc.api.ModInitializer;

public class ModB implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
    }
}
