package archives.tater.kitchenprojectiles.mixin;

import archives.tater.kitchenprojectiles.KitchenProjectiles;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.advancements.critereon.EntityEquipmentPredicate;
import net.minecraft.world.item.ItemStack;

import static java.util.Objects.requireNonNullElse;

@Mixin(EntityEquipmentPredicate.class)
public class EntityEquipmentPredicateMixin {
    @Definition(id = "getItemBySlot", method = "Lnet/minecraft/world/entity/LivingEntity;getItemBySlot(Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;")
    @Definition(id = "MAINHAND", field = "Lnet/minecraft/world/entity/EquipmentSlot;MAINHAND:Lnet/minecraft/world/entity/EquipmentSlot;")
    @Expression("?.getItemBySlot(MAINHAND)")
    @ModifyExpressionValue(
            method = "matches",
            at = @At("MIXINEXTRAS:EXPRESSION")
    )
    private ItemStack replaceWeapon(ItemStack original) {
        return requireNonNullElse(KitchenProjectiles.CONTEXT_THROWN_KNIFE_WEAPON.get(), original);
    }
}
