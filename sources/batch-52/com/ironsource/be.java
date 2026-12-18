package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class be implements ee {
    private final yd a;
    private final md b;
    private final md c;

    public be(yd ydVar, md mdVar, md mdVar2) {
        wh.p.g(ydVar, "strategy");
        wh.p.g(mdVar, "currentAdUnit");
        wh.p.g(mdVar2, "progressiveAdUnit");
        this.a = ydVar;
        this.b = mdVar;
        this.c = mdVar2;
    }

    @Override // com.ironsource.ee
    public void a() {
        this.a.a("ad expired before progressive load success");
    }

    @Override // com.ironsource.ee
    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.a.d().b(new IronSourceError(631, "Show called while progressive loading another ad"));
    }

    @Override // com.ironsource.ee
    public void a(IronSourceError ironSourceError) {
        yd ydVar = this.a;
        ydVar.a(new zd(ydVar, this.b, false, 4, null));
    }

    @Override // com.ironsource.ee
    public void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("load success with better ad before progressive load success");
    }

    @Override // com.ironsource.ee
    public void b() {
        this.a.a("show success before progressive load success");
    }

    @Override // com.ironsource.ee
    public void b(IronSourceError ironSourceError) {
        this.a.a("show failed before progressive load success");
    }

    @Override // com.ironsource.ee
    public void b(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        yd ydVar = this.a;
        ydVar.a(new ae(ydVar, this.b, this.c, levelPlayAdInfo));
    }

    @Override // com.ironsource.ee
    public void loadAd() {
        yd ydVar = this.a;
        ydVar.a(new de(ydVar, this.c));
    }
}
