package dev.theblckbird.morebigtrees.mixin;

import dev.theblckbird.morebigtrees.ModTreeFeatures;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Optional;

@Mixin(TreeGrower.class)
public class TreeGrowerMixin {
    @Shadow
    public static final TreeGrower OAK =
            new TreeGrower(
                    "oak",
                    0.1F,
                    Optional.of(ModTreeFeatures.INSTANCE.getMEGA_OAK_TREE()),
                    Optional.empty(),
                    Optional.of(TreeFeatures.OAK),
                    Optional.of(TreeFeatures.FANCY_OAK),
                    Optional.of(TreeFeatures.OAK_BEES_005),
                    Optional.of(TreeFeatures.FANCY_OAK_BEES_005)
            );

    @Shadow
    public static final TreeGrower BIRCH =
            new TreeGrower(
                    "birch",
                    Optional.of(ModTreeFeatures.INSTANCE.getMEGA_BIRCH_TREE()),
                    Optional.of(TreeFeatures.BIRCH),
                    Optional.of(TreeFeatures.BIRCH_BEES_005)
            );

    @Shadow
    public static final TreeGrower ACACIA =
            new TreeGrower(
                    "acacia",
                    Optional.of(ModTreeFeatures.INSTANCE.getMEGA_ACACIA_TREE()),
                    Optional.of(TreeFeatures.ACACIA),
                    Optional.empty()
            );

    @Shadow
    public static final TreeGrower CHERRY =
            new TreeGrower(
                    "cherry",
                    Optional.of(ModTreeFeatures.INSTANCE.getMEGA_CHERRY_TREE()),
                    Optional.of(TreeFeatures.CHERRY),
                    Optional.of(TreeFeatures.CHERRY_BEES_005)
            );

    @Shadow
    public static final TreeGrower MANGROVE = new TreeGrower(
            "mangrove",
            0.85F,
            Optional.of(ModTreeFeatures.INSTANCE.getMEGA_MANGROVE_TREE()),
            Optional.empty(),
            Optional.of(TreeFeatures.MANGROVE),
            Optional.of(TreeFeatures.TALL_MANGROVE),
            Optional.empty(),
            Optional.empty()
    );

    @Shadow
    public static final TreeGrower AZALEA =
            new TreeGrower(
                    "azalea",
                    Optional.of(ModTreeFeatures.INSTANCE.getMEGA_AZALEA_TREE()),
                    Optional.of(TreeFeatures.AZALEA_TREE),
                    Optional.empty()
            );
}
