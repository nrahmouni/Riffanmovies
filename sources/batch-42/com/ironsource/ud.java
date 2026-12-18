package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ud implements xd {
    private final sd a;
    private final md b;
    private md c;
    private boolean d;

    public ud(sd sdVar, md mdVar, md mdVar2, boolean z) {
        wh.p.g(sdVar, "strategy");
        wh.p.g(mdVar, "currentAdUnit");
        this.a = sdVar;
        this.b = mdVar;
        this.c = mdVar2;
        this.d = z;
    }

    public /* synthetic */ ud(sd sdVar, md mdVar, md mdVar2, boolean z, int i, wh.i iVar) {
        this(sdVar, mdVar, mdVar2, (i & 8) != 0 ? false : z);
    }

    private final void a() {
        xd vdVar;
        md mdVar = this.c;
        if (mdVar == null) {
            sd sdVar = this.a;
            sdVar.a(new td(sdVar));
        } else {
            if (mdVar.e() != null) {
                sd sdVar2 = this.a;
                md mdVar2 = this.c;
                wh.p.d(mdVar2);
                vdVar = new ud(sdVar2, mdVar2, null, false, 8, null);
            } else {
                sd sdVar3 = this.a;
                md mdVar3 = this.c;
                wh.p.d(mdVar3);
                vdVar = new vd(sdVar3, mdVar3, false);
            }
            this.a.a(vdVar);
        }
        this.a.d().a();
    }

    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.a.a(new wd(this.a, this.b, this.c));
        this.b.a(activity, this.a);
    }

    public void a(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        if (wh.p.b(mdVar, this.c)) {
            this.c = null;
        } else if (wh.p.b(mdVar, this.b)) {
            a();
        }
    }

    public void a(md mdVar, IronSourceError ironSourceError) {
        sd sdVar;
        String str;
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        if (wh.p.b(mdVar, this.b)) {
            sdVar = this.a;
            str = "show failed when loaded";
        } else {
            sdVar = this.a;
            str = "progressive show failed while current ad is loaded";
        }
        sdVar.a(str);
    }

    public void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        if (wh.p.b(mdVar, this.b)) {
            this.a.d().onAdInfoChanged(levelPlayAdInfo);
        }
    }

    public void b(md mdVar) {
        sd sdVar;
        String str;
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        if (wh.p.b(mdVar, this.b)) {
            sdVar = this.a;
            str = "show success when loaded";
        } else {
            sdVar = this.a;
            str = "progressive show success while current ad is loaded";
        }
        sdVar.a(str);
    }

    public void b(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        if (wh.p.b(mdVar, this.c)) {
            this.c = null;
        } else {
            this.a.a("load failed after current ad is loaded");
        }
    }

    public void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        if (wh.p.b(this.b, mdVar)) {
            this.a.a("load success after current ad is loaded");
        }
    }

    public void loadAd() {
        ih.s sVar;
        sd sdVar;
        String str;
        if (this.d) {
            sdVar = this.a;
            str = "load called while current ad is loaded";
        } else {
            this.d = true;
            LevelPlayAdInfo levelPlayAdInfoE = this.b.e();
            if (levelPlayAdInfoE != null) {
                this.a.d().a(levelPlayAdInfoE);
                sVar = ih.s.a;
            } else {
                sVar = null;
            }
            if (sVar != null) {
                if (this.c == null) {
                    md mdVarA = this.a.b().a(false, this.a.c());
                    this.c = mdVarA;
                    mdVarA.a(this.a);
                    return;
                }
                return;
            }
            sdVar = this.a;
            str = "current ad is loaded without ad info";
        }
        sdVar.a(str);
    }
}
