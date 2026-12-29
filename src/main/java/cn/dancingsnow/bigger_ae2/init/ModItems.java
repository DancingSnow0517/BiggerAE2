package cn.dancingsnow.bigger_ae2.init;

import appeng.api.stacks.AEKeyType;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.items.materials.MaterialItem;
import appeng.items.materials.StorageComponentItem;
import appeng.items.storage.BasicStorageCell;
import appeng.recipes.game.StorageCellDisassemblyRecipe;
import cn.dancingsnow.bigger_ae2.BiggerAE2Mod;
import cn.dancingsnow.bigger_ae2.item.cell.DigitalSingularityCellItem;
import cn.dancingsnow.bigger_ae2.util.ModelUtil;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;

import java.util.List;

import static cn.dancingsnow.bigger_ae2.BiggerAE2Mod.REGISTRUM;

public class ModItems {

    public static final ItemEntry<MaterialItem> ADVANCED_ITEM_CELL_HOUSING = REGISTRUM
        .item("advanced_item_cell_housing", MaterialItem::new)
        .recipe((ctx, provider) -> provider.shaped(RecipeCategory.MISC, ctx.get())
            .pattern("ABA")
            .pattern("B B")
            .pattern("CCC")
            .define('A', AEBlocks.QUARTZ_BLOCK)
            .define('B', Items.REDSTONE)
            .define('C', Items.GOLD_INGOT)
            .unlockedBy("has_item", provider.has(AEBlocks.QUARTZ_BLOCK))
            .save(provider))
        .register();

    public static final ItemEntry<MaterialItem> ADVANCED_FLUID_CELL_HOUSING = REGISTRUM
        .item("advanced_fluid_cell_housing", MaterialItem::new)
        .recipe((ctx, provider) -> provider.shaped(RecipeCategory.MISC, ctx.get())
            .pattern("ABA")
            .pattern("B B")
            .pattern("CCC")
            .define('A', AEBlocks.QUARTZ_BLOCK)
            .define('B', Items.REDSTONE)
            .define('C', Items.DIAMOND)
            .unlockedBy("has_item", provider.has(AEBlocks.QUARTZ_BLOCK))
            .save(provider))
        .register();

    public static final ItemEntry<StorageComponentItem> QUANTUM_CELL_COMPONENT = REGISTRUM
        .item("quantum_cell_component", p -> new StorageComponentItem(p, 1 << 28 - 1))
        .recipe((ctx, provider) -> provider.shaped(RecipeCategory.MISC, ctx.get())
            .pattern("ABA")
            .pattern("CDC")
            .pattern("ACA")
            .define('A', AEItems.SKY_DUST)
            .define('B', AEItems.ENGINEERING_PROCESSOR)
            .define('C', AEItems.CELL_COMPONENT_256K)
            .define('D', AEBlocks.QUARTZ_BLOCK)
            .unlockedBy("has_item", provider.has(AEItems.CELL_COMPONENT_256K))
            .save(provider))
        .register();

    public static final ItemEntry<BasicStorageCell> QUANTUM_ITEM_CELL = REGISTRUM
        .item(
            "quantum_item_storage_cell",
            p -> new BasicStorageCell(
                p.stacksTo(1),
                20,
                (1 << 28 - 1) / 1024,
                65536,
                1,
                AEKeyType.items()
            )
        )
        .model(() -> ModelUtil.quantumItemModel(BiggerAE2Mod.of("item/advanced_item_cell_housing")))
        .recipe((ctx, provider) -> {
            provider.shapeless(RecipeCategory.MISC, ctx.get())
                .requires(QUANTUM_CELL_COMPONENT)
                .requires(ADVANCED_ITEM_CELL_HOUSING)
                .unlockedBy("has_item", provider.has(ADVANCED_ITEM_CELL_HOUSING))
                .save(provider);
            provider.accept(
                ResourceKey.create(Registries.RECIPE, ctx.getId().withPrefix("cell_upgrade/")),
                new StorageCellDisassemblyRecipe(
                    ctx.get(),
                    List.of(
                        new ItemStackTemplate(QUANTUM_CELL_COMPONENT.get(), 1),
                        new ItemStackTemplate(ADVANCED_ITEM_CELL_HOUSING.get(), 1)
                    )
                ),
                null
            );
        })
        .register();

    public static final ItemEntry<BasicStorageCell> QUANTUM_FLUID_CELL = REGISTRUM
        .item(
            "quantum_fluid_storage_cell",
            p -> new BasicStorageCell(
                p.stacksTo(1),
                20,
                (1 << 28 - 1) / 1024,
                65536,
                1,
                AEKeyType.fluids()
            )
        )
        .model(() -> ModelUtil.quantumItemModel(BiggerAE2Mod.of("item/advanced_fluid_cell_housing")))
        .recipe((ctx, provider) -> {
            provider.shapeless(RecipeCategory.MISC, ctx.get())
                .requires(QUANTUM_CELL_COMPONENT)
                .requires(ADVANCED_FLUID_CELL_HOUSING)
                .unlockedBy("has_item", provider.has(ADVANCED_FLUID_CELL_HOUSING))
                .save(provider);
            provider.accept(
                ResourceKey.create(Registries.RECIPE, ctx.getId().withPrefix("cell_upgrade/")),
                new StorageCellDisassemblyRecipe(
                    ctx.get(),
                    List.of(
                        new ItemStackTemplate(QUANTUM_CELL_COMPONENT.get(), 1),
                        new ItemStackTemplate(ADVANCED_FLUID_CELL_HOUSING.get(), 1)
                    )
                ),
                null
            );
        })
        .register();

    public static final ItemEntry<MaterialItem> SINGULARITY_CELL_COMPONENT = REGISTRUM
        .item("digital_singularity_cell_component", MaterialItem::new)
        .recipe((ctx, provider) -> provider.shaped(RecipeCategory.MISC, ctx.get())
            .pattern("ABA")
            .pattern("CDC")
            .pattern("ACA")
            .define('A', AEItems.SKY_DUST)
            .define('B', AEItems.ENGINEERING_PROCESSOR)
            .define('C', QUANTUM_CELL_COMPONENT)
            .define('D', AEBlocks.QUARTZ_BLOCK)
            .unlockedBy("has_item", provider.has(QUANTUM_CELL_COMPONENT))
            .save(provider))
        .register();

    public static final ItemEntry<DigitalSingularityCellItem> SINGULARITY_ITEM_CELL = REGISTRUM
        .item(
            "digital_singularity_item_storage_cell",
            p -> new DigitalSingularityCellItem(
                p,
                AEKeyType.items(),
                SINGULARITY_CELL_COMPONENT,
                ADVANCED_ITEM_CELL_HOUSING
            )
        )
        .model(() -> ModelUtil.digitalSingularityItemModel(BiggerAE2Mod.of("item/advanced_item_cell_housing")))
        .recipe((ctx, provider) -> {
            provider.shapeless(RecipeCategory.MISC, ctx.get())
                .requires(SINGULARITY_CELL_COMPONENT)
                .requires(ADVANCED_ITEM_CELL_HOUSING)
                .unlockedBy("has_item", provider.has(ADVANCED_ITEM_CELL_HOUSING))
                .save(provider);
            provider.accept(
                ResourceKey.create(Registries.RECIPE, ctx.getId().withPrefix("cell_upgrade/")),
                new StorageCellDisassemblyRecipe(
                    ctx.get(),
                    List.of(
                        new ItemStackTemplate(SINGULARITY_CELL_COMPONENT.get(), 1),
                        new ItemStackTemplate(ADVANCED_ITEM_CELL_HOUSING.get(), 1)
                    )
                ),
                null
            );
        })
        .register();

    public static final ItemEntry<DigitalSingularityCellItem> SINGULARITY_FLUID_CELL = REGISTRUM
        .item(
            "digital_singularity_fluid_storage_cell",
            p -> new DigitalSingularityCellItem(
                p,
                AEKeyType.fluids(),
                SINGULARITY_CELL_COMPONENT,
                ADVANCED_FLUID_CELL_HOUSING
            )
        )
        .model(() -> ModelUtil.digitalSingularityItemModel(BiggerAE2Mod.of("item/advanced_fluid_cell_housing")))
        .recipe((ctx, provider) -> {
            provider.shapeless(RecipeCategory.MISC, ctx.get())
                .requires(SINGULARITY_CELL_COMPONENT)
                .requires(ADVANCED_FLUID_CELL_HOUSING)
                .unlockedBy("has_item", provider.has(ADVANCED_FLUID_CELL_HOUSING))
                .save(provider);
            provider.accept(
                ResourceKey.create(Registries.RECIPE, ctx.getId().withPrefix("cell_upgrade/")),
                new StorageCellDisassemblyRecipe(
                    ctx.get(),
                    List.of(
                        new ItemStackTemplate(SINGULARITY_CELL_COMPONENT.get(), 1),
                        new ItemStackTemplate(ADVANCED_FLUID_CELL_HOUSING.get(), 1)
                    )
                ),
                null
            );
        })
        .register();

    public static void register() {
    }
}
