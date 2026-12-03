package com.dbcprereq;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

import JinRyuu.JRMCore.JRMCoreH;

/**
 * Regras das travas. Qualquer erro inesperado LIBERA a compra (fail-open) e vai para o log,
 * para este mod nunca travar o jogo nem impedir o jogador de progredir por bug.
 */
public final class PrereqLogic {

    // Indices na lista DBCSkillsIDs do JRMCore: ... 8=KK, 9=GF (God Form), ... 16=UI, 17=IT, 18=GD (God of Destruction)
    public static final int SKILL_GOD_FORM = 9;
    public static final int SKILL_ULTRA_INSTINCT = 16;
    public static final int SKILL_GOD_OF_DESTRUCTION = 18;

    /** Nivel da skill racial do Saiyajin exigido para comprar a God Form (7 = SSJ4). */
    public static final int GOD_FORM_RACIAL_LEVEL = 7;
    /** Nivel do Ultra Instinct exigido para comprar o Beast. */
    public static final int BEAST_UI_LEVEL = 3;

    private PrereqLogic() {}

    private static void say(EntityPlayer p, String text) {
        ChatComponentText c = new ChatComponentText(text);
        c.getChatStyle().setColor(EnumChatFormatting.RED);
        p.addChatMessage(c);
    }

    /** Chamado no inicio de JRMCorePacHanS.handleStats3. Retorna true para CANCELAR a compra. */
    public static boolean blocksDbcSkill(int action, int skillIndex, EntityPlayer p) {
        try {
            if (p == null || action != 1) return false; // action 1 = comprar skill (onde o JRMCore faz a propria checagem)

            if (skillIndex == SKILL_GOD_FORM) {
                int race = JRMCoreH.getByte(p, "jrmcRace");
                if (JRMCoreH.rc_sai(race) && JRMCoreH.SklLvlX(p) < GOD_FORM_RACIAL_LEVEL) {
                    say(p, "Voce precisa da skill racial no nivel " + GOD_FORM_RACIAL_LEVEL + " (SSJ4) para aprender a God Form.");
                    return true;
                }
            } else if (skillIndex == SKILL_GOD_OF_DESTRUCTION) {
                if (!AdditionsBridge.hasBeast(p)) {
                    say(p, "Voce precisa ter o Beast para aprender o God of Destruction.");
                    return true;
                }
            }
        } catch (Throwable t) {
            DbcPrereq.LOG.warn("Erro na checagem de pre-requisito da skill DBC; compra liberada", t);
        }
        return false;
    }

    /** Chamado no inicio do handler de compra do Additions. Retorna true para CANCELAR. */
    public static boolean blocksBeast(EntityPlayer p, boolean isBeast) {
        try {
            if (p == null || !isBeast) return false;
            int ui = JRMCoreH.SklLvl(SKILL_ULTRA_INSTINCT, JRMCoreH.PlyrSkills(p));
            if (ui < BEAST_UI_LEVEL) {
                say(p, "Voce precisa do Ultra Instinct nivel " + BEAST_UI_LEVEL + " para aprender o Beast.");
                return true;
            }
        } catch (Throwable t) {
            DbcPrereq.LOG.warn("Erro na checagem do Beast; compra liberada", t);
        }
        return false;
    }
}
