package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class xb implements b2 {
    private final IronSource.AD_UNIT a;
    private final c2 b;
    private final List<b2> c;
    private final oi d;
    private final dm e;
    private final fv f;
    private final p4 g;
    private final m0 h;
    private final kv i;
    private final zo j;

    public xb(IronSource.AD_UNIT ad_unit, c2.b bVar, List<? extends b2> list, r7 r7Var) {
        wh.p.g(ad_unit, "adFormat");
        wh.p.g(bVar, "level");
        wh.p.g(list, "eventsInterfaces");
        this.a = ad_unit;
        c2 c2Var = new c2(ad_unit, bVar, this, r7Var);
        this.b = c2Var;
        this.c = jh.b0.D0(list);
        oi oiVar = c2Var.f;
        wh.p.f(oiVar, "wrapper.init");
        this.d = oiVar;
        dm dmVar = c2Var.g;
        wh.p.f(dmVar, "wrapper.load");
        this.e = dmVar;
        fv fvVar = c2Var.h;
        wh.p.f(fvVar, "wrapper.token");
        this.f = fvVar;
        p4 p4Var = c2Var.i;
        wh.p.f(p4Var, "wrapper.auction");
        this.g = p4Var;
        m0 m0Var = c2Var.j;
        wh.p.f(m0Var, "wrapper.adInteraction");
        this.h = m0Var;
        kv kvVar = c2Var.k;
        wh.p.f(kvVar, "wrapper.troubleshoot");
        this.i = kvVar;
        zo zoVar = c2Var.l;
        wh.p.f(zoVar, "wrapper.operational");
        this.j = zoVar;
    }

    public /* synthetic */ xb(IronSource.AD_UNIT ad_unit, c2.b bVar, List list, r7 r7Var, int i, wh.i iVar) {
        this(ad_unit, bVar, (i & 4) != 0 ? jh.s.h() : list, (i & 8) != 0 ? null : r7Var);
    }

    public final m0 a() {
        return this.h;
    }

    public Map<String, Object> a(z1 z1Var) {
        wh.p.g(z1Var, "event");
        HashMap map = new HashMap();
        Iterator<b2> it = this.c.iterator();
        while (it.hasNext()) {
            Map mapA = it.next().a(z1Var);
            wh.p.f(mapA, "it.getEventsAdditionalDataMap(event)");
            map.putAll(mapA);
        }
        return map;
    }

    public final void a(b2 b2Var) {
        wh.p.g(b2Var, "eventInterface");
        this.c.add(b2Var);
    }

    public final void a(boolean z) {
        dm dmVar;
        boolean z2 = true;
        if (z) {
            dmVar = this.e;
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.a == IronSource.AD_UNIT.BANNER) {
                this.e.a();
                return;
            } else {
                dmVar = this.e;
                z2 = false;
            }
        }
        dmVar.a(z2);
    }

    public final p4 b() {
        return this.g;
    }

    public final List<b2> c() {
        return this.c;
    }

    public final oi d() {
        return this.d;
    }

    public final dm e() {
        return this.e;
    }

    public final zo f() {
        return this.j;
    }

    public final fv g() {
        return this.f;
    }

    public final kv h() {
        return this.i;
    }
}
