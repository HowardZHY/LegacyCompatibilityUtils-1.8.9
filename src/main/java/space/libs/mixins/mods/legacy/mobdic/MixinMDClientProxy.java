package space.libs.mixins.mods.legacy.mobdic;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import space.libs.util.client.IClientUtils;

@SuppressWarnings("all")
@Pseudo
@Mixin(targets = "ayamitsu.mobdictionary.client.ClientProxy", remap = false)
public class MixinMDClientProxy implements IClientUtils {

    @Dynamic
    @Redirect(method = "getMouseOver", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/fml/common/ObfuscationReflectionHelper;getPrivateValue(Ljava/lang/Class;Ljava/lang/Object;I)Ljava/lang/Object;"))
    private <T, E> T redirectGetPrivateValue(Class<? super E> classToAccess, E instance, int fieldIndex) {
        return ObfuscationReflectionHelper.getPrivateValue(Minecraft.class, MC, "field_71428_T");
    }
}
