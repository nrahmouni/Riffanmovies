package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r implements cf, cf.a {
    private final Map<IronSource.AD_UNIT, AtomicBoolean> a = kotlin.collections.a.k(new Pair[]{ih.i.a(IronSource.AD_UNIT.REWARDED_VIDEO, new AtomicBoolean(false)), ih.i.a(IronSource.AD_UNIT.INTERSTITIAL, new AtomicBoolean(false)), ih.i.a(IronSource.AD_UNIT.BANNER, new AtomicBoolean(false))});

    public void a(IronSource.AD_UNIT ad_unit, boolean z) {
        wh.p.g(ad_unit, "adFormat");
        AtomicBoolean atomicBoolean = this.a.get(ad_unit);
        if (atomicBoolean != null) {
            atomicBoolean.set(z);
        }
    }

    public boolean a(IronSource.AD_UNIT ad_unit) {
        wh.p.g(ad_unit, "adFormat");
        AtomicBoolean atomicBoolean = this.a.get(ad_unit);
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        return false;
    }
}
