package space.libs.clean.mixins.mods.ii;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo @SuppressWarnings("all")
@Mixin(targets = "net.minecraft.src.TMIDrawing", remap = false)
public abstract class MixinTMIDrawing {

    private static final String DrawItem = "drawItem(IILnet/minecraft/item/ItemStack;Z)V";

    @Dynamic
    @Redirect(
        method = DrawItem,
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glEnable(I)V"
        ),
        require = 2
    )
    private static void enable(int cap) {
        if (cap == GL11.GL_DEPTH_TEST) {
            GlStateManager.enableDepth();
        } else if (cap == GL11.GL_LIGHTING) {
            GlStateManager.enableLighting();
        } else {
            GL11.glEnable(cap);
        }
    }

    @Dynamic
    @Redirect(
        method = DrawItem,
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glColor4f(FFFF)V"
        ),
        require = 1
    )
    private static void color(float r, float g, float b, float a) {
        GlStateManager.color(r, g, b, a);
    }

    @Dynamic
    @Redirect(
        method = "bindTMITexture()V",
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glBindTexture(II)V"
        ),
        require = 1
    )
    private static void bind(int target, int id) {
        if (target == GL11.GL_TEXTURE_2D) {
            GlStateManager.bindTexture(id);
        } else {
            GL11.glBindTexture(target, id);
        }
    }
}
