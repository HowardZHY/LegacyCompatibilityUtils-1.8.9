package space.libs.asm.visitors;

import org.objectweb.asm.*;

public class SRPCalamityMixinPluginVisitor extends ClassVisitor implements Opcodes {

    public SRPCalamityMixinPluginVisitor(ClassVisitor cv) {
        super(ASM5, cv);
    }

    @Override
    public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions) {
        MethodVisitor mv = super.visitMethod(access, name, desc, signature, exceptions);
        if ("shouldApplyMixin".equals(name) && "(Ljava/lang/String;Ljava/lang/String;)Z".equals(desc)) {
            mv.visitCode();
            mv.visitVarInsn(ALOAD, 2);
            mv.visitMethodInsn(INVOKESTATIC, "space/libs/clean/core/ModDetectorClean", "shouldApplyMixin", "(Ljava/lang/String;)Z", false);
            mv.visitInsn(IRETURN);
            mv.visitMaxs(1, 3);
            mv.visitEnd();
            return null;
        }
        return mv;
    }
}
