package archives.tater.kitchenprojectiles.mixin;

import archives.tater.kitchenprojectiles.KitchenProjectiles;
import archives.tater.kitchenprojectiles.KnifeEntity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.function.Consumer;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @WrapOperation(
            method = "dropFromLootTable",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/loot/LootTable;getRandomItems(Lnet/minecraft/world/level/storage/loot/LootParams;JLjava/util/function/Consumer;)V")
    )
    private void setContextStack(LootTable instance, LootParams params, long seed, Consumer<ItemStack> output, Operation<Void> original, DamageSource damageSource) {
        if (!(damageSource.getDirectEntity() instanceof KnifeEntity knifeEntity)) {
            original.call(instance, params, seed, output);
            return;
        }
        KitchenProjectiles.CONTEXT_THROWN_KNIFE_WEAPON.set(knifeEntity.getPickupItemStackOrigin());
        original.call(instance, params, seed, output);
        KitchenProjectiles.CONTEXT_THROWN_KNIFE_WEAPON.remove();
    }
}
