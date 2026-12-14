package net.solarelixir.solaris.entity.custom;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.loot.LootTable;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.solarelixir.solaris.datagen.SolarisLootTableProvider;
import net.solarelixir.solaris.entity.ai.goal.MonstrositreeAttackGoal;

import java.util.*;

public class MonstrositreeEntity extends HostileEntity {
    public final AnimationState idleAnimationState = new AnimationState();
    public int attackMove;
    public final AnimationState attack_1 = new AnimationState();
    public final AnimationState attack_2 = new AnimationState();
    public final AnimationState attack_3 = new AnimationState();
    private static final int ATTACK_1_LENGTH = 20;
    private static final int ATTACK_2_LENGTH = 20;
    private static final int ATTACK_3_LENGTH = 30;
    public int idleAnimationTimeout = 20;
    public int attackCooldown = 20;
    private int hitFrame;
    private Set<UUID> attackingPlayerUUID = new HashSet<>();
    private int attackingPlayers;
    private static final TrackedData<Integer> amountOfAttackingPlayers = DataTracker.registerData(MonstrositreeEntity.class, TrackedDataHandlerRegistry.INTEGER);
    public float attackDamage = 5.0f + (2.5f * attackingPlayers);

    private final String PLAYER_UUID_KEY = "PlayerUUID";
    private final String LIST_OF_ATTACKERS_KEY = "ListOfAttackers";

    public MonstrositreeEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }

    private final ServerBossBar bossBar = new ServerBossBar(Text.translatable("entity.solaris.monstrositree"),
            BossBar.Color.GREEN, BossBar.Style.NOTCHED_10);

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 1.0D));
        this.goalSelector.add(3, new LookAroundGoal(this));
        this.initCustomGoals();
    }

    protected void initCustomGoals() {
        this.goalSelector.add(1, new MonstrositreeAttackGoal(this, 1.75));
        this.targetSelector.add(0, new ActiveTargetGoal<>(this, PlayerEntity.class, false));
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 200)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.15)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0f)
                //.add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 0)
                .add(EntityAttributes.GENERIC_ATTACK_KNOCKBACK, 0.5)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32)
                .add(EntityAttributes.GENERIC_STEP_HEIGHT, 1.5)
                ;
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 2000;
            this.idleAnimationState.start(this.age);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    private void healWhenNewPlayer() {
        if (this.attackingPlayers != 1) {
            this.setHealth(this.getHealth() + this.getMaxHealth());
        }
    }

    private void setupAttackAnimations() { //Works
        attackMove = this.random.nextInt(3) + 1;
        switch (attackMove) {
            case (1) -> {
                this.attack_1.start(this.age);
                hitFrame = 14;
                attackCooldown = ATTACK_1_LENGTH + 20;
            }
            case (2) -> {
                this.attack_2.start(this.age);
                hitFrame = 15;
                attackCooldown = ATTACK_2_LENGTH + 20;
            }
            case (3) -> {
                this.attack_3.start(this.age/2);
                hitFrame = 20;
                attackCooldown = ATTACK_3_LENGTH + 20;
            }
        }
    }

    //Written with the help of Vairosh!
    private void performAttackHitbox() {
        List<Entity> nearbyEntities = this.getWorld().getEntitiesByClass(Entity.class, this.getBoundingBox().expand(3.0D),
                entity -> entity != this && entity.isAlive());

        for (Entity target : nearbyEntities) {
            if (target instanceof PlayerEntity) {
                target.damage(this.getDamageSources().mobAttack(this), attackDamage);
            }
        }
    }


    @Override
    protected void tickHandSwing() {
        if (this.handSwinging) {
            if (this.handSwingTicks == 0) {
                this.setupAttackAnimations();
            }
            ++this.handSwingTicks;

            if (this.handSwingTicks == this.hitFrame) {
                performAttackHitbox();
            }
        } else {
            this.handSwingTicks = 0;
            --this.attackCooldown;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            this.setupAnimationStates();
        }
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(amountOfAttackingPlayers, 0);
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
    }

    @Override
    protected boolean shouldAlwaysDropXp() {
        return true;
    }

    @Override
    protected int getXpToDrop() {
        return 500;
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        Entity attacker = source.getAttacker();

        if (attacker instanceof PlayerEntity && !this.getWorld().isClient) {
            attackingPlayerUUID.add(attacker.getUuid());
            attackingPlayers = attackingPlayerUUID.size();
            this.dataTracker.set(amountOfAttackingPlayers, attackingPlayers);
        }

        return super.damage(source, amount);
    }

    @Override
    protected RegistryKey<LootTable> getLootTableId() {
        return SolarisLootTableProvider.MONSTROSITREE_LOOT_TABLE;
    }

    @Override
    protected void dropLoot(DamageSource damageSource, boolean causedByPlayer) {
        if (this.attackingPlayerUUID.size() > 1) {
            for (int i = 0; i < this.attackingPlayerUUID.size(); i++) {
                super.dropLoot(damageSource, causedByPlayer);
            }
        } else {
            super.dropLoot(damageSource, causedByPlayer);
        }
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        NbtList list = new NbtList();

        for (UUID uuid : this.attackingPlayerUUID) {
            NbtCompound entry = new NbtCompound();
            entry.putUuid(PLAYER_UUID_KEY, uuid);
            list.add(entry);
        }

        nbt.put(LIST_OF_ATTACKERS_KEY, list);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);

        this.attackingPlayerUUID.clear();
        if (nbt.contains(LIST_OF_ATTACKERS_KEY, NbtElement.LIST_TYPE)) {
            NbtList list = nbt.getList(LIST_OF_ATTACKERS_KEY, NbtElement.COMPOUND_TYPE);
            for (int i = 0; i < list.size(); i++) {
                NbtCompound entry = list.getCompound(i);
                if (entry.containsUuid(PLAYER_UUID_KEY)) {
                    this.attackingPlayerUUID.add(entry.getUuid(PLAYER_UUID_KEY));
                }
            }
        }

        this.dataTracker.set(amountOfAttackingPlayers, this.attackingPlayerUUID.size());
    }
}

