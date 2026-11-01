package archives.tater.kitchenprojectiles.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.level.block.state.BlockState;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import org.jspecify.annotations.Nullable;

@Mixin(AbstractArrow.class)
public interface AbstractArrowAccessor {
    @Accessor
    @Nullable IntOpenHashSet getPiercingIgnoreEntityIds();

    @Accessor
    void setPiercingIgnoreEntityIds(IntOpenHashSet piercingIgnoreEntityIds);

    @Invoker
    void callSetPierceLevel(final byte pieceLevel);

    @Invoker
    void callResetPiercedEntities();

    @Accessor
    void setLastState(BlockState lastState);
}
