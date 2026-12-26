/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.entity.item;

import drzhark.mocreatures.MoCTools;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.entity.hunter.MoCEntityKomodo;
import drzhark.mocreatures.entity.hunter.MoCEntityManticorePet;
import drzhark.mocreatures.entity.hunter.MoCEntityPetScorpion;
import drzhark.mocreatures.entity.hunter.MoCEntitySnake;
import drzhark.mocreatures.entity.neutral.MoCEntityOstrich;
import drzhark.mocreatures.entity.neutral.MoCEntityWyvern;
import drzhark.mocreatures.entity.tameable.IMoCTameable;
import drzhark.mocreatures.init.MoCEntities;
import drzhark.mocreatures.init.MoCItems;
import drzhark.mocreatures.item.MoCItemEgg;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;

public class MoCEntityEgg extends Mob implements IEntityWithComplexSpawn {

    public int eggType;
    private int tCounter;
    private int lCounter;

    public MoCEntityEgg(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        this.setNoAi(true);
        this.setSilent(true);
        this.tCounter = 0;
        this.lCounter = 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0D);
    }

    @Override
    protected void registerGoals() {}

    @Override
    protected float getSoundVolume() {
        return 0.4F;
    }

    public ResourceLocation getTexture() {
        return MoCreatures.proxy.getModelTexture("egg.png");
    }

    // Egg stealing logic
    @Override
    public void playerTouch(Player player) {
        int type = this.eggType;
        if (type == 30) {
            type = 31;
        }

        ItemStack eggStack = MoCItemEgg.createEggStack(MoCItems.MOC_EGG.get(), type);

        if (this.lCounter > 10 && player.getInventory().add(eggStack)) {
            this.playSound(SoundEvents.ITEM_PICKUP, 0.2F, (this.random.nextFloat() - this.random.nextFloat()) * 0.7F + 1.0F);
            if (!this.level().isClientSide) {
                player.awardStat(Stats.ITEM_PICKED_UP.get(MoCItems.MOC_EGG.get()));
                this.discard();
            }
        }
    }

    @Override
    public void aiStep() {
        this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
        this.yHeadRot = this.getYRot();
        this.yBodyRot = this.getYRot();

        if (!this.level().isClientSide) {
            if (this.random.nextInt(20) == 0) this.lCounter++;
            if (this.lCounter > 500 && this.level().getNearestPlayer(this, 24D) == null) this.discard();

            boolean inWater = this.isInWater();
            if (!inWater && getEggType() > 20 && (this.random.nextInt(20) == 0)) handleLandHatching();
        }
    }

    public int getSize() {
        if (getEggType() == 30 || getEggType() == 31) {
            return 170;
        }
        return 100;
    }

    private void handleLandHatching() {
        this.tCounter++;
        if (this.tCounter % 5 == 0) this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.2D, 0.0D));
        if (this.tCounter == 5) notifyEggHatching();

        if (this.tCounter >= 30) {
            Player player = this.level().getNearestPlayer(this, 24D);

            if (getEggType() > 20 && getEggType() < 29) {
                MoCEntitySnake snakey = new MoCEntitySnake(MoCEntities.SNAKE.get(), this.level());
                snakey.setTypeMoC(getEggType() - 20);
                initializeHatchling(snakey, 50);
                spawnEggEntity(snakey, player);
            }

            if (getEggType() == 30 || getEggType() == 31 || getEggType() == 32) {
                MoCEntityOstrich ostrich = new MoCEntityOstrich(MoCEntities.OSTRICH.get(), this.level());
                ostrich.setTypeMoC(this.level().dimension().location().getPath().contains("nether") || getEggType() == 32 ? 5 : 1);
                initializeHatchling(ostrich, 35);
                ostrich.setPos(this.getX(), this.getY(), this.getZ());
                this.level().addFreshEntity(ostrich);
                if (getEggType() == 31 && player != null) MoCTools.tameWithName(player, ostrich);
            }

            if (getEggType() == 33) {
                MoCEntityKomodo komodo = new MoCEntityKomodo(MoCEntities.KOMODO_DRAGON.get(), this.level());
                komodo.setPos(this.getX(), this.getY(), this.getZ());
                initializeHatchling(komodo, 35);
                this.level().addFreshEntity(komodo);
                if (player != null) MoCTools.tameWithName(player, komodo);
            }

            if (getEggType() > 40 && getEggType() < 46) {
                MoCEntityPetScorpion scorp = new MoCEntityPetScorpion(MoCEntities.PET_SCORPION.get(), this.level());
                scorp.setTypeMoC(getEggType() - 40);
                initializeHatchling(scorp, 20);
                scorp.setPos(this.getX(), this.getY(), this.getZ());
                this.level().addFreshEntity(scorp);
                if (player != null) MoCTools.tameWithName(player, scorp);
            }

            if (getEggType() > 49 && getEggType() < 62) {
                MoCEntityWyvern wyv = new MoCEntityWyvern(MoCEntities.WYVERN.get(), this.level());
                wyv.setTypeMoC(getEggType() - 49);
                initializeHatchling(wyv, 30);
                spawnEggEntity(wyv, player);
                wyv.setHealth(wyv.getMaxHealth());
            }

            if (getEggType() > 61 && getEggType() < 67) {
                MoCEntityManticorePet mant = new MoCEntityManticorePet(MoCEntities.MANTICORE_PET.get(), this.level());
                mant.setTypeMoC(getEggType() - 61);
                initializeHatchling(mant, 30);
                spawnEggEntity(mant, player);
                mant.setHealth(mant.getMaxHealth());
            }

            MoCTools.playCustomSound(this, SoundEvents.CHICKEN_EGG);
            this.discard();
        }
    }

    private void spawnEggEntity(Mob entity, Player owner) {
        entity.setPos(this.getX(), this.getY(), this.getZ());
        if (entity instanceof drzhark.mocreatures.entity.IMoCEntity creature) {
            int age = creature.getIsAdult() || creature.getMoCAge() <= 0 ? 30 : creature.getMoCAge();
            initializeHatchling(entity, age);
        }
        this.level().addFreshEntity(entity);
        if (owner != null) MoCTools.tameWithName(owner, (IMoCTameable) entity);
    }

    /** Initialize both age systems before an egg's entity is sent to clients. */
    public static void initializeHatchling(Mob entity, int age) {
        if (entity instanceof AgeableMob ageable) ageable.setAge(-24000);
        if (entity instanceof drzhark.mocreatures.entity.IMoCEntity creature) {
            creature.setAdult(false);
            creature.setMoCAge(age);
        }
    }

    private void notifyEggHatching() {
        Player player = this.level().getNearestPlayer(this, 24D);
        if (player != null) {
            player.sendSystemMessage(Component.translatable("msg.mocreatures.egg", (int) this.getX(), (int) this.getY(), (int) this.getZ()));
        }
    }

    public int getEggType() { return this.eggType; }
    public void setEggType(int eggType) { this.eggType = eggType; }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.eggType = compound.getInt("EggType");
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("EggType", this.eggType);
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
        buffer.writeVarInt(this.eggType);
    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf additionalData) {
        this.eggType = additionalData.readVarInt();
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distanceSq) { return true; }

    @Override
    public boolean canBeCollidedWith() { return true; }
}
