package space.libs.clean.core;

import net.minecraftforge.fml.common.Loader;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import space.libs.core.CompatLibMixinPlugin;
import space.libs.util.cursedmixinextensions.CursedMixinExtensions;

import java.util.*;

public class CompatLibLateMixinPluginClean implements IMixinConfigPlugin {

    @Override
    public void onLoad(String s) {

    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return true;
    }

    @Override
    public void acceptTargets(Set<String> set, Set<String> set1) {

    }

    @Override
    public List<String> getMixins() {
        List<String> mixins = new ArrayList<>();
        if (Loader.isModLoaded("srparasites")) {
            if (ModDetectorClean.CCC) {
                mixins.add("srp.MixinEntityLodo");
            }
        }
        if (CompatLibMixinPlugin.SIDE == MixinEnvironment.Side.CLIENT) {
            if (ModDetectorClean.Nothirium) {
                mixins.add("no.MixinAbstractRenderChunk");
                mixins.add("no.MixinFogUtil");
            }
            ModDetectorClean.BCC = Loader.isModLoaded("betterchunkculling");
            if (Loader.isModLoaded("toomanyitems")) {
                mixins.add("ii.MixinTMIArea");
                mixins.add("ii.MixinTMIController");
                mixins.add("ii.MixinTMIDrawing");
            }
        }
        return mixins;
    }

    @Override
    public void preApply(String s, org.objectweb.asm.tree.ClassNode classNode, String s1, IMixinInfo iMixinInfo) {

    }

    @Override
    public void postApply(String s, org.objectweb.asm.tree.ClassNode classNode, String s1, IMixinInfo iMixinInfo) {
        CursedMixinExtensions.postApply(classNode);
    }
}
