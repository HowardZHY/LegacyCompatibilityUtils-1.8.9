package space.libs.asm;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassWriter;
import space.libs.asm.visitors.ConfigCoreVisitor;
import space.libs.asm.visitors.SRPCalamityMixinPluginVisitor;
import space.libs.core.ICoreUtils;

@SuppressWarnings("unused")
public class ClassTransformersClean implements IClassTransformer, ICoreUtils {

    @Override
    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (name == null || bytes == null) {
            return bytes;
        }
        if (name.equals("cc.polyfrost.oneconfig.internal.config.core.ConfigCore")) {
            LOGGER.info("Try Optimize OneConfig-v0 Saving...");
            return TransformerUtils.transform(bytes, ClassWriter.COMPUTE_FRAMES, ConfigCoreVisitor.class, 0);
        } else if (name.equals("com.maidnarch.srpcalamity.mixin.SRPCalamityMixinPlugin")) {
            LOGGER.info("Try Redirecting SRP:CCC Mixin Apply...");
            return TransformerUtils.transform(bytes, ClassWriter.COMPUTE_MAXS, SRPCalamityMixinPluginVisitor.class, 0);
        }
        return bytes;
    }
}
