package cn.dancingsnow.bigger_ae2.client;

import appeng.api.client.StorageCellModels;
import cn.dancingsnow.bigger_ae2.BiggerAE2Mod;
import cn.dancingsnow.bigger_ae2.client.model.UnbakedCraftingUnitModel;
import cn.dancingsnow.bigger_ae2.init.ModItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = BiggerAE2Mod.MOD_ID, dist = Dist.CLIENT)
public class BiggerAE2Client {
    public BiggerAE2Client(IEventBus modEventBus) {
        modEventBus.addListener(BiggerAE2Client::onRegisterClientEntries);
        modEventBus.addListener(BiggerAE2Client::registerCellModel);
    }

    private static void onRegisterClientEntries(RegisterEvent event) {
        event.register(NeoForgeClientRegistries.Keys.BLOCK_STATE_MODEL_TYPE, helper ->
            helper.register(UnbakedCraftingUnitModel.ID, UnbakedCraftingUnitModel.MAP_CODEC)
        );
    }

    private static void registerCellModel(FMLClientSetupEvent event) {
        StorageCellModels.registerModel(
            ModItems.QUANTUM_ITEM_CELL,
            BiggerAE2Mod.of("block/drive/cells/quantum_item_cell")
        );
        StorageCellModels.registerModel(
            ModItems.QUANTUM_FLUID_CELL,
            BiggerAE2Mod.of("block/drive/cells/quantum_fluid_cell")
        );
        StorageCellModels.registerModel(
            ModItems.SINGULARITY_ITEM_CELL,
            BiggerAE2Mod.of("block/drive/cells/digital_singularity_item_cell")
        );
        StorageCellModels.registerModel(
            ModItems.SINGULARITY_FLUID_CELL,
            BiggerAE2Mod.of("block/drive/cells/digital_singularity_fluid_cell")
        );

        // 以下附属集成当前在 build.gradle 的 excludedIntegrations 中被排除；
        // 待附属更新到 26.4 后导入依赖、移除对应排除项并取消下方注释适配即可。
        // if (ModList.get().isLoaded("appflux")) {
        //     AppliedFluxClient.registerCellModel();
        // } else {
        //     BiggerAE2Mod.LOGGER.debug("Applied Flux not installed, passed");
        // }
        //
        // if (ModList.get().isLoaded("appmek")) {
        //     AppliedMekanisticsClient.registerCellModel();
        // } else {
        //     BiggerAE2Mod.LOGGER.debug("Applied Mekanistics not installed, passed");
        // }
        //
        // if (ModList.get().isLoaded("arseng")) {
        //     ArsEnergistiqueClient.registerCellModel();
        // } else {
        //     BiggerAE2Mod.LOGGER.debug("Ars Energistique not installed, passed");
        // }
        //
        // if (ModList.get().isLoaded("appex")) {
        //     AppliedExperiencedClient.registerCellModel();
        // } else {
        //     BiggerAE2Mod.LOGGER.debug("Applied Experienced not installed, passed");
        // }
    }
}
