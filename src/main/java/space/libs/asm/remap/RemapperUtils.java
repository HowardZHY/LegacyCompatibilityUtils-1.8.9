package space.libs.asm.remap;

import org.objectweb.asm.*;
import space.libs.asm.*;

public class RemapperUtils extends ClassNameList {

    public static byte[] transform(String name, String transformedName, byte[] bytes) {
        if (IsMinecraftClass(transformedName)) {
            return bytes;
        }
        if (StartsWithBlacklist(name) || ContainsBlacklist(name)) {
            bytes = transformRemap(bytes, true);
        } else if (ShouldNotTransform(name)) {
            return bytes;
        }
        return transformRemap(bytes, false);
    }

    public static byte[] transformRemap(byte[] bytes, boolean legacy) {
        ClassReader reader = new ClassReader(bytes);
        ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS);
        reader.accept(legacy ? CustomRemappingAdapter.Legacy(writer) : CustomRemappingAdapter.Default(writer), ClassReader.EXPAND_FRAMES);
        return writer.toByteArray();
    }
}
