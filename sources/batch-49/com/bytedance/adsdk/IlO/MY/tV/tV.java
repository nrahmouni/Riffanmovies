package com.bytedance.adsdk.IlO.MY.tV;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum tV implements Cc {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(",");

    private static final Map<String, tV> vCE;
    private final String Bc;

    public static boolean IlO(Cc cc) {
        return cc instanceof tV;
    }

    static {
        HashMap map = new HashMap(128);
        vCE = map;
        for (tV tVVar : map.values()) {
            vCE.put(tVVar.IlO(), tVVar);
        }
    }

    public String IlO() {
        return this.Bc;
    }

    tV(String str) {
        this.Bc = str;
    }
}
