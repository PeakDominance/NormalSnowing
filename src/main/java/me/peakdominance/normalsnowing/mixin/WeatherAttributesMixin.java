package me.peakdominance.normalsnowing.mixin;

import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.WeatherAttributes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(WeatherAttributes.class)
public class WeatherAttributesMixin {
    @Shadow @Final public static EnvironmentAttributeMap RAIN;
	static {
        RAIN = EnvironmentAttributeMap.builder().build(); // removes all weird sky effects when it's raining
    }
}