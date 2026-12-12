package zinc.tdxs.item;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.FoodComponents;

public class ModFoodComponents {
    public static final FoodComponent SHAOZI = new FoodComponent.Builder().hunger(14).saturationModifier(0.7F)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION,200),1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,200),1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST,4000,3),1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED,200),1f)
            .build();
}
