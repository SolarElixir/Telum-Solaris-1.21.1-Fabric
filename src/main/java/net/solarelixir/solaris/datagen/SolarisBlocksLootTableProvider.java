package net.solarelixir.solaris.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.solarelixir.solaris.block.SolarisBlocks;
import net.solarelixir.solaris.item.SolarisItems;

import java.util.concurrent.CompletableFuture;

public class SolarisBlocksLootTableProvider extends FabricBlockLootTableProvider {
    public SolarisBlocksLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
        System.out.println("Starting Mod Loot Table Provider");
    }

    @Override
    public void generate() {
        addDrop(SolarisBlocks.JADE_BLOCK);
        addDrop(SolarisBlocks.ONYX_BLOCK);
        addDrop(SolarisBlocks.STEEL_BLOCK);
        addDrop(SolarisBlocks.RUBY_BLOCK);
        addDrop(SolarisBlocks.TOPAZ_BLOCK);
        addDrop(SolarisBlocks.SAPPHIRE_BLOCK);
        addDrop(SolarisBlocks.OPAL_BLOCK);

        addDrop(SolarisBlocks.JADE_ORE, multipleOreDrops(SolarisBlocks.JADE_ORE, SolarisItems.IMPURE_JADE_CHUNK, 1, 2));
        addDrop(SolarisBlocks.DEEPSLATE_JADE_ORE, multipleOreDrops(SolarisBlocks.DEEPSLATE_JADE_ORE, SolarisItems.IMPURE_JADE_CHUNK, 1, 2));

        addDrop(SolarisBlocks.ONYX_ORE, multipleOreDrops(SolarisBlocks.ONYX_ORE, SolarisItems.IMPURE_ONYX_CHUNK, 1, 2));
        addDrop(SolarisBlocks.DEEPSLATE_ONYX_ORE, multipleOreDrops(SolarisBlocks.DEEPSLATE_ONYX_ORE, SolarisItems.IMPURE_ONYX_CHUNK, 1, 2));

        addDrop(SolarisBlocks.TOPAZ_ORE, multipleOreDrops(SolarisBlocks.TOPAZ_ORE, SolarisItems.IMPURE_TOPAZ_CHUNK, 1, 2));
        addDrop(SolarisBlocks.DEEPSLATE_TOPAZ_ORE, multipleOreDrops(SolarisBlocks.DEEPSLATE_TOPAZ_ORE, SolarisItems.IMPURE_TOPAZ_CHUNK, 1, 2));

        addDrop(SolarisBlocks.SAPPHIRE_ORE, multipleOreDrops(SolarisBlocks.SAPPHIRE_ORE, SolarisItems.IMPURE_SAPPHIRE_CHUNK, 1, 2));
        addDrop(SolarisBlocks.DEEPSLATE_SAPPHIRE_ORE, multipleOreDrops(SolarisBlocks.DEEPSLATE_SAPPHIRE_ORE, SolarisItems.IMPURE_SAPPHIRE_CHUNK, 1, 2));

        addDrop(SolarisBlocks.OPAL_ORE, multipleOreDrops(SolarisBlocks.OPAL_ORE, SolarisItems.IMPURE_OPAL_CHUNK, 1, 2));
        addDrop(SolarisBlocks.DEEPSLATE_OPAL_ORE, multipleOreDrops(SolarisBlocks.DEEPSLATE_OPAL_ORE, SolarisItems.IMPURE_OPAL_CHUNK, 1, 2));

        addDrop(SolarisBlocks.NETHER_RUBY_ORE, multipleOreDrops(SolarisBlocks.NETHER_RUBY_ORE, SolarisItems.IMPURE_RUBY_CHUNK, 1, 2));
    }
    public LootTable.Builder multipleOreDrops(Block drop, Item item, float minDrops, float maxDrops) {
        RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        return this.dropsWithSilkTouch(drop, this.applyExplosionDecay(drop, ((LeafEntry.Builder<?>)
                ItemEntry.builder(item).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops, maxDrops))))
                .apply(ApplyBonusLootFunction.oreDrops(impl.getOrThrow(Enchantments.FORTUNE)))));
    }
}
