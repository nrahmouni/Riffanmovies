package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class vd implements xd {
    private final sd a;
    private final md b;
    private boolean c;

    public vd(sd sdVar, md mdVar, boolean z) {
        wh.p.g(sdVar, "strategy");
        wh.p.g(mdVar, "currentAdUnit");
        this.a = sdVar;
        this.b = mdVar;
        this.c = z;
    }

    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.a.a("show called while loading");
    }

    public void a(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.a.a("ad expired while loading");
    }

    public void a(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.a.a("show failed while loading");
    }

    public void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("ad info changed while loading");
    }

    public void b(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.a.a("show success while loading");
    }

    public void b(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.a.a(new td(this.a));
        if (this.c) {
            this.a.d().a(ironSourceError);
        }
    }

    public void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        if (!this.c) {
            this.a.a(new ud(this.a, this.b, null, false));
            return;
        }
        md mdVarA = this.a.b().a(false, this.a.c());
        this.a.a(new ud(this.a, this.b, mdVarA, true));
        this.a.d().a(levelPlayAdInfo);
        mdVarA.a(this.a);
    }

    public void loadAd() {
        if (this.c) {
            this.a.a("load called while loading");
        }
        this.c = true;
    }
}
