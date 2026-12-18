package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum aj {
    NonBidder(1),
    Bidder(2),
    NotSupported(-1);

    public static final a b = new a(null);
    private final int a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x001d */
        /* JADX WARN: Code duplicated, block: B:17:? */
        public final aj a(int i) {
            for (aj ajVar : aj.values()) {
                if (ajVar.a == i) {
                    if (ajVar == null) {
                        return aj.NotSupported;
                    }
                    return ajVar;
                }
            }
            ajVar = null;
            if (ajVar == null) {
                return aj.NotSupported;
            }
            return ajVar;
        }
    }

    aj(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }

    public final boolean b(aj ajVar) {
        wh.p.g(ajVar, "instanceType");
        return ajVar.b() == this.a;
    }
}
