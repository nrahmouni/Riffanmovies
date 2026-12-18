package com.ironsource;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum mg {
    UnknownProvider(0),
    DeliverySonic(1),
    MarketPlaceISX(3);

    public static final a b = new a(null);
    private final int a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0024 */
        /* JADX WARN: Code duplicated, block: B:20:? */
        public final mg a(Integer num) {
            for (mg mgVar : mg.values()) {
                if (num != null && mgVar.b() == num.intValue()) {
                    if (mgVar == null) {
                        return mg.UnknownProvider;
                    }
                    return mgVar;
                }
            }
            mgVar = null;
            if (mgVar == null) {
                return mg.UnknownProvider;
            }
            return mgVar;
        }

        public final mg a(String str) {
            wh.p.g(str, "dynamicDemandSourceId");
            List listK0 = fi.b0.K0(str, new String[]{"_"}, false, 0, 6, null);
            return listK0.size() < 2 ? mg.UnknownProvider : a(fi.x.q((String) listK0.get(1)));
        }
    }

    mg(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
