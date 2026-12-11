package net.morthen.resource_zoom.mixins;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.morthen.resource_zoom.ZoomConstants;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @Shadow @Final
    private Minecraft minecraft;

    @Inject(at = @At("RETURN"), method = "getFov(Lnet/minecraft/client/Camera;FZ)F", cancellable = true)
    private void zoom$getFov(Camera camera, float original, boolean bool, CallbackInfoReturnable<Float> cir) {
        float fov = this.minecraft.options.fov().get();
        float newFov = ZoomConstants.changeFov(fov);
        cir.setReturnValue(newFov);
    }
}
