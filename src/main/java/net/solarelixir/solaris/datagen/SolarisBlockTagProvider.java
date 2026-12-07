package net.solarelixir.solaris.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.solarelixir.solaris.block.SolarisBlocks;

import java.util.concurrent.CompletableFuture;

public class SolarisBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public SolarisBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
        System.out.println("Starting Mod Block tag provider");
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        System.out.println("Generating Mod Block Tag Provider");
        getOrCreateTagBuilder(BlockTags.BEACON_BASE_BLOCKS)
                .add(SolarisBlocks.STEEL_BLOCK)
                .add(SolarisBlocks.JADE_BLOCK)
                .add(SolarisBlocks.ONYX_BLOCK)
                .add(SolarisBlocks.TOPAZ_BLOCK)
                .add(SolarisBlocks.SAPPHIRE_BLOCK)
                .add(SolarisBlocks.RUBY_BLOCK)
                .add(SolarisBlocks.OPAL_BLOCK)
        ;

        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)

                //jade blocks
                .add(SolarisBlocks.JADE_BLOCK)
                .add(SolarisBlocks.DEEPSLATE_JADE_ORE)
                .add(SolarisBlocks.JADE_ORE)

                //Ruby blocks
                .add(SolarisBlocks.NETHER_RUBY_ORE)
                .add(SolarisBlocks.RUBY_BLOCK)

                //Sapphire blocks
                .add(SolarisBlocks.SAPPHIRE_ORE)
                .add(SolarisBlocks.DEEPSLATE_SAPPHIRE_ORE)
                .add(SolarisBlocks.SAPPHIRE_BLOCK)

                //Topaz blocks
                .add(SolarisBlocks.TOPAZ_ORE)
                .add(SolarisBlocks.DEEPSLATE_TOPAZ_ORE)
                .add(SolarisBlocks.TOPAZ_BLOCK)

                //Onyx blocks
                .add(SolarisBlocks.ONYX_ORE)
                .add(SolarisBlocks.DEEPSLATE_ONYX_ORE)
                .add(SolarisBlocks.ONYX_BLOCK)

                //Opal blocks
                .add(SolarisBlocks.OPAL_ORE)
                .add(SolarisBlocks.DEEPSLATE_OPAL_ORE)
                .add(SolarisBlocks.OPAL_BLOCK)

                //Steel
                .add(SolarisBlocks.STEEL_BLOCK)

        ;

        getOrCreateTagBuilder(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                //jade blocks
                .add(SolarisBlocks.JADE_ORE)
                .add(SolarisBlocks.DEEPSLATE_JADE_ORE)
                .add(SolarisBlocks.JADE_BLOCK)

                //Ruby blocks
                .add(SolarisBlocks.NETHER_RUBY_ORE)
                .add(SolarisBlocks.RUBY_BLOCK)

                //Sapphire blocks
                .add(SolarisBlocks.SAPPHIRE_ORE)
                .add(SolarisBlocks.DEEPSLATE_SAPPHIRE_ORE)
                .add(SolarisBlocks.SAPPHIRE_BLOCK)

                //Topaz blocks
                .add(SolarisBlocks.TOPAZ_ORE)
                .add(SolarisBlocks.DEEPSLATE_TOPAZ_ORE)
                .add(SolarisBlocks.TOPAZ_BLOCK)
                //Onyx blocks
                .add(SolarisBlocks.ONYX_ORE)
                .add(SolarisBlocks.DEEPSLATE_ONYX_ORE)
                .add(SolarisBlocks.ONYX_BLOCK)

                //Opal Blocks
                .add(SolarisBlocks.OPAL_BLOCK)
                .add(SolarisBlocks.OPAL_ORE)
                .add(SolarisBlocks.DEEPSLATE_OPAL_ORE)
        ;

        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
            .add(SolarisBlocks.STEEL_BLOCK)

        ;
    }
}
