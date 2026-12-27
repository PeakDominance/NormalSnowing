package me.peakdominance.normalsnowing.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AtmosphericFogEnvironment.class)
public class AtmosphericFogEnvironmentMixin {
    @Inject(method = "updateRainFogState", at = @At("HEAD"), cancellable = true)
    private void injected(Camera camera, ClientLevel level, DeltaTracker deltaTracker, CallbackInfo ci) {
        ci.cancel(); // removes the annoying blueish screen tint that appears while snowing
    }
}