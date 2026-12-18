package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class bo {
    private final h5 a;
    private final boolean b;

    public static final class a {
        public static final a a = new a();
        public static final String b = "adm";
        public static final String c = "isOneFlow";
        public static final String d = "isMultipleAdObjects";
        public static final String e = "adsInternalInfo";
        public static final String f = "success";
        public static final String g = "error";
        public static final String h = "data";

        private a() {
        }
    }

    public bo() {
        this(null, false, 3, null);
    }

    public bo(h5 h5Var, boolean z) {
        this.a = h5Var;
        this.b = z;
    }

    public /* synthetic */ bo(h5 h5Var, boolean z, int i, wh.i iVar) {
        this((i & 1) != 0 ? null : h5Var, (i & 2) != 0 ? false : z);
    }

    public final HashMap<String, String> a() {
        m5 m5VarG;
        HashMap<String, String> map = new HashMap<>();
        map.put(a.c, String.valueOf(this.b));
        map.put(a.d, "true");
        List listA = qm.r.d().F().a();
        String string = (listA != null ? IronSourceVideoBridge.jsonObjectInit().put(a.f, true).put("data", listA) : IronSourceVideoBridge.jsonObjectInit().put(a.f, false).put("error", "Failed to get ad internal info")).toString();
        wh.p.f(string, "if (jsonAdInternalInfo !…    .toString()\n        }");
        map.put(a.e, string);
        h5 h5Var = this.a;
        if (h5Var != null && (m5VarG = h5Var.g()) != null) {
            map.put(a.b, m5VarG.a());
            map.putAll(m5VarG.b());
        }
        return map;
    }
}
