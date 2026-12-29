package cn.dancingsnow.bigger_ae2.data.generator;

import cn.dancingsnow.bigger_ae2.data.generator.lang.LangHandler;
import dev.anvilcraft.lib.v2.registrum.providers.ProviderType;

import static cn.dancingsnow.bigger_ae2.BiggerAE2Mod.REGISTRUM;

public class BiggerAE2Datagen {
    public static void init() {
        REGISTRUM.addDataGenerator(ProviderType.LANG, LangHandler::init);
    }
}
