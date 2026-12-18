package space.libs.clean.mixins.mods.ii;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;

@Pseudo @SuppressWarnings("all")
@Mixin(targets = "net.minecraft.src.TMIController", remap = false)
public abstract class MixinTMIController {

    private static final String FrameEnd = "frameEnd(IIIIII)V";

    @Dynamic
    @ModifyArg(
        method = FrameEnd,
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glPushAttrib(I)V"
        ),
        index = 0,
        require = 1
    )
    private int mask(int mask) {
        return GL11.GL_SCISSOR_BIT;
    }

    @Dynamic
    @Redirect(
        method = FrameEnd,
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glDisable(I)V"
        ),
        require = 2
    )
    private void disable(int cap) {
        if (cap == GL11.GL_DEPTH_TEST) {
            GlStateManager.disableDepth();
        } else if (cap == GL11.GL_LIGHTING) {
            GlStateManager.disableLighting();
        } else {
            GL11.glDisable(cap);
        }
    }

    @Dynamic
    @Redirect(
        method = FrameEnd,
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glEnable(I)V"
        ),
        require = 2
    )
    private void enable(int cap) {
        if (cap == GL11.GL_DEPTH_TEST) {
            GlStateManager.enableDepth();
        } else if (cap == GL11.GL_LIGHTING) {
            RenderHelper.enableGUIStandardItemLighting();
        } else {
            GL11.glEnable(cap);
        }
    }

    @Dynamic
    @Redirect(
        method = FrameEnd,
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glColor4f(FFFF)V"
        ),
        require = 2
    )
    private void color(float r, float g, float b, float a) {
        GlStateManager.color(r, g, b, a);
    }
}
