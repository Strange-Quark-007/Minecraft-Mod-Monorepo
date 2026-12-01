package com.example.moda;

import net.fabricmc.api.ModInitializer;

public class ModA implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
    }
}
