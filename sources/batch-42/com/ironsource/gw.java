package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class gw {
    public static final a d = new a(null);
    private final u2 a;
    private final u1 b;
    private final bp c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final gw a(u2 u2Var, u1 u1Var) {
            wh.p.g(u2Var, "adTools");
            wh.p.g(u1Var, "adUnitData");
            return u1Var.t() ? new o5(u2Var, u1Var) : new jo(u2Var, u1Var);
        }
    }

    public static final class b implements bp {
    }

    public gw(u2 u2Var, u1 u1Var) {
        wh.p.g(u2Var, "adTools");
        wh.p.g(u1Var, "adUnitData");
        this.a = u2Var;
        this.b = u1Var;
        this.c = new b();
    }

    private final z a(l5 l5Var, i5 i5Var, c0 c0Var, g0 g0Var) {
        String strC;
        String str;
        u1 u1Var = this.b;
        String strC2 = l5Var.c();
        wh.p.f(strC2, "item.instanceName");
        NetworkSettings networkSettingsA = u1Var.a(strC2);
        if (networkSettingsA == null) {
            strC = l5Var.c();
            wh.p.f(strC, "item.instanceName");
            str = "Could not find matching provider settings for auction response item";
        } else {
            if (g0Var != null) {
                com.ironsource.mediationsdk.c.b().b(networkSettingsA, this.b.b().a(), this.b.b().b());
                int iF = this.a.f();
                u1 u1Var2 = this.b;
                return c0Var.a(new a0(u1Var2, networkSettingsA, i5Var, new a3(networkSettingsA, u1Var2.b(networkSettingsA), this.b.b().a()), l5Var, iF), g0Var);
            }
            strC = l5Var.c();
            wh.p.f(strC, "item.instanceName");
            str = "Could not find matching adInstancePayload for auction response item";
        }
        a(str, strC);
        return null;
    }

    private final void a(String str, String str2) {
        String str3 = str + " - item = " + str2;
        IronLog.INTERNAL.error(m1.a(this.a, str3, null, 2, null));
        this.a.e().h().h(str3);
    }

    public bp a() {
        return this.c;
    }

    public final iw a(List<? extends l5> list, Map<String, g0> map, i5 i5Var, c0 c0Var) {
        wh.p.g(list, "waterfallItems");
        wh.p.g(map, "adInstancePayloads");
        wh.p.g(i5Var, "auctionData");
        wh.p.g(c0Var, "adInstanceFactory");
        IronLog.INTERNAL.verbose(m1.a(this.a, "waterfall.size() = " + list.size(), null, 2, null));
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            l5 l5Var = list.get(i);
            z zVarA = a(l5Var, i5Var, c0Var, map.get(l5Var.c()));
            if (zVarA != null && zVarA.g() != null) {
                arrayList.add(zVarA);
            }
        }
        iw iwVar = new iw(arrayList);
        IronLog.INTERNAL.verbose(m1.a(this.a, "updateWaterfall() - next waterfall is " + iwVar + ".toWaterfallString()", null, 2, null));
        return iwVar;
    }

    public abstract void a(c0 c0Var, hw hwVar);
}
