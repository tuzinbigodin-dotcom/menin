package com.dbcprereq;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.gtnewhorizon.gtnhmixins.ILateMixinLoader;
import com.gtnewhorizon.gtnhmixins.LateMixin;

@LateMixin
public class DbcLateMixins implements ILateMixinLoader {

    @Override
    public String getMixinConfig() {
        return "mixins.dbcprereq.late.json";
    }

    @Override
    public List<String> getMixins(Set<String> loadedMods) {
        List<String> list = new ArrayList<>();
        list.add("MixinJRMCorePacHanS"); // trava da God Form e do God of Destruction
        if (loadedMods.contains("dbcadditions")) {
            list.add("MixinAdditionsLearnSkill"); // trava do Beast
        }
        return list;
    }
}
