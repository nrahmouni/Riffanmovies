package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zd implements ee {
    private final yd a;
    private final md b;
    private final boolean c;

    public zd(yd ydVar, md mdVar, boolean z) {
        wh.p.g(ydVar, "strategy");
        this.a = ydVar;
        this.b = mdVar;
        this.c = z;
    }

    public /* synthetic */ zd(yd ydVar, md mdVar, boolean z, int i, wh.i iVar) {
        this(ydVar, mdVar, (i & 4) != 0 ? false : z);
    }

    public void a() {
        this.a.a(this.c ? "ad expired on expired ad" : "ad expired before load called");
    }

    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.a.d().b(new IronSourceError(628, this.c ? "Show called on expired ad" : "Show called before load success"));
    }

    public void a(IronSourceError ironSourceError) {
        this.a.a(this.c ? "load failed on expired ad" : "load failed before load called");
    }

    public void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a(this.c ? "load with better ad on expired ad" : "load success with better ad before load success");
    }

    public void b() {
        this.a.a(this.c ? "show success on expired ad" : "show success before load called");
    }

    public void b(IronSourceError ironSourceError) {
        this.a.a(this.c ? "show failed on expired ad" : "show failed before load called");
    }

    public void b(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a(this.c ? "load success on expired ad" : "load success before load called");
    }

    public void loadAd() {
        md mdVarA = this.a.b().a(true, this.a.c());
        yd ydVar = this.a;
        ydVar.a(new de(ydVar, mdVarA));
        mdVarA.a(this.a);
    }
}
