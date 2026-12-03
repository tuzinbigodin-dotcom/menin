package com.dbcprereq.latemixins;

import java.lang.reflect.Field;

import net.minecraft.entity.player.EntityPlayerMP;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.dbcprereq.AdditionsBridge;
import com.dbcprereq.DbcPrereq;
import com.dbcprereq.PrereqLogic;
import com.ximen.dbcadditions.packets.DBUPacketLearnSkill;

@Mixin(targets = "com.ximen.dbcadditions.packets.DBUPacketLearnSkill$Handler", remap = false)
public abstract class MixinAdditionsLearnSkill {

    @Inject(
        method = "onServerSide(Lnet/minecraft/entity/player/EntityPlayerMP;Lcom/ximen/dbcadditions/packets/DBUPacketLearnSkill;)V",
        at = @At("HEAD"),
        cancellable = true,
        remap = false)
    private void dbcprereq$gate(EntityPlayerMP player, DBUPacketLearnSkill msg, CallbackInfo ci) {
        try {
            if (player == null || msg == null) return;
            Field f = DBUPacketLearnSkill.class.getDeclaredField("skillID"); // campo package-private
            f.setAccessible(true);
            int id = f.getInt(msg);
            if (PrereqLogic.blocksBeast(player, AdditionsBridge.isBeastSkillId(id))) {
                ci.cancel();
            }
        } catch (Throwable t) {
            DbcPrereq.LOG.warn("Erro na trava do Beast; compra liberada", t);
        }
    }
}
