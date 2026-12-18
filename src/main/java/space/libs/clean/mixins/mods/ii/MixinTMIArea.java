package space.libs.clean.mixins.mods.ii;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Pseudo @SuppressWarnings("all")
@Mixin(targets = "net.minecraft.src.TMIArea", remap = false)
public abstract class MixinTMIArea {

    @Dynamic
    @ModifyArg(
        method = "draw(II)V",
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glPushAttrib(I)V"
        ),
        index = 0,
        require = 1
    )
    public int draw(int mask) {
        return GL11.GL_SCISSOR_BIT;
    }
}
