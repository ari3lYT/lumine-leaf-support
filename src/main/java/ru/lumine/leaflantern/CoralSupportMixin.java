package ru.lumine.leaflantern;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseCoralPlantTypeBlock;
import net.minecraft.world.level.block.BaseCoralWallFanBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({BaseCoralPlantTypeBlock.class, BaseCoralWallFanBlock.class})
abstract class CoralSupportMixin {
    @Redirect(method = "canSurvive", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/level/block/state/BlockState;isFaceSturdy(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"))
    private boolean lumine$allowLeaves(BlockState support, BlockGetter level, BlockPos pos, Direction face) {
        return support.isFaceSturdy(level, pos, face) || support.is(BlockTags.LEAVES);
    }
}
