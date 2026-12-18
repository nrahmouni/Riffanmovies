package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ad extends m implements pd, qd {
    private final cd b;
    private final e1 c;
    private final rd d;

    public ad(cd cdVar, m1 m1Var, e1 e1Var, rd.b bVar, nd ndVar) {
        wh.p.g(cdVar, "listener");
        wh.p.g(m1Var, "adTools");
        wh.p.g(e1Var, "adProperties");
        wh.p.g(bVar, "adUnitStrategyFactory");
        wh.p.g(ndVar, "fullscreenAdUnitFactory");
        this.b = cdVar;
        this.c = e1Var;
        this.d = bVar.a(m1Var, m1Var.b(e1Var.e(), e1Var.c()), ndVar, this, this);
    }

    public /* synthetic */ ad(cd cdVar, m1 m1Var, e1 e1Var, rd.b bVar, nd ndVar, int i, wh.i iVar) {
        this(cdVar, m1Var, e1Var, (i & 8) != 0 ? new rd.b() : bVar, ndVar);
    }

    public void a() {
        this.b.a();
    }

    public final void a(Activity activity, Placement placement) {
        wh.p.g(activity, "activity");
        this.c.a(placement);
        this.d.a(activity);
    }

    public void a(IronSourceError ironSourceError) {
        cd cdVar = this.b;
        String string = this.c.b().toString();
        wh.p.f(string, "adProperties.adId.toString()");
        cdVar.onAdLoadFailed(new LevelPlayAdError(ironSourceError, string, this.c.c()));
    }

    public void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.b.onAdLoaded(levelPlayAdInfo);
    }

    public void a(LevelPlayReward levelPlayReward) {
        wh.p.g(levelPlayReward, "reward");
        this.b.a(levelPlayReward);
    }

    public void b() {
        this.b.b();
    }

    public void b(IronSourceError ironSourceError) {
        cd cdVar = this.b;
        String string = this.c.b().toString();
        wh.p.f(string, "adProperties.adId.toString()");
        cdVar.a(new LevelPlayAdError(ironSourceError, string, this.c.c()));
    }

    public void c() {
        this.b.onAdClicked();
    }

    public final void i() {
        this.d.loadAd();
    }

    public void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.b.onAdInfoChanged(levelPlayAdInfo);
    }

    public void onClosed() {
        this.b.onAdClosed();
    }
}
