package com.dbcprereq.latemixins;

import net.minecraft.entity.player.EntityPlayer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.dbcprereq.PrereqLogic;

/** handleStats3 e metodo de INSTANCIA no JRMCore 1.3.51 (nao estatico), por isso o handler tambem e de instancia. */
@Mixin(targets = "JinRyuu.JRMCore.JRMCorePacHanS", remap = false)
public abstract class MixinJRMCorePacHanS {

    @Inject(
        method = "handleStats3(BBBLnet/minecraft/entity/player/EntityPlayer;)V",
        at = @At("HEAD"),
        cancellable = true,
        remap = false)
    private void dbcprereq$gate(byte action, byte skill, byte x, EntityPlayer player, CallbackInfo ci) {
        if (PrereqLogic.blocksDbcSkill(action, skill, player)) {
            ci.cancel();
        }
    }
}
