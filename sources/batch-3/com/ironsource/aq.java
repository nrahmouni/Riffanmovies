package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aq {
    public static final a b = new a(null);
    public static final String c = "type";
    public static final String d = "single";
    public static final String e = "onShowSuccess";
    public static final String f = "onLoadSuccess";
    private final rd.c a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 */
    public aq(JSONObject jSONObject) {
        rd.c cVar;
        wh.p.g(jSONObject, "features");
        String strOptString = jSONObject.optString(c);
        if (strOptString == null) {
            cVar = null;
        } else {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1900843810) {
                if (iHashCode != -999907609) {
                    if (iHashCode == -902265784 && strOptString.equals(d)) {
                        cVar = rd.c.b;
                    } else {
                        cVar = null;
                    }
                } else if (strOptString.equals(e)) {
                    cVar = rd.c.c;
                } else {
                    cVar = null;
                }
            } else if (strOptString.equals(f)) {
                cVar = rd.c.d;
            } else {
                cVar = null;
            }
        }
        this.a = cVar;
    }

    public final rd.c a() {
        return this.a;
    }
}
