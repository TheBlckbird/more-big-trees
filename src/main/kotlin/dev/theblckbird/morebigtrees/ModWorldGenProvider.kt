package dev.theblckbird.morebigtrees

import net.minecraft.core.HolderLookup
import net.minecraft.core.RegistrySetBuilder
import net.minecraft.core.registries.Registries
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider
import java.util.concurrent.CompletableFuture

class ModWorldGenProvider(output: PackOutput, registries: CompletableFuture<HolderLookup.Provider>) :
    DatapackBuiltinEntriesProvider(
        output, registries, BUILDER, setOf(MoreBigTrees.MODID)
    ) {
    companion object {
        val BUILDER = RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, ModTreeFeatures::bootstrap)
    }
}