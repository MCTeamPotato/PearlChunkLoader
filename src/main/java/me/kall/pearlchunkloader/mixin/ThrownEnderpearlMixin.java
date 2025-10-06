package me.kall.pearlchunkloader.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownEnderpearl.class)
public abstract class ThrownEnderpearlMixin extends EntityMixin {
    @Override
    protected void beforeChunkUpdate(CallbackInfo ci) {
        ThrownEnderpearl pearl = (ThrownEnderpearl) (Object) this;
        if (pearl.level() instanceof ServerLevel serverLevel) {
            ChunkPos pos = pearl.chunkPosition();
            serverLevel.setChunkForced(pos.x, pos.z, false);
        }
    }

    @Override
    protected void afterChunkUpdate(CallbackInfo ci) {
        ThrownEnderpearl pearl = (ThrownEnderpearl) (Object) this;
        if (pearl.level() instanceof ServerLevel serverLevel) {
            ChunkPos pos = pearl.chunkPosition();
            serverLevel.setChunkForced(pos.x, pos.z, true);
        }
    }
}
