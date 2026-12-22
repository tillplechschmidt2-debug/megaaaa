package de.superwelt;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.mob.HuskEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class BossEntity extends HuskEntity {
    private final ServerBossBar bar;

    public BossEntity(EntityType<? extends BossEntity> type, World world) {
        super(type, world);
        bar = new ServerBossBar(type.getName(), BossBar.Color.RED, BossBar.Style.PROGRESS);
        setPersistent();
    }

    @Override
    protected void mobTick(ServerWorld world) {
        super.mobTick(world);
        bar.setPercent(getHealth() / getMaxHealth());
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity p) {
        super.onStartedTrackingBy(p);
        bar.addPlayer(p);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity p) {
        super.onStoppedTrackingBy(p);
        bar.removePlayer(p);
    }
}
