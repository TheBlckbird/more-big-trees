package dev.theblckbird.morebigtrees

import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.data.event.GatherDataEvent

@Mod(MoreBigTrees.MODID)
class MoreBigTrees(modEventBus: IEventBus) {
    companion object {
        const val MODID = "morebigtrees"

        fun gatherData(event: GatherDataEvent) {
            val generator = event.generator
            val packOutput = generator.packOutput
            val lookupProvider = event.lookupProvider

            generator.addProvider(event.includeServer(), ModWorldGenProvider(packOutput, lookupProvider))
        }
    }

    init {
        modEventBus.addListener(MoreBigTrees::gatherData)
    }
}