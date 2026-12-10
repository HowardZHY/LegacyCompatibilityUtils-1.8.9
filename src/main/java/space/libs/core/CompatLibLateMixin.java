package space.libs.core;

import org.spongepowered.asm.mixin.Mixins;
import space.libs.util.ModDetector;
import zone.rong.mixinbooter.ILateMixinLoader;
import zone.rong.mixinbooter.MixinLoader;

import java.util.*;

@MixinLoader
public class CompatLibLateMixin implements ILateMixinLoader, ICoreUtils {

    public CompatLibLateMixin() {
        if (ModDetector.initialized) {
            LOGGER.info("Loading Late Mixins for mods...");
            Mixins.addConfiguration("mixins.compatlib.mods.json");
        }
    }

    @Override
    public List<String> getMixinConfigs() {
        List<String> mixins = new ArrayList<>();
        if (ModDetector.initialized) {
            mixins.add("mixins.compatlib.mods.json");
        }
        return mixins;
    }
}
