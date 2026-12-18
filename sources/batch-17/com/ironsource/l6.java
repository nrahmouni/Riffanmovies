package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class l6 extends u1 {
    public static final a z = new a(null);
    private final i6 t;
    private final boolean u;
    private final t1 v;
    private final t6 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f449x;
    private final String y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final l6 a(i6 i6Var, hl hlVar, boolean z) {
            List listH;
            qs qsVarD;
            wh.p.g(i6Var, "adProperties");
            u1.a aVar = u1.r;
            r8 r8VarC = (hlVar == null || (qsVarD = hlVar.d()) == null) ? null : qsVarD.c();
            t6 t6VarC = r8VarC != null ? r8VarC.c() : null;
            if (t6VarC == null) {
                throw new IllegalStateException("Error getting " + i6Var.a() + " configurations");
            }
            if (hlVar == null || (listH = hlVar.d(i6Var.e(), i6Var.c())) == null) {
                listH = jh.s.h();
            }
            String userIdForNetworks = IronSourceUtils.getUserIdForNetworks();
            ArrayList arrayList = new ArrayList(jh.t.r(listH, 10));
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                arrayList.add(((do) it.next()).f());
            }
            tk tkVarB = tk.b();
            wh.p.f(tkVarB, "getInstance()");
            return new l6(i6Var, z, new t1(userIdForNetworks, arrayList, tkVarB), t6VarC);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l6(i6 i6Var, boolean z2, t1 t1Var, t6 t6Var) {
        wh.p.g(i6Var, "adProperties");
        wh.p.g(t1Var, "adUnitCommonData");
        wh.p.g(t6Var, "configs");
        String strF = t1Var.f();
        List listD = t1Var.d();
        tk tkVarE = t1Var.e();
        n5 n5VarD = t6Var.d();
        wh.p.f(n5VarD, "configs.bannerAuctionSettings");
        super(i6Var, z2, strF, listD, tkVarE, n5VarD, t6Var.a(), (int) (t6Var.b() / ((long) IronSourceError.AUCTION_ERROR_REQUEST)), t6Var.c(), t6Var.f(), -1, new m2(m2.a.b, t6Var.d().j(), t6Var.d().b(), 1000 * ((long) t6Var.h())), t6Var.e(), t6Var.l(), t6Var.n(), t6Var.m(), false, C.DEFAULT_BUFFER_SEGMENT_SIZE, null);
        this.t = i6Var;
        this.u = z2;
        this.v = t1Var;
        this.w = t6Var;
        this.f449x = "BN";
        this.y = "MADU_BN";
    }

    public static /* synthetic */ l6 a(l6 l6Var, i6 i6Var, boolean z2, t1 t1Var, t6 t6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            i6Var = l6Var.t;
        }
        if ((i & 2) != 0) {
            z2 = l6Var.u;
        }
        if ((i & 4) != 0) {
            t1Var = l6Var.v;
        }
        if ((i & 8) != 0) {
            t6Var = l6Var.w;
        }
        return l6Var.a(i6Var, z2, t1Var, t6Var);
    }

    /* JADX INFO: renamed from: A, reason: from bridge method before code generation */
    public i6 b() {
        return this.t;
    }

    public final t1 B() {
        return this.v;
    }

    public final t6 C() {
        return this.w;
    }

    public final l6 a(i6 i6Var, boolean z2, t1 t1Var, t6 t6Var) {
        wh.p.g(i6Var, "adProperties");
        wh.p.g(t1Var, "adUnitCommonData");
        wh.p.g(t6Var, "configs");
        return new l6(i6Var, z2, t1Var, t6Var);
    }

    public AdData a(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "providerSettings");
        AdData adDataCreateAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(b(networkSettings), b().a(), r(), new IronSourceBannerLayout(ContextProvider.getInstance().getApplicationContext(), new j1().b(b().h())));
        wh.p.f(adDataCreateAdDataForNetworkAdapter, "createAdDataForNetworkAd…ze(adProperties.adSize)))");
        return adDataCreateAdDataForNetworkAdapter;
    }

    public JSONObject b(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "providerSettings");
        JSONObject bannerSettings = networkSettings.getBannerSettings();
        wh.p.f(bannerSettings, "providerSettings.bannerSettings");
        return bannerSettings;
    }

    public String c() {
        return this.f449x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l6)) {
            return false;
        }
        l6 l6Var = (l6) obj;
        return wh.p.b(this.t, l6Var.t) && this.u == l6Var.u && wh.p.b(this.v, l6Var.v) && wh.p.b(this.w, l6Var.w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.t.hashCode() * 31;
        boolean z2 = this.u;
        ?? r1 = z2;
        if (z2) {
            r1 = 1;
        }
        return ((((iHashCode + r1) * 31) + this.v.hashCode()) * 31) + this.w.hashCode();
    }

    public String j() {
        return this.y;
    }

    public String toString() {
        return "BannerAdUnitData(adProperties=" + this.t + ", isPublisherLoad=" + this.u + ", adUnitCommonData=" + this.v + ", configs=" + this.w + ')';
    }

    public boolean u() {
        return this.u;
    }

    public final i6 w() {
        return this.t;
    }

    public final boolean x() {
        return this.u;
    }

    public final t1 y() {
        return this.v;
    }

    public final t6 z() {
        return this.w;
    }
}
