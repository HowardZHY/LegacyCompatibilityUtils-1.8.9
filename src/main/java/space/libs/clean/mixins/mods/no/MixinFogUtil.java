package space.libs.clean.mixins.mods.no;

import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.settings.GameSettings;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import space.libs.util.client.IClientUtils;

@Pseudo @SuppressWarnings("all")
@Mixin(targets = "meldexun.nothirium.mc.util.FogUtil", remap = false)
public abstract class MixinFogUtil implements IClientUtils {

    private static boolean Fog() {
        EntityRenderer renderer = MC.entityRenderer;
        return renderer != null && FMLClientHandler.instance().hasOptifine() && (boolean) ReflectionHelper.getPrivateValue(EntityRenderer.class, renderer, "fogStandard");
    }

    @Dynamic
    @Inject(
        method = "calculateFogEndSqr()D",
        at = @At("RETURN"),
        cancellable = true,
        require = 1
    )
    private static void calculateFogEndSqr(CallbackInfoReturnable<Double> cir) {
        GameSettings settings = MC.gameSettings;
        if (!Fog() || settings == null) {
            return;
        }
        int chunks = settings.renderDistanceChunks;
        if (chunks <= 0) {
            return;
        }
        double radius = chunks * 16.0D;
        double limitSq = radius * radius;
        if (cir.getReturnValueD() > limitSq) {
            cir.setReturnValue(limitSq);
        }
    }

    @Dynamic
    @Redirect(
        method = "setupFogFromGL(Lmeldexun/renderlib/util/GLShader;)V",
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glGetBoolean(I)Z"
        ),
        require = 1
    )
    private static boolean setupFogFromGL(int pname) {
        if (pname == GL11.GL_FOG && Fog()) {
            return false;
        }
        return GL11.glGetBoolean(pname);
    }
}
