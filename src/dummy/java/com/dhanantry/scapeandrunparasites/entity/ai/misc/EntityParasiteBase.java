package com.dhanantry.scapeandrunparasites.entity.ai.misc;

import net.minecraft.entity.monster.EntityMob;
import net.minecraft.world.World;

public abstract class EntityParasiteBase extends EntityMob {

    public boolean canChangeVariant;

    protected byte phaseCreated;

    public EntityParasiteBase(World worldIn) {
        super(worldIn);
    }

    public int getSkin() {
        return 0;
    }

    public void setSkin(int skin) {}
}
