package space.libs.clean.mixins.server;

import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.*;

@Pseudo
@Mixin(targets = "net.minecraft.network.INetHandler", priority = 10, remap = false)
public interface MixinINetHandler {

    /**
     * @author HowardZHY
     * @reason Fix AbstractMethodError
     */
    @SuppressWarnings("MixinAnnotationTarget")
    @Overwrite
    default void func_147231_a(ITextComponent reason) {}

}
