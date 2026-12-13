package space.libs.clean.mixins.mods.srp;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import net.minecraft.entity.*;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo @SuppressWarnings("all")
@Mixin(targets = "com.dhanantry.scapeandrunparasites.entity.monster.inborn.EntityLodo", remap = false, priority = 1100)
public class MixinEntityLodo extends EntityParasiteBase {

    public MixinEntityLodo(World worldIn) {
        super(worldIn);
    }

    @Inject(method = "func_82167_n", at = @At("RETURN"))
    protected void collideWithEntity(Entity entityIn, CallbackInfo ci) {
        if (!this.worldObj.isRemote && entityIn instanceof EntityLivingBase && !(entityIn instanceof EntityParasiteBase) && getSkin() == 5) {
            SRPPotions.applyStackPotion(SRPPotions.VIRA_E, (EntityLivingBase) entityIn, 100, 0);
        }
    }

    @Override
    public IEntityLivingData onInitialSpawn(DifficultyInstance difficulty, IEntityLivingData livingdata) {
        IEntityLivingData floo = super.onInitialSpawn(difficulty, livingdata);
        if (this.rand.nextDouble() < SRPConfig.variantChance || this.phaseCreated >= SRPConfigSystems.evolutionParasiteAlwaysVariant || this.canChangeVariant)
            switch (this.rand.nextInt(2)) {
                case 0:
                    setSkin(5);
                    break;
                case 1:
                    setSkin(6);
                    break;
            }
        return floo;
    }
}
