package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ce implements ee {
    private final yd a;
    private final md b;

    public ce(yd ydVar, md mdVar) {
        wh.p.g(ydVar, "strategy");
        wh.p.g(mdVar, ImpressionData.IMPRESSION_DATA_KEY_AD_UNIT);
        this.a = ydVar;
        this.b = mdVar;
    }

    @Override // com.ironsource.ee
    public void a() {
        yd ydVar = this.a;
        ydVar.a(new zd(ydVar, null, true));
        this.a.d().a();
    }

    @Override // com.ironsource.ee
    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.b.a(activity, this.a);
    }

    @Override // com.ironsource.ee
    public void a(IronSourceError ironSourceError) {
        this.a.a("load failed after ad unit is already loaded");
    }

    @Override // com.ironsource.ee
    public void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.d().onAdInfoChanged(levelPlayAdInfo);
    }

    @Override // com.ironsource.ee
    public void b() {
        this.a.d().b();
        md mdVarA = this.a.b().a(false, this.a.c());
        yd ydVar = this.a;
        ydVar.a(new be(ydVar, this.b, mdVarA));
        mdVarA.a(this.a);
    }

    @Override // com.ironsource.ee
    public void b(IronSourceError ironSourceError) {
        if (!za.a.a(ironSourceError)) {
            yd ydVar = this.a;
            ydVar.a(new zd(ydVar, null, false, 4, null));
        }
        this.a.d().b(ironSourceError);
    }

    @Override // com.ironsource.ee
    public void b(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("Ad unit is already loaded");
    }

    @Override // com.ironsource.ee
    public void loadAd() {
        yd ydVar = this.a;
        ydVar.a(new zd(ydVar, null, false, 4, null));
        this.a.loadAd();
    }
}
