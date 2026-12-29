package cn.dancingsnow.bigger_ae2;

import appeng.api.AECapabilities;
import appeng.api.storage.StorageCells;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import cn.dancingsnow.bigger_ae2.data.generator.BiggerAE2Datagen;
import cn.dancingsnow.bigger_ae2.init.ModBlockEntities;
import cn.dancingsnow.bigger_ae2.init.ModBlocks;
import cn.dancingsnow.bigger_ae2.init.ModComponents;
import cn.dancingsnow.bigger_ae2.init.ModCreativeTab;
import cn.dancingsnow.bigger_ae2.init.ModItems;
import cn.dancingsnow.bigger_ae2.item.cell.DigitalSingularityCellItem;
import com.mojang.logging.LogUtils;
import dev.anvilcraft.lib.v2.registrum.Registrum;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import org.slf4j.Logger;

@Mod(BiggerAE2Mod.MOD_ID)
public class BiggerAE2Mod {

    public static final String MOD_ID = "bigger_ae2";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final Registrum REGISTRUM = Registrum.create(MOD_ID);

    public BiggerAE2Mod(IEventBus modEventBus) {
        ModCreativeTab.register();
        ModItems.register();
        ModBlocks.register();
        ModBlockEntities.register();
        ModComponents.register(modEventBus);

        // 以下附属集成当前在 build.gradle 的 excludedIntegrations 中被排除；
        // 待附属更新到 26.4 后导入依赖、移除对应排除项并取消下方注释适配即可。
        // if (ModList.get().isLoaded("appflux")) {
        //     AppliedFluxItems.register();
        // } else {
        //     BiggerAE2Mod.LOGGER.debug("Applied Flux not installed, passed");
        // }
        //
        // if (ModList.get().isLoaded("appmek")) {
        //     AppliedMekanisticsItems.register();
        // } else {
        //     BiggerAE2Mod.LOGGER.debug("Applied Mekanistics not installed, passed");
        // }
        //
        // if (ModList.get().isLoaded("arseng")) {
        //     ArsEnergistiqueItems.register();
        // } else {
        //     BiggerAE2Mod.LOGGER.debug("Ars Energistique not installed, passed");
        // }
        //
        // if (ModList.get().isLoaded("appex")) {
        //     AppliedExperiencedItems.register();
        // } else {
        //     BiggerAE2Mod.LOGGER.debug("Applied Experienced not installed, passed");
        // }

        modEventBus.addListener(BiggerAE2Mod::initUpgrades);
        modEventBus.addListener(BiggerAE2Mod::initStorageCells);
        modEventBus.addListener(BiggerAE2Mod::packSetup);
        modEventBus.addListener(BiggerAE2Mod::registerCapabilities);

        BiggerAE2Datagen.init();
    }

    public static Identifier of(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    private static void initUpgrades(FMLCommonSetupEvent event) {
        var storageCellGroup = GuiText.StorageCells.getTranslationKey();

        Upgrades.add(AEItems.VOID_CARD, ModItems.QUANTUM_ITEM_CELL, 1, storageCellGroup);
        Upgrades.add(AEItems.VOID_CARD, ModItems.SINGULARITY_ITEM_CELL, 1, storageCellGroup);
        Upgrades.add(AEItems.VOID_CARD, ModItems.QUANTUM_FLUID_CELL, 1, storageCellGroup);
        Upgrades.add(AEItems.VOID_CARD, ModItems.SINGULARITY_FLUID_CELL, 1, storageCellGroup);
    }

    private static void initStorageCells(FMLCommonSetupEvent event) {
        StorageCells.addCellHandler(DigitalSingularityCellItem.HANDLER);
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
            AECapabilities.IN_WORLD_GRID_NODE_HOST,
            ModBlockEntities.CRAFTING_ACCELERATOR.get(),
            (o, unused) -> o
        );
    }

    private static void packSetup(AddPackFindersEvent event) {
        event.addPackFinders(
            BiggerAE2Mod.of("builtin_pack"),
            PackType.CLIENT_RESOURCES,
            Component.translatable("bigger_ae2.old_pack"),
            PackSource.BUILT_IN,
            false,
            Pack.Position.TOP
        );
    }
}
