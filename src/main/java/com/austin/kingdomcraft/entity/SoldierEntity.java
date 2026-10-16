package com.austin.kingdomcraft.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class SoldierEntity extends PathfinderMob {

    public SoldierEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    /*
    * registerGoals() is called once when the entitiy is created.
    * This is where you define all of the mob's AI behaviors.
    * Lower priority number = higher importance.
     */

    @Override
    protected void registerGoals(){
        // Priority 0: Don't drown - swim to the surface if in water
        this.goalSelector.addGoal(0, new FloatGoal(this));

        // priority 5: Wander around randomly when idle
        // The 1.0D paramater is the speed modifier (1.0 =  normal walking speed)
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this 1.0D));

        // priority 6: Look at nearby players within 8 blocks
        this.goalSelecter.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));

        // priority 7: Randomly look around when nothing else to do
        this.goalSelecter.addGoal(7, new RandomLookAroundGoal(this));

    }

    /*
    * createAttributes() defines the base stats for this entity.
    * this is called during entity registration, NOT per-instance.
    * 
    * You MUST define attributes here or the game will crash
    * when trying to spawn the entitiy
    */

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
            // base health: 20.0 = 10 hearts, same as player
            .add(attributes.MAX_HEALTH, 20.0D)
            // Movement speed: 0.3 is roughly player walking speed
            .add(attributes.MOVEMENT_SPEED, 0.3D)
            // Attack damage: 30.0 = 1.5 hearts per hit
            .add(attributes.ATTACK_DAMAGE, 3.0D)
            //Follow range: how far the mob can detect targets
            .add(attributes.FOLLOW_RANGE, 32.0D);
    }
    
}
