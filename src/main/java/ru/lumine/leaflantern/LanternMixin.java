package ru.lumine.leaflantern;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LanternBlock.class)
public abstract class LanternMixin {
    @Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
    private void lumine$allowLeaves(BlockState state, LevelReader world, BlockPos pos,
                                    CallbackInfoReturnable<Boolean> cir) {
        BlockPos support = state.getValue(LanternBlock.HANGING) ? pos.above() : pos.below();
        if (world.getBlockState(support).is(BlockTags.LEAVES)) cir.setReturnValue(true);
    }
}
