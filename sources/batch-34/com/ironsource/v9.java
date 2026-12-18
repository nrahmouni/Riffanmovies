package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum v9 {
    IADS("iads"),
    UADS("uads"),
    SHARED("shared"),
    NONE(a9.h.E);

    public static final a b = new a(null);
    private final String a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001b */
        /* JADX WARN: Code duplicated, block: B:14:? */
        public final v9 a(String str) {
            for (v9 v9Var : v9.values()) {
                if (wh.p.b(v9Var.b(), str)) {
                    if (v9Var == null) {
                        return v9.NONE;
                    }
                    return v9Var;
                }
            }
            v9Var = null;
            if (v9Var == null) {
                return v9.NONE;
            }
            return v9Var;
        }
    }

    v9(String str) {
        this.a = str;
    }

    public static final v9 a(String str) {
        return b.a(str);
    }

    public final String b() {
        return this.a;
    }
}
