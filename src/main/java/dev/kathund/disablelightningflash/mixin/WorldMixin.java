package dev.kathund.disablelightningflash.mixin;

import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(World.class)
public class WorldMixin {
  @Shadow
  private int lastLightningBolt;

  @Inject(method = "setLastLightningBolt", at = @At("TAIL"))
  private void onSetLastLightningBolt(int lastLightningBoltIn, CallbackInfo ci) {
    this.lastLightningBolt = 0;
  }
}
