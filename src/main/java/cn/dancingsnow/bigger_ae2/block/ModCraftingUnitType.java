package cn.dancingsnow.bigger_ae2.block;

import appeng.block.crafting.CraftingUnitBlock;
import appeng.block.crafting.ICraftingUnitType;
import cn.dancingsnow.bigger_ae2.init.ModBlocks;
import com.mojang.serialization.Codec;
import dev.anvilcraft.lib.v2.registrum.util.entry.BlockEntry;
import lombok.Getter;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

public enum ModCraftingUnitType implements ICraftingUnitType, StringRepresentable {
    ACCELERATOR_4(4, "4_core_crafting_accelerator"),
    ACCELERATOR_16(16, "16_core_crafting_accelerator"),
    ACCELERATOR_64(64, "64_core_crafting_accelerator"),
    ACCELERATOR_256(256, "256_core_crafting_accelerator"),
    ACCELERATOR_1024(1024, "1024_core_crafting_accelerator");

    public static final Codec<ModCraftingUnitType> CODEC =
        StringRepresentable.fromValues(ModCraftingUnitType::values);

    private final int accelerator;

    @Getter
    private final String affix;

    ModCraftingUnitType(int accelerator, String affix) {
        this.accelerator = accelerator;
        this.affix = affix;
    }

    @Override
    public long getStorageBytes() {
        return 0;
    }

    @Override
    public int getAcceleratorThreads() {
        return accelerator;
    }

    @Override
    public Item getItemFromType() {
        return switch (this) {
            case ACCELERATOR_4 -> ModBlocks.ACCELERATOR_4.asItem();
            case ACCELERATOR_16 -> ModBlocks.ACCELERATOR_16.asItem();
            case ACCELERATOR_64 -> ModBlocks.ACCELERATOR_64.asItem();
            case ACCELERATOR_256 -> ModBlocks.ACCELERATOR_256.asItem();
            case ACCELERATOR_1024 -> ModBlocks.ACCELERATOR_1024.asItem();
        };
    }

    public BlockEntry<CraftingUnitBlock> getBlockFromType() {
        return switch (this) {
            case ACCELERATOR_4 -> ModBlocks.ACCELERATOR_4;
            case ACCELERATOR_16 -> ModBlocks.ACCELERATOR_16;
            case ACCELERATOR_64 -> ModBlocks.ACCELERATOR_64;
            case ACCELERATOR_256 -> ModBlocks.ACCELERATOR_256;
            case ACCELERATOR_1024 -> ModBlocks.ACCELERATOR_1024;
        };
    }

    @Override
    public @NonNull String getSerializedName() {
        return affix;
    }
}
