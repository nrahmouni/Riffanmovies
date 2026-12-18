package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class wd implements xd, pd {
    private final sd a;
    private final md b;
    private md c;

    public wd(sd sdVar, md mdVar, md mdVar2) {
        wh.p.g(sdVar, "strategy");
        wh.p.g(mdVar, "currentAdUnit");
        this.a = sdVar;
        this.b = mdVar;
        this.c = mdVar2;
        mdVar.a(this);
    }

    private final xd a(IronSourceError ironSourceError) {
        if (za.a.a(ironSourceError)) {
            return new ud(this.a, this.b, this.c, true);
        }
        md mdVar = this.c;
        if (mdVar == null) {
            return new td(this.a);
        }
        return mdVar.e() != null ? new ud(this.a, mdVar, null, false, 8, null) : new vd(this.a, mdVar, false);
    }

    public static /* synthetic */ xd a(wd wdVar, IronSourceError ironSourceError, int i, Object obj) {
        if ((i & 1) != 0) {
            ironSourceError = null;
        }
        return wdVar.a(ironSourceError);
    }

    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.a.a("show called while showing");
    }

    public void a(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        if (mdVar == this.c) {
            this.c = null;
        } else {
            this.a.a("ad expired while current ad is showing");
        }
    }

    public void a(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        if (!wh.p.b(mdVar, this.b)) {
            this.a.a("progressive show failed while showing current ad");
            return;
        }
        this.a.a(a(ironSourceError));
        this.a.d().b(ironSourceError);
    }

    public void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        if (mdVar == this.b) {
            this.a.a("ad info changed while current ad is showing");
        }
    }

    @Override // com.ironsource.pd
    public void a(LevelPlayReward levelPlayReward) {
        wh.p.g(levelPlayReward, "reward");
        this.a.c().a(levelPlayReward);
    }

    public void b(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        if (wh.p.b(mdVar, this.b)) {
            this.a.d().b();
        } else {
            this.a.a("progressive show success while showing current ad");
        }
    }

    public void b(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        if (mdVar == this.c) {
            this.c = null;
        } else {
            this.a.a("load failed while current ad is showing");
        }
    }

    public void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        if (mdVar == this.b) {
            this.a.a("load success while current ad is showing");
        }
    }

    @Override // com.ironsource.i2
    public void c() {
        this.a.c().c();
    }

    public void loadAd() {
        this.a.a("load called while showing");
    }

    @Override // com.ironsource.pd
    public void onClosed() {
        this.a.a(a(this, null, 1, null));
        this.a.c().onClosed();
    }
}
