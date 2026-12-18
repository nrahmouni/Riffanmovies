package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ae implements ee {
    private final yd a;
    private final md b;
    private final md c;
    private LevelPlayAdInfo d;

    public ae(yd ydVar, md mdVar, md mdVar2, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(ydVar, "strategy");
        wh.p.g(mdVar, "currentAdUnit");
        wh.p.g(mdVar2, "progressiveAdUnit");
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a = ydVar;
        this.b = mdVar;
        this.c = mdVar2;
        this.d = levelPlayAdInfo;
    }

    @Override // com.ironsource.ee
    public void a() {
        yd ydVar = this.a;
        ydVar.a(new zd(ydVar, this.b, true));
    }

    @Override // com.ironsource.ee
    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.a.d().b(new IronSourceError(628, "Show called before load success"));
    }

    @Override // com.ironsource.ee
    public void a(IronSourceError ironSourceError) {
        this.a.a("load failed on progressive ad unit that already loaded");
    }

    @Override // com.ironsource.ee
    public void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.d = levelPlayAdInfo;
    }

    @Override // com.ironsource.ee
    public void b() {
        this.a.a("show success on progressive ad unit that already loaded");
    }

    @Override // com.ironsource.ee
    public void b(IronSourceError ironSourceError) {
        this.a.a("show failed on progressive ad unit that already loaded");
    }

    @Override // com.ironsource.ee
    public void b(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("load success on progressive ad unit is already loaded");
    }

    @Override // com.ironsource.ee
    public void loadAd() {
        this.a.d().a(this.d);
        yd ydVar = this.a;
        ydVar.a(new ce(ydVar, this.c));
    }
}
