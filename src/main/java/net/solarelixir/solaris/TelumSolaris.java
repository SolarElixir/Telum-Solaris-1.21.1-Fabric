package net.solarelixir.solaris;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.ActionResult;
import net.solarelixir.solaris.block.SolarisBlocks;
import net.solarelixir.solaris.component.SolarisDataComponentTypes;
import net.solarelixir.solaris.datagen.SolarisEntityLootTableProvider;
import net.solarelixir.solaris.effects.SolarisStatusEffects;
import net.solarelixir.solaris.entity.SolarisEntities;
import net.solarelixir.solaris.entity.custom.MonstrositreeEntity;
import net.solarelixir.solaris.entity.custom.MushlingEntity;
import net.solarelixir.solaris.entity.custom.TreelingEntity;
import net.solarelixir.solaris.item.SolarisItemGroups;
import net.solarelixir.solaris.item.SolarisItems;
import net.solarelixir.solaris.world.gen.SolarisWorldGeneration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TelumSolaris implements ModInitializer {
    public static final String MOD_ID = "solaris";
    public static final Logger LOGGER = LoggerFactory.
            getLogger(MOD_ID.toUpperCase().substring(0, 1).toUpperCase() + MOD_ID.substring(1));

    @Override
    public void onInitialize() {
        SolarisItems.registerModItems();
        SolarisBlocks.registerModBlocks();
        SolarisItemGroups.registerItemGroups();

        SolarisDataComponentTypes.registerDataComponentTypes();

        SolarisStatusEffects.registerEffects();

        SolarisEntities.registerModEntities();
        SolarisEntityLootTableProvider.modifyLootTables();

        SolarisWorldGeneration.generateModWorldGen();

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {

            if (entity instanceof LivingEntity livingEntity && !world.isClient && !(livingEntity.isBlocking()) && !livingEntity.isInCreativeMode() && !player.handSwinging) {
                Item itemHeld = player.getMainHandStack().getItem();

                if (itemHeld == SolarisItems.SCARLETT_HAZE) {
                    stackingEffect(livingEntity, SolarisStatusEffects.SCARLETT_HAZE, 9, 140, 70, false);
                    return ActionResult.PASS;}
            } return ActionResult.PASS;});//<-- To annoy Joe

        FabricDefaultAttributeRegistry.register(SolarisEntities.TREELING, TreelingEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SolarisEntities.MUSHLING, MushlingEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SolarisEntities.MONSTROSITREE, MonstrositreeEntity.createAttributes());
    }

    protected void stackingEffect(LivingEntity livingEntity, RegistryEntry<StatusEffect> statusEffect, int maxStacks, int startDuration, int durationIncrement, boolean printDebug) {
        if (!livingEntity.hasStatusEffect(statusEffect)) {
            livingEntity.addStatusEffect(new StatusEffectInstance(statusEffect, startDuration, 0));
            if (printDebug) {
                LOGGER.info("The hit entity has " + livingEntity.getStatusEffect(statusEffect) + " at amplifier " + livingEntity.getStatusEffect(SolarisStatusEffects.SCARLETT_HAZE).getAmplifier());
            }
            return;
        }

        StatusEffectInstance effectInstance = livingEntity.getStatusEffect(statusEffect);
        int amplifier = effectInstance.getAmplifier();
        int duration = effectInstance.getDuration();


        if (amplifier >= maxStacks) {
            livingEntity.addStatusEffect(new StatusEffectInstance(statusEffect, startDuration, amplifier));
        } else {
            livingEntity.addStatusEffect(new StatusEffectInstance(statusEffect, duration + durationIncrement, amplifier + 1));
        }

        if (printDebug) {
            LOGGER.info("The hit entity has " + livingEntity.getStatusEffect(statusEffect) +
                    " at amplifier " + amplifier);
        }
    }
}
