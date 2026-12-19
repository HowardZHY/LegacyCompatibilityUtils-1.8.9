package space.libs.clean.core;

import com.oxnull.betterchunkculling.BCCConfig;
import space.libs.core.ICoreUtils;

public class ModDetectorClean implements ICoreUtils {

    public static boolean initialized = false;

    public static boolean BCC;

    public static boolean CCC = false;

    public static boolean Nothirium = false;

    public static ModDetectorClean INSTANCE;

    public ModDetectorClean() {}

    public static void init() {
        if (initialized) {
            return;
        }
        INSTANCE = new ModDetectorClean();
        CCC = getCoreMod("com.maidnarch.srpcalamity.SRPCalamityFMLPlugin", false);
        Nothirium = getCoreMod("meldexun.nothirium.mc.asm.NothiriumPlugin", false);
        initialized = true;
    }

    @SuppressWarnings("unused")
    public static boolean getCoreMod(String name, boolean init) {
        try {
            Class<?> c = findClass(name, init);
        } catch (Exception ignored) {
            LOGGER.info("Coremod " + name + " Not Found.");
            return false;
        }
        return true;
    }

    public static Class<?> findClass(String name, boolean init) throws ClassNotFoundException {
        return Class.forName(name, init, INSTANCE.getClass().getClassLoader());
    }

    @SuppressWarnings("unused")
    public static boolean shouldApplyMixin(String name) {
        return !name.endsWith("EntityLodo");
    }

    public static double getScale() {
        if (ModDetectorClean.BCC) {
            return BCCConfig.verticalStretch;
        }
        return 1.0D;
    }

    public static boolean enableCull() {
        return ModDetectorClean.BCC && BCCConfig.enableNothiriumCompat;
    }
}
