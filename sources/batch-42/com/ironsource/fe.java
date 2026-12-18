package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class fe implements rd, md.b, md.a {
    private final m1 a;
    private final rd.a b;
    private final nd c;
    private final pd d;
    private final qd e;
    private md f;

    public fe(m1 m1Var, rd.a aVar, nd ndVar, pd pdVar, qd qdVar) {
        wh.p.g(m1Var, "adTools");
        wh.p.g(aVar, "config");
        wh.p.g(ndVar, "fullscreenAdUnitFactory");
        wh.p.g(pdVar, "fullscreenAdUnitListener");
        wh.p.g(qdVar, "listener");
        this.a = m1Var;
        this.b = aVar;
        this.c = ndVar;
        this.d = pdVar;
        this.e = qdVar;
    }

    public final m1 a() {
        return this.a;
    }

    @Override // com.ironsource.rd
    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        md mdVar = this.f;
        if (mdVar != null) {
            mdVar.a(activity, this);
        }
    }

    @Override // com.ironsource.md.b
    public void a(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.f = null;
        this.e.a();
    }

    @Override // com.ironsource.md.a
    public void a(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.e.b(ironSourceError);
    }

    @Override // com.ironsource.md.b
    public void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.onAdInfoChanged(levelPlayAdInfo);
    }

    public final rd.a b() {
        return this.b;
    }

    @Override // com.ironsource.md.a
    public void b(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.e.b();
    }

    @Override // com.ironsource.md.b
    public void b(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.e.a(ironSourceError);
    }

    @Override // com.ironsource.md.b
    public void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.a(levelPlayAdInfo);
    }

    @Override // com.ironsource.rd
    public void loadAd() {
        md mdVarA = this.c.a(true, this.d);
        mdVarA.a(this);
        this.f = mdVarA;
    }
}
