package archives.tater.kitchenprojectiles.mixin;

import archives.tater.kitchenprojectiles.KitchenProjectiles;

import net.fabricmc.fabric.api.loot.v3.LootTableSource;
import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.advancements.predicates.entity.EntityTypePredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import vectorwing.farmersdelight.refabricated.LootModificationEvents;

import static net.minecraft.advancements.predicates.entity.EntityPredicate.Builder.entity;
import static net.minecraft.world.level.storage.loot.predicates.AnyOfCondition.anyOf;
import static net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition.hasProperties;

@Mixin(LootModificationEvents.class)
public class LootModificationEventsMixin {
    @SuppressWarnings("NullableProblems")
    @Definition(id = "hasProperties", method = "Lnet/minecraft/world/level/storage/loot/predicates/LootItemEntityPropertyCondition;hasProperties(Lnet/minecraft/world/level/storage/loot/LootContext$EntityTarget;Lnet/minecraft/advancements/predicates/entity/EntityPredicate$Builder;)Lnet/minecraft/world/level/storage/loot/predicates/LootItemCondition$Builder;")
    @Definition(id = "ATTACKER", field = "Lnet/minecraft/world/level/storage/loot/LootContext$EntityTarget;ATTACKER:Lnet/minecraft/world/level/storage/loot/LootContext$EntityTarget;")
    @Expression("hasProperties(ATTACKER, ?)")
    @ModifyExpressionValue(
            method = "scavengingLoot",
            at = @At("MIXINEXTRAS:EXPRESSION")
    )
    private static LootItemCondition.Builder addThrownKnifeCondition(LootItemCondition.Builder original, ResourceKey<LootTable> key, LootTable.Builder tableBuilder, LootTableSource source, HolderLookup.Provider registries) {
        return anyOf(
                original,
                hasProperties(LootContext.EntityTarget.DIRECT_ATTACKER, entity()
                        .entityType(EntityTypePredicate.of(registries.lookupOrThrow(Registries.ENTITY_TYPE), KitchenProjectiles.KNIFE_ENTITY)))
        );
    }
}
