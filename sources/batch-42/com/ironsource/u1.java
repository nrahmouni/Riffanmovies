package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class u1 {
    public static final a r = new a(null);
    public static final int s = -1;
    private final e1 a;
    private final boolean b;
    private final String c;
    private final List<NetworkSettings> d;
    private final tk e;
    private final n5 f;
    private int g;
    private final int h;
    private boolean i;
    private final int j;
    private final int k;
    private final m2 l;
    private final long m;
    private final boolean n;
    private final boolean o;
    private final boolean p;
    private boolean q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final <AdFormatConfig, AdUnitData> AdUnitData a(e1 e1Var, hl hlVar, vh.l<? super r8, ? extends AdFormatConfig> lVar, vh.p<? super t1, ? super AdFormatConfig, ? extends AdUnitData> pVar) {
            List listH;
            qs qsVarD;
            wh.p.g(e1Var, "adProperties");
            wh.p.g(lVar, "getAdFormatConfig");
            wh.p.g(pVar, "createAdUnitData");
            Object objInvoke = lVar.invoke((hlVar == null || (qsVarD = hlVar.d()) == null) ? null : qsVarD.c());
            if (objInvoke == null) {
                throw new IllegalStateException("Error getting " + e1Var.a() + " configurations");
            }
            if (hlVar == null || (listH = hlVar.d(e1Var.e(), e1Var.c())) == null) {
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
            return (AdUnitData) pVar.invoke(new t1(userIdForNetworks, arrayList, tkVarB), objInvoke);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u1(e1 e1Var, boolean z, String str, List<? extends NetworkSettings> list, tk tkVar, n5 n5Var, int i, int i2, boolean z2, int i3, int i4, m2 m2Var, long j, boolean z3, boolean z4, boolean z5, boolean z6) {
        wh.p.g(e1Var, "adProperties");
        wh.p.g(list, "providerList");
        wh.p.g(tkVar, "publisherDataHolder");
        wh.p.g(n5Var, "auctionSettings");
        wh.p.g(m2Var, "loadingData");
        this.a = e1Var;
        this.b = z;
        this.c = str;
        this.d = list;
        this.e = tkVar;
        this.f = n5Var;
        this.g = i;
        this.h = i2;
        this.i = z2;
        this.j = i3;
        this.k = i4;
        this.l = m2Var;
        this.m = j;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        this.q = z6;
    }

    public /* synthetic */ u1(e1 e1Var, boolean z, String str, List list, tk tkVar, n5 n5Var, int i, int i2, boolean z2, int i3, int i4, m2 m2Var, long j, boolean z3, boolean z4, boolean z5, boolean z6, int i5, wh.i iVar) {
        this(e1Var, z, str, list, tkVar, n5Var, i, i2, z2, i3, i4, m2Var, j, z3, z4, z5, (i5 & 65536) != 0 ? false : z6);
    }

    public final int a() {
        return this.k;
    }

    public AdData a(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "providerSettings");
        AdData adDataCreateAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(b(networkSettings), b().a(), this.c);
        wh.p.f(adDataCreateAdDataForNetworkAdapter, "createAdDataForNetworkAd…perties.adFormat, userId)");
        return adDataCreateAdDataForNetworkAdapter;
    }

    public final NetworkSettings a(String str) {
        Object next;
        wh.p.g(str, "instanceName");
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((NetworkSettings) next).getProviderInstanceName().equals(str)) {
                return (NetworkSettings) next;
            }
        }
        next = null;
        return (NetworkSettings) next;
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void a(boolean z) {
        this.i = z;
    }

    public e1 b() {
        return this.a;
    }

    public abstract JSONObject b(NetworkSettings networkSettings);

    public final void b(boolean z) {
        this.q = z;
    }

    public abstract String c();

    public final boolean d() {
        return this.i;
    }

    public final n5 e() {
        return this.f;
    }

    public final long f() {
        return this.m;
    }

    public final int g() {
        return this.j;
    }

    public final int h() {
        return this.h;
    }

    public final m2 i() {
        return this.l;
    }

    public abstract String j();

    public final int k() {
        return this.g;
    }

    public final String l() {
        String placementName;
        Placement placementF = b().f();
        return (placementF == null || (placementName = placementF.getPlacementName()) == null) ? VersionInfo.MAVEN_GROUP : placementName;
    }

    public final List<NetworkSettings> m() {
        return this.d;
    }

    public final boolean n() {
        return this.n;
    }

    public final tk o() {
        return this.e;
    }

    public final boolean p() {
        return this.p;
    }

    public final boolean q() {
        return this.q;
    }

    public final String r() {
        return this.c;
    }

    public final boolean s() {
        return this.o;
    }

    public final boolean t() {
        return this.f.g() > 0;
    }

    public boolean u() {
        return this.b;
    }

    public final String v() {
        String str = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", com.ironsource.mediationsdk.d.x, Integer.valueOf(this.g), com.ironsource.mediationsdk.d.y, Boolean.valueOf(this.i), com.ironsource.mediationsdk.d.z, Boolean.valueOf(this.q));
        wh.p.f(str, "format(\n          Locale…     showPriorityEnabled)");
        return str;
    }
}
