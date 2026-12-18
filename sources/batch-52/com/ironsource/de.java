package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class de implements ee {
    private final yd a;
    private final md b;

    public de(yd ydVar, md mdVar) {
        wh.p.g(ydVar, "strategy");
        wh.p.g(mdVar, ImpressionData.IMPRESSION_DATA_KEY_AD_UNIT);
        this.a = ydVar;
        this.b = mdVar;
    }

    @Override // com.ironsource.ee
    public void a() {
        this.a.a("ad expired while loading");
    }

    @Override // com.ironsource.ee
    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.a.d().b(new IronSourceError(628, "Show called before load success"));
    }

    @Override // com.ironsource.ee
    public void a(IronSourceError ironSourceError) {
        yd ydVar = this.a;
        ydVar.a(new zd(ydVar, this.b, false, 4, null));
        this.a.d().a(ironSourceError);
    }

    @Override // com.ironsource.ee
    public void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("load success with better ad while loading");
    }

    @Override // com.ironsource.ee
    public void b() {
        this.a.a("show success while loading");
    }

    @Override // com.ironsource.ee
    public void b(IronSourceError ironSourceError) {
        this.a.a("show failed while loading");
    }

    @Override // com.ironsource.ee
    public void b(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        yd ydVar = this.a;
        ydVar.a(new ce(ydVar, this.b));
        this.a.d().a(levelPlayAdInfo);
    }

    @Override // com.ironsource.ee
    public void loadAd() {
        this.a.d().a(new IronSourceError(627, "Load called before load success"));
    }
}
