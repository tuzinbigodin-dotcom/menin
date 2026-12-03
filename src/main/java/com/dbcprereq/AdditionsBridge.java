package com.dbcprereq;

import net.minecraft.entity.player.EntityPlayer;

import com.ximen.dbcadditions.data.DBCAPlayer;
import com.ximen.dbcadditions.data.skills.DBCASkill;
import com.ximen.dbcadditions.data.skills.DBCASkills;

/** Unico ponto que toca em classes do DBC Additions (so e chamado quando o Additions esta instalado). */
public final class AdditionsBridge {

    private AdditionsBridge() {}

    /** Sem o Additions instalado nao existe Beast, entao a trava do God of Destruction nao se aplica. */
    public static boolean hasBeast(EntityPlayer p) {
        if (!cpw.mods.fml.common.Loader.isModLoaded("dbcadditions")) return true;
        DBCASkill beast = DBCASkills.getSkillByCode("beast");
        if (beast == null) return true; // codigo mudou numa versao nova: nao trava
        return new DBCAPlayer(p).hasSkill(beast);
    }

    public static boolean isBeastSkillId(int skillId) {
        DBCASkill s = DBCASkills.getSkill(skillId);
        if (s == null) return false;
        return "beast".equalsIgnoreCase(s.getName()) || "beast".equalsIgnoreCase(s.getCode());
    }
}
