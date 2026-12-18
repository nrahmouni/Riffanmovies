package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum l8 {
    Day("d", 86400000),
    Hour("h", 3600000),
    Second("s", 1000);

    public static final a c = new a(null);
    private final String a;
    private final long b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final l8 a(String str) {
            for (l8 l8Var : l8.values()) {
                if (wh.p.b(l8Var.a, str)) {
                    return l8Var;
                }
            }
            return null;
        }
    }

    l8(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public static /* synthetic */ long a(l8 l8Var, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inMilliseconds");
        }
        if ((i & 1) != 0) {
            num = 1;
        }
        return l8Var.a(num);
    }

    public final long a(Integer num) {
        return ((long) (num != null ? num.intValue() : 1)) * this.b;
    }
}
