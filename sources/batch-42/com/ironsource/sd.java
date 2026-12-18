package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class sd implements rd, md.b, md.a {
    public static final a f = new a(null);
    public static final String g = "Fullscreen ProgressiveOnLoaded Strategy";
    private final m1 a;
    private final nd b;
    private final pd c;
    private final qd d;
    private xd e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public sd(m1 m1Var, nd ndVar, pd pdVar, qd qdVar) {
        wh.p.g(m1Var, "adTools");
        wh.p.g(ndVar, "factory");
        wh.p.g(pdVar, "fullscreenAdUnitListener");
        wh.p.g(qdVar, "listener");
        this.a = m1Var;
        this.b = ndVar;
        this.c = pdVar;
        this.d = qdVar;
        this.e = new td(this);
    }

    public final m1 a() {
        return this.a;
    }

    @Override // com.ironsource.rd
    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.e.a(activity);
    }

    @Override // com.ironsource.md.b
    public void a(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.e.a(mdVar);
    }

    @Override // com.ironsource.md.a
    public void a(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.e.a(mdVar, ironSourceError);
    }

    @Override // com.ironsource.md.b
    public void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.a(mdVar, levelPlayAdInfo);
    }

    public final void a(xd xdVar) {
        wh.p.g(xdVar, "state");
        this.e = xdVar;
    }

    public final void a(String str) {
        wh.p.g(str, "message");
        this.a.e().h().f("Fullscreen ProgressiveOnLoaded Strategy - " + str);
    }

    public final nd b() {
        return this.b;
    }

    @Override // com.ironsource.md.a
    public void b(md mdVar) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.e.b(mdVar);
    }

    @Override // com.ironsource.md.b
    public void b(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        this.e.b(mdVar, ironSourceError);
    }

    @Override // com.ironsource.md.b
    public void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, com.ironsource.mediationsdk.d.w);
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.b(mdVar, levelPlayAdInfo);
    }

    public final pd c() {
        return this.c;
    }

    public final qd d() {
        return this.d;
    }

    @Override // com.ironsource.rd
    public void loadAd() {
        this.e.loadAd();
    }
}
