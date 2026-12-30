/*
 *   Copyright (c) 2026 0xNull
 *
 *   This program is free software: you can redistribute it and/or modify
 *   it under the terms of the GNU General Public License as published by
 *   the Free Software Foundation, either version 3 of the License, or
 *   (at your option) any later version.
 *
 *   This program is distributed in the hope that it will be useful,
 *   but WITHOUT ANY WARRANTY; without even the implied warranty of
 *   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *   GNU General Public License for more details.
 *
 *   You should have received a copy of the GNU General Public License
 *   along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package space.libs.clean.mixins.mods.no;

import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.settings.GameSettings;
import net.minecraftforge.fml.client.FMLClientHandler;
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
        return renderer != null && FMLClientHandler.instance().hasOptifine();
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
