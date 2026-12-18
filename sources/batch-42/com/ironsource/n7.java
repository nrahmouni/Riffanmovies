package com.ironsource;

import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.o7;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class n7<Smash extends o7<?>> extends k7<Smash, AdapterAdRewardListener> implements t2 {
    public n7(t0 t0Var, tk tkVar, IronSourceSegment ironSourceSegment) {
        super(t0Var, tkVar, ironSourceSegment);
    }

    @Override // com.ironsource.t2
    public void a(o7<?> o7Var, Placement placement) {
        IronLog.INTERNAL.verbose(b(o7Var.k()));
        this.t.b(placement, o7Var.f());
    }
}
