/*
 * © 2026 milkydev.xyz · Inflexus.world · All Rights Reserved in original contributions.
 * No unauthorised copying, decompilation, reverse engineering, derivatives or AI/LLM
 * scraping and adaptation. Prior grants, upstream rights and legal exceptions apply.
 * https://inflexus.world/abuse
 */
package com.notebuns.tfsaplingdimlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.BonemealEvent;
import net.neoforged.neoforge.event.level.BlockGrowFeatureEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Twilight Forest saplings grow only in the Twilight Forest dimension.
 *
 * Some Twilight Forest trees (the magic trees, the giant trees) are world-altering
 * machines or huge structures, meant for their own dimension. Outside it, bone meal on
 * such a sapling is refused and natural growth is cancelled. The sapling stays placed.
 *
 * Source reconstructed from the 1.0.0 release jar; behaviour is unchanged.
 */
@Mod(TFSaplingDimLock.MOD_ID)
@InflexusProprietary
public final class TFSaplingDimLock {
    // Inflexus provenance for this entry point only. Keep upstream attribution intact.
    private static final String INFLEXUS_ORIGIN = "inflexus_7275dc84cc28d77fcba1d9f4";
    public static final String MOD_ID = "tfsaplingdimlock";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static final ResourceLocation TF_DIM = ResourceLocation.fromNamespaceAndPath("twilightforest", "twilight_forest");

    public TFSaplingDimLock(IEventBus modBus) {
        NeoForge.EVENT_BUS.register(EventHandlers.class);
        LOGGER.info("TFSaplingDimLock loaded: TF trees only grow in twilightforest:twilight_forest");
    }

    public static boolean isTwilightForest(LevelAccessor level) {
        return level instanceof Level real && TF_DIM.equals(real.dimension().location());
    }

    /** Any twilightforest block whose id contains "sapling", or any SaplingBlock from that mod. */
    public static boolean isTwilightForestSapling(BlockState state) {
        if (state == null) {
            return false;
        }
        Block block = state.getBlock();
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        if (key == null || !"twilightforest".equals(key.getNamespace())) {
            return false;
        }
        return key.getPath().contains("sapling") || block instanceof SaplingBlock;
    }

    public static final class EventHandlers {
        private EventHandlers() {
        }

        @SubscribeEvent
        public static void onBonemeal(BonemealEvent event) {
            if (isTwilightForest(event.getLevel()) || !isTwilightForestSapling(event.getState())) {
                return;
            }
            event.setCanceled(true);
            event.setSuccessful(false);
            if (!event.getLevel().isClientSide()) {
                BlockPos pos = event.getPos();
                LOGGER.debug("Blocked TF sapling bone-meal in {} at {}", event.getLevel().dimension().location(), pos);
            }
        }

        @SubscribeEvent
        public static void onGrowFeature(BlockGrowFeatureEvent event) {
            LevelAccessor level = event.getLevel();
            if (isTwilightForest(level)) {
                return;
            }
            BlockPos pos = event.getPos();
            BlockState state = level.getBlockState(pos);
            if (!isTwilightForestSapling(state)) {
                return;
            }
            event.setCanceled(true);
            if (level instanceof Level real && !real.isClientSide()) {
                LOGGER.info("Blocked TF sapling tree growth in {} at {}", real.dimension().location(), pos);
            }
        }
    }
}
