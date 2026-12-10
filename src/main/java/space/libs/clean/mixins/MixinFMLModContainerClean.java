/*
 * Copyright (c) Forge Development LLC and contributors
 * SPDX-License-Identifier: LGPL-2.1-only
 */
package space.libs.clean.mixins;

import net.minecraftforge.fml.common.*;
import net.minecraftforge.fml.common.versioning.VersionRange;

import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(value = FMLModContainer.class, priority = 100, remap = false)
public abstract class MixinFMLModContainerClean implements ModContainer {

    @Shadow
    private Map<String, Object> descriptor;

    @Shadow
    private VersionRange minecraftAccepted;

    /**
     * @author HowardZHY
     * @reason 1.13+
     */
    @Overwrite
    @Override
    public String getModId() {
        String modid = (String)descriptor.get("modid");
        if (modid == null) {
            modid = (String)descriptor.get("value");
        }
        return modid;
    }

    @SuppressWarnings("NameDoesntMatchTargetClass")
    @Inject(method = "bindMetadata", at = @At("TAIL"))
    public void bindMetadata(MetadataCollection collection, CallbackInfo ci) {
        minecraftAccepted = Loader.instance().getMinecraftModContainer().getStaticVersionRange();
    }
}

