package cn.dancingsnow.bigger_ae2.util;

import appeng.block.crafting.AbstractCraftingUnitBlock;
import appeng.client.item.StorageCellStateTintSource;
import appeng.core.AppEng;
import cn.dancingsnow.bigger_ae2.BiggerAE2Mod;
import cn.dancingsnow.bigger_ae2.block.ModCraftingUnitType;
import cn.dancingsnow.bigger_ae2.client.model.UnbakedCraftingUnitModel;
import dev.anvilcraft.lib.v2.registrum.providers.DataGenContext;
import dev.anvilcraft.lib.v2.registrum.providers.generators.RegistrumBlockModelGenerator;
import dev.anvilcraft.lib.v2.registrum.providers.generators.RegistrumItemModelGenerator;
import dev.anvilcraft.lib.v2.util.nullness.NonNullBiConsumer;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.block.CustomUnbakedBlockStateModel;
import net.neoforged.neoforge.client.model.generators.blockstate.CustomBlockStateModelBuilder;

import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ModelUtil {
    private static final Identifier QUANTUM_STORAGE_CELL_LIGHT =
        BiggerAE2Mod.of("item/quantum_storage_cell_light");
    private static final Identifier DIGITAL_SINGULARITY_STORAGE_CELL_LIGHT =
        BiggerAE2Mod.of("item/digital_singularity_storage_cell_light");
    private static final Identifier DIGITAL_SINGULARITY_STORAGE_CELL_LAYER =
        BiggerAE2Mod.of("item/digital_singularity_storage_cell_layer");
    private static final Identifier STORAGE_CELL_LED =
        AppEng.makeId("item/storage_cell_led");

    private static final TextureSlot LAYER3 = TextureSlot.create("layer3");
    private static final ModelTemplate FOUR_LAYERED_ITEM = new ModelTemplate(
        Optional.of(Identifier.withDefaultNamespace("item/generated")),
        Optional.empty(),
        TextureSlot.LAYER0,
        TextureSlot.LAYER1,
        TextureSlot.LAYER2,
        LAYER3
    );

    public static <B extends Block> NonNullBiConsumer<DataGenContext<Block, B>, RegistrumBlockModelGenerator> craftingUnitModel(
        ModCraftingUnitType type
    ) {
        return (ctx, prov) -> {
            Identifier unformedModel = ModelTemplates.CUBE_ALL.create(
                prov.modLoc("block/crafting/" + ctx.getName()),
                TextureMapping.cube(new Material(BiggerAE2Mod.of("block/crafting/" + ctx.getName()))),
                prov.modelOutput
            );
            MultiVariant formedModel = customBlockStateModel(new UnbakedCraftingUnitModel(type));

            prov.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ctx.get())
                    .with(PropertyDispatch.initial(AbstractCraftingUnitBlock.FORMED)
                        .select(false, BlockModelGenerators.plainVariant(unformedModel))
                        .select(true, formedModel))
            );

            prov.registerSimpleItemModel(ctx.get(), unformedModel);
        };
    }

    public static <T extends Item> NonNullBiConsumer<DataGenContext<Item, T>, RegistrumItemModelGenerator> quantumItemModel(
        Identifier housing
    ) {
        return (ctx, prov) -> prov.itemModelOutput.accept(
            ctx.get(),
            ItemModelUtils.tintedModel(
                ModelTemplates.THREE_LAYERED_ITEM.create(
                    ctx.get(),
                    TextureMapping.layered(
                        new Material(housing),
                        new Material(QUANTUM_STORAGE_CELL_LIGHT),
                        new Material(STORAGE_CELL_LED)
                    ),
                    prov.modelOutput
                ),
                ItemModelUtils.constantTint(0xFFFFFFFF),
                ItemModelUtils.constantTint(0xFFFFFFFF),
                new StorageCellStateTintSource()
            )
        );
    }

    public static <T extends Item> NonNullBiConsumer<DataGenContext<Item, T>, RegistrumItemModelGenerator> digitalSingularityItemModel(
        Identifier housing
    ) {
        return (ctx, prov) -> prov.itemModelOutput.accept(
            ctx.get(),
            ItemModelUtils.tintedModel(
                FOUR_LAYERED_ITEM.create(
                    ctx.get(),
                    new TextureMapping()
                        .put(TextureSlot.LAYER0, new Material(housing))
                        .put(TextureSlot.LAYER1, new Material(DIGITAL_SINGULARITY_STORAGE_CELL_LIGHT))
                        .put(TextureSlot.LAYER2, new Material(STORAGE_CELL_LED))
                        .put(LAYER3, new Material(DIGITAL_SINGULARITY_STORAGE_CELL_LAYER)),
                    prov.modelOutput
                ),
                ItemModelUtils.constantTint(0xFFFFFFFF),
                ItemModelUtils.constantTint(0xFFFFFFFF),
                new StorageCellStateTintSource(),
                ItemModelUtils.constantTint(0xFFFFFFFF)
            )
        );
    }

    private static MultiVariant customBlockStateModel(CustomUnbakedBlockStateModel model) {
        return MultiVariant.of(new CustomBlockStateModelBuilder.Simple(model));
    }
}
