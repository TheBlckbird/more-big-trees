package dev.theblckbird.morebigtrees.mixin;

import dev.theblckbird.morebigtrees.ModTreeFeatures;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Optional;

@Mixin(TreeGrower.class)
public class TreeGrowerMixin {
    @Shadow
    public static final TreeGrower BIRCH =
            new TreeGrower(
                    "birch",
                    Optional.of(ModTreeFeatures.INSTANCE.getMEGA_BIRCH_TREE()),
                    Optional.of(TreeFeatures.BIRCH),
                    Optional.of(TreeFeatures.BIRCH_BEES_005)
            );
}
