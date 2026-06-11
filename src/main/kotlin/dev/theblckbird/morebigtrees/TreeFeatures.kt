package dev.theblckbird.morebigtrees

import com.google.common.collect.ImmutableList
import dev.theblckbird.morebigtrees.MoreBigTrees.Companion.MODID
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.util.valueproviders.ConstantInt
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration.TreeConfigurationBuilder
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaPineFoliagePlacer
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider
import net.minecraft.world.level.levelgen.feature.treedecorators.AlterGroundDecorator
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer

object TreeFeatures {
    val MEGA_BIRCH_TREE = registerKey("mega_birch_tree")

    fun registerKey(name: String): ResourceKey<ConfiguredFeature<*, *>> {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(MODID, name))
    }

    fun bootstrap(bootstrapContext: BootstrapContext<ConfiguredFeature<*, *>>) {
        context(bootstrapContext) {
            register(
                MEGA_BIRCH_TREE,
                Feature.TREE,
                (TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.BIRCH_LOG),
                    GiantTrunkPlacer(13, 2, 14),
                    BlockStateProvider.simple(Blocks.BIRCH_LEAVES),
                    MegaPineFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), UniformInt.of(13, 17)),
                    TwoLayersFeatureSize(1, 1, 2)
                )).decorators(ImmutableList.of<TreeDecorator?>(AlterGroundDecorator(BlockStateProvider.simple(Blocks.PODZOL))))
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