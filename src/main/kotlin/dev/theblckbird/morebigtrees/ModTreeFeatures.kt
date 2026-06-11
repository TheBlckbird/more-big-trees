package dev.theblckbird.morebigtrees

import dev.theblckbird.morebigtrees.MoreBigTrees.Companion.MODID
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.util.random.SimpleWeightedRandomList
import net.minecraft.util.valueproviders.ConstantInt
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration.TreeConfigurationBuilder
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaJungleFoliagePlacer
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaPineFoliagePlacer
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer

object ModTreeFeatures {
    val MEGA_OAK_TREE = registerKey("mega_oak_tree")
    val MEGA_BIRCH_TREE = registerKey("mega_birch_tree")
    val MEGA_ACACIA_TREE = registerKey("mega_acacia_tree")
    val MEGA_CHERRY_TREE = registerKey("mega_cherry_key")
    val MEGA_MANGROVE_TREE = registerKey("mega_mangrove_tree")
    val MEGA_AZALEA_TREE = registerKey("mega_azalea_tree")

    fun registerKey(name: String): ResourceKey<ConfiguredFeature<*, *>> {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(MODID, name))
    }

    fun bootstrap(bootstrapContext: BootstrapContext<ConfiguredFeature<*, *>>) {
        context(bootstrapContext) {
            register(
                MEGA_OAK_TREE, Feature.TREE,
                TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.OAK_LOG),
                    GiantTrunkPlacer(13, 2, 14),
                    BlockStateProvider.simple(Blocks.OAK_LEAVES),
                    MegaPineFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), UniformInt.of(13, 17)),
                    TwoLayersFeatureSize(1, 1, 2)
                ).build()
            )

            register(
                MEGA_BIRCH_TREE, Feature.TREE,
                TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.BIRCH_LOG),
                    GiantTrunkPlacer(13, 2, 14),
                    BlockStateProvider.simple(Blocks.BIRCH_LEAVES),
                    MegaPineFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), UniformInt.of(13, 17)),
                    TwoLayersFeatureSize(1, 1, 2)
                ).build()
            )

            register(
                MEGA_ACACIA_TREE, Feature.TREE,
                TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.ACACIA_LOG),
                    GiantTrunkPlacer(13, 2, 14),
                    BlockStateProvider.simple(Blocks.ACACIA_LEAVES),
                    MegaPineFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), UniformInt.of(13, 17)),
                    TwoLayersFeatureSize(1, 1, 2)
                ).build()
            )

            register(
                MEGA_CHERRY_TREE, Feature.TREE,
                TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.CHERRY_LOG),
                    GiantTrunkPlacer(13, 2, 14),
                    BlockStateProvider.simple(Blocks.CHERRY_LEAVES),
                    MegaPineFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), UniformInt.of(13, 17)),
                    TwoLayersFeatureSize(1, 1, 2)
                ).build()
            )

            register(
                MEGA_MANGROVE_TREE, Feature.TREE,
                TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.MANGROVE_LOG),
                    MegaJungleTrunkPlacer(10, 2, 19),
                    BlockStateProvider.simple(Blocks.MANGROVE_LEAVES),
                    MegaJungleFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 2),
                    TwoLayersFeatureSize(1, 1, 2)
                )
                    .decorators(listOf(TrunkVineDecorator.INSTANCE, LeaveVineDecorator(0.25F)))
                    .build()
            )

            register(
                MEGA_AZALEA_TREE, Feature.TREE,
                TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.OAK_LOG),
                    MegaJungleTrunkPlacer(10, 2, 19),
                    WeightedStateProvider(
                        SimpleWeightedRandomList.builder<BlockState>()
                            .add(Blocks.AZALEA_LEAVES.defaultBlockState(), 3)
                            .add(Blocks.FLOWERING_AZALEA_LEAVES.defaultBlockState(), 1)
                    ),
                    MegaJungleFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 2),
                    TwoLayersFeatureSize(1, 1, 2)
                )
                    .dirt(BlockStateProvider.simple(Blocks.ROOTED_DIRT))
                    .forceDirt()
                    .build()
            )
        }
    }

    context(bootstrapContext: BootstrapContext<ConfiguredFeature<*, *>>)
    fun <FC : FeatureConfiguration, F : Feature<FC>> register(
        key: ResourceKey<ConfiguredFeature<*, *>>,
        feature: F,
        configuration: FC,
    ) {
        bootstrapContext.register(key, ConfiguredFeature(feature, configuration))
    }
}