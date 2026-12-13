package space.libs.clean.core;

import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;
import org.spongepowered.asm.mixin.Mixins;
import space.libs.core.ICoreUtils;

import java.util.Map;

@IFMLLoadingPlugin.TransformerExclusions({"space.libs.asm", "space.libs.core", "space.libs.util.cursedmixinextensions"})
@IFMLLoadingPlugin.SortingIndex(Integer.MIN_VALUE + 2)
public class CompatLibCoreClean implements IFMLLoadingPlugin, ICoreUtils {

    public CompatLibCoreClean() {
        classLoader.registerTransformer("space.libs.asm.ClassTransformersClean");
    }

    static {
        LOGGER.info("Initializing CompatLib Core Class...");
    }

    @Override
    public String[] getASMTransformerClass() {
        ModDetectorClean.init();
        Mixins.addConfiguration("mixins.compatlib.clean.json");
        return new String[0];
    }

    @Override
    public String getModContainerClass() {
        return "space.libs.core.CompatLibCoreContainer";
    }

    @Override
    public String getSetupClass() {
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {

    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }
}
