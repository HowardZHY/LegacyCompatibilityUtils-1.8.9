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

import meldexun.nothirium.util.SectionPos;
import meldexun.renderlib.util.Frustum;
import meldexun.renderlib.util.RenderUtil;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import space.libs.clean.core.ModDetectorClean;
import space.libs.util.client.IClientUtils;

@Pseudo @SuppressWarnings("all")
@Mixin(targets = "meldexun.nothirium.renderer.chunk.AbstractRenderChunk", remap = false, priority = 2000)
public abstract class MixinAbstractRenderChunk implements IClientUtils {

    @Shadow(remap = false)
    public abstract SectionPos getPos();

    @Unique
    private static Frustum lastFrustum;

    @Unique
    private static double limit = -1.0D;

    @Unique
    private static double camX, camY, camZ, scale;

    private static void Refresh(Frustum frustum) {
        lastFrustum = frustum;
        limit = -1.0D;
        if (!ModDetectorClean.enableCull() || frustum != RenderUtil.getFrustum() || MC.theWorld == null) {
            return;
        }
        double d = ModDetectorClean.getScale();
        if (!Double.isFinite(d) || d <= 0.0D) {
            return;
        }
        camX = RenderUtil.getCameraX();
        camY = RenderUtil.getCameraY();
        camZ = RenderUtil.getCameraZ();
        scale = d;
        double r = 16.0D * Math.max(1, MC.gameSettings.renderDistanceChunks);
        limit = r * r + 1.0D;
    }

    @Inject(
        method = "isFrustumCulled(Lmeldexun/renderlib/util/Frustum;)Z",
        at = @At("HEAD"),
        cancellable = true,
        require = 1
    )
    private void cull(Frustum frustum, CallbackInfoReturnable<Boolean> cir) {
        if (frustum != lastFrustum) {
            Refresh(frustum);
        }
        if (limit < 0.0D) {
            cir.setReturnValue(false);
        }
        SectionPos pos = getPos();
        double dx = pos.getBlockX() + 8.0D - camX;
        double dy = (pos.getBlockY() + 8.0D - camY) * scale;
        double dz = pos.getBlockZ() + 8.0D - camZ;
        if (dx * dx + dy * dy + dz * dz > limit) {
            cir.setReturnValue(true);
        }
    }
}
