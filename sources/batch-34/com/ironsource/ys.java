package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum ys {
    Off(0),
    CurrentlyLoadedAds(1),
    CurrentlyLoadedAdsAndFullHistory(2);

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
        public final ys a(int i) {
            for (ys ysVar : ys.values()) {
                if (ysVar.a == i) {
                    if (ysVar == null) {
                        return ys.CurrentlyLoadedAds;
                    }
                    return ysVar;
                }
            }
            ysVar = null;
            if (ysVar == null) {
                return ys.CurrentlyLoadedAds;
            }
            return ysVar;
        }
    }

    ys(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
