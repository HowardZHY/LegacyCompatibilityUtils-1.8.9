package space.libs.clean.core;

import space.libs.core.ICoreUtils;
import zone.rong.mixinbooter.ILateMixinLoader;

import java.util.Collections;
import java.util.List;

@SuppressWarnings("unused")
public class CompatLibLateMixinClean implements ILateMixinLoader, ICoreUtils {

    public CompatLibLateMixinClean() {
        LOGGER.info("Loading Late Mixins for 1.12.2 mods...");
    }

    @Override
    public List<String> getMixinConfigs() {
        return Collections.singletonList("mixins.compatlib.clean.mods.json");
    }
}
