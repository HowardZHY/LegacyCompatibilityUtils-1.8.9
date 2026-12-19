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
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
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

    @Inject(
        method = "isFrustumCulled",
        at = @At("HEAD"),
        cancellable = true
    )
    private void cull(Frustum frustum, CallbackInfoReturnable<Boolean> cir) {
        if (!ModDetectorClean.enableCull()) {
            return;
        }
        if (MC.theWorld == null) {
            return;
        }
        Entity view = MC.getRenderViewEntity();
        if (view == null) {
            view = MC.thePlayer;
        }
        if (view == null) {
            return;
        }
        Vec3d camera = new Vec3d(view.posX, view.posY, view.posZ);
        SectionPos pos = getPos();
        int minX = pos.getBlockX();
        int minY = pos.getBlockY();
        int minZ = pos.getBlockZ();
        boolean inside = shouldRenderCenter(minX, minY, minZ, camera.xCoord, camera.yCoord, camera.zCoord, MC.gameSettings.renderDistanceChunks);
        if (!inside) {
            cir.setReturnValue(true);
        }
    }

    private static boolean shouldRenderCenter(
        int minX, int minY, int minZ, double cameraX, double cameraY, double cameraZ, int renderDistanceChunks
    ) {
        double rh = horizontalRadius(renderDistanceChunks);
        double k = ModDetectorClean.getScale();
        double dx = (minX + 8.0D) - cameraX;
        double dy = (minY + 8.0D) - cameraY;
        double dz = (minZ + 8.0D) - cameraZ;
        double scaledDy = dy * k;
        double distanceSquared = (dx * dx) + (scaledDy * scaledDy) + (dz * dz);
        return distanceSquared <= (rh * rh) + 1.0D;
    }

    private static double horizontalRadius(int renderDistanceChunks) {
        int safeRenderDistance = Math.max(1, renderDistanceChunks);
        return safeRenderDistance * 16.0D;
    }
}
