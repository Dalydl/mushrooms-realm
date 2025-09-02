package net.Wekston.musrooms_realm.registry.Entity.entity;

import net.Wekston.musrooms_realm.registry.ModVillagers;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

import static net.Wekston.musrooms_realm.Config.despawnNumber;

public class RedMushroomEntity extends AbstractVillager {

    protected SoundEvent getHurtSound() {
        return null;
    }


    protected SoundEvent getDeathSound() {
        return SoundEvents.DOLPHIN_DEATH;
    }

    private BlockPos redTarget;

    private int lifetimeTicks = 0;
    private final int maxLifetime = 20 * despawnNumber;
    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide) {
            lifetimeTicks++;

            if (lifetimeTicks >= maxLifetime) {
                this.remove(RemovalReason.DISCARDED);
            }
        }
    }
    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel p_146743_, AgeableMob p_146744_) {
        return null;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("MyDataKey", myDataValue);
    }

    private int myDataValue;

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("MyDataKey", 3)) {
            myDataValue = compound.getInt("MyDataKey");
        }
    }

    public int getMyDataValue() {
        return myDataValue;
    }

    public void setMyDataValue(int value) {
        this.myDataValue = value;
    }

    public RedMushroomEntity(EntityType<? extends RedMushroomEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new TradeWithPlayerGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 0.35D));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.35D));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 10f));
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new MoveTowardsRestrictionGoal(this, 0.35D));
    }

    protected float getStandingEyeHeight(Pose p_35297_, EntityDimensions p_35298_) {
        return this.isBaby() ? 0.41F : 0.75F;
    }
    @Override
    public void onAddedToWorld() {
        super.onAddedToWorld();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Pig.createMobAttributes();
    }

    @Override
    protected void rewardTradeXp(MerchantOffer offer) {
    }


    public boolean showProgressBar() {
        return false;
    }
    @Override
    protected void updateTrades() {
        MerchantOffers offers = this.getOffers();
        VillagerTrades.ItemListing[] trades = ModVillagers.MUSHROOMS.get(2);
        if (trades != null) {
            for (VillagerTrades.ItemListing trade : trades) {
                offers.add(trade.getOffer(this, RandomSource.create()));
            }
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (!itemstack.is(Items.VILLAGER_SPAWN_EGG) && this.isAlive() && !this.isTrading() && !this.isBaby()) {
            if (hand == InteractionHand.MAIN_HAND) {
                player.awardStat(Stats.TALKED_TO_VILLAGER);
            }
            if (this.getOffers().isEmpty()) {
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            } else {
                if (!this.level().isClientSide) {
                    this.setTradingPlayer(player);
                    this.openTradingScreen(player, this.getDisplayName(), 1);
                }
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
        } else {
            return super.mobInteract(player, hand);
        }
    }


    public void setRedTarget(@Nullable BlockPos target) {
        this.redTarget = target;
    }

    @Nullable
    BlockPos getRedTarget() {
        return this.redTarget;
    }

    class RedToPositionGoal extends Goal {
        final RedMushroomEntity trader;
        final double stopDistance;
        final double speedModifier;

        RedToPositionGoal(RedMushroomEntity trader, double stopDistance, double speedModifier) {
            this.trader = trader;
            this.stopDistance = stopDistance;
            this.speedModifier = speedModifier;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public void stop() {
            this.trader.setRedTarget(null);
            RedMushroomEntity.this.navigation.stop();
        }

        @Override
        public boolean canUse() {
            BlockPos blockpos = this.trader.getRedTarget();
            return blockpos != null && this.isTooFarAway(blockpos, this.stopDistance);
        }

        @Override
        public void tick() {
            BlockPos blockpos = this.trader.getRedTarget();
            if (blockpos != null && RedMushroomEntity.this.navigation.isDone()) {
                if (this.isTooFarAway(blockpos, 10.0D)) {
                    Vec3 vec3 = (new Vec3((double) blockpos.getX() - this.trader.getX(),
                            (double) blockpos.getY() - this.trader.getY(),
                            (double) blockpos.getZ() - this.trader.getZ())).normalize();
                    Vec3 vec31 = vec3.scale(10.0D).add(this.trader.getX(), this.trader.getY(), this.trader.getZ());
                    RedMushroomEntity.this.navigation.moveTo(vec31.x, vec31.y, vec31.z, this.speedModifier);
                } else {
                    RedMushroomEntity.this.navigation.moveTo((double) blockpos.getX(), (double) blockpos.getY(), (double) blockpos.getZ(), this.speedModifier);
                }
            }
        }

        private boolean isTooFarAway(BlockPos target, double distance) {
            return !target.closerToCenterThan(this.trader.position(), distance);
        }
    }
}


