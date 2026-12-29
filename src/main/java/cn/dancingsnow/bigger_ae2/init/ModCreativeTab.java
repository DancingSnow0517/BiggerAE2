package cn.dancingsnow.bigger_ae2.init;

import dev.anvilcraft.lib.v2.registrum.util.entry.RegistryEntry;
import net.minecraft.world.item.CreativeModeTab;

import static cn.dancingsnow.bigger_ae2.BiggerAE2Mod.REGISTRUM;

public class ModCreativeTab {

    public static final RegistryEntry<CreativeModeTab, CreativeModeTab> TAB = REGISTRUM
        .defaultCreativeTab("bigger_ae2", builder -> builder
            .icon(ModItems.SINGULARITY_ITEM_CELL::asStack))
        .register();

    static {
        REGISTRUM.defaultCreativeTab(TAB);
    }

    public static void register() {
    }
}
