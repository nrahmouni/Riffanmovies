package com.bytedance.adsdk.IlO.MY.tV;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum EO implements Cc {
    QUESTION("?", 0),
    COLON(":", 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS("-", 3),
    MULTI("*", 4),
    DIVISION("/", 4),
    MOD("%", 4);

    private final String cL;
    private final int es;
    private static final Map<String, EO> zPa = new HashMap(128);
    private static final Set<EO> cl = new HashSet();

    public static EO IlO(String str) {
        return zPa.get(str);
    }

    static {
        for (EO eo : values()) {
            zPa.put(eo.IlO(), eo);
            cl.add(eo);
        }
    }

    public static boolean IlO(Cc cc) {
        return cc instanceof EO;
    }

    public int MY() {
        return this.es;
    }

    EO(String str, int i) {
        this.cL = str;
        this.es = i;
    }

    public String IlO() {
        return this.cL;
    }
}
