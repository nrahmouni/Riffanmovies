package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class td implements xd {
    private final sd a;

    public td(sd sdVar) {
        wh.p.g(sdVar, "strategy");
        this.a = sdVar;
    }

    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.a.a("show called before load success");
    }

    public void a(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.a.a("ad expired before load called");
    }

    public void a(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.a.a("ad display failed before load called");
    }

    public void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("load success with better ad before load called");
    }

    public void b(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.a.a("ad display success before load called");
    }

    public void b(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.a.a("load failed before load called");
    }

    public void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("load success before load called");
    }

    public void loadAd() {
        md mdVarA = this.a.b().a(true, this.a.c());
        this.a.a(new vd(this.a, mdVarA, true));
        mdVarA.a(this.a);
    }
}
