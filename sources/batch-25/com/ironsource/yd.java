package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class yd implements rd, md.b, md.a {
    public static final a f = new a(null);
    public static final String g = "Fullscreen ProgressiveOnShown Strategy";
    private final m1 a;
    private final nd b;
    private final pd c;
    private final qd d;
    private ee e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public yd(m1 m1Var, nd ndVar, pd pdVar, qd qdVar) {
        wh.p.g(m1Var, "adTools");
        wh.p.g(ndVar, "factory");
        wh.p.g(pdVar, "fullscreenAdUnitListener");
        wh.p.g(qdVar, "listener");
        this.a = m1Var;
        this.b = ndVar;
        this.c = pdVar;
        this.d = qdVar;
        this.e = new zd(this, null, false, 4, null);
    }

    public final m1 a() {
        return this.a;
    }

    public void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.e.a(activity);
    }

    public final void a(ee eeVar) {
        wh.p.g(eeVar, "state");
        this.e = eeVar;
    }

    public void a(md mdVar) {
        wh.p.g(mdVar, "adUnit");
        this.e.a();
    }

    public void a(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, "adUnit");
        this.e.b(ironSourceError);
    }

    public void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, "adUnit");
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.a(levelPlayAdInfo);
    }

    public final void a(String str) {
        wh.p.g(str, "message");
        this.a.e().h().f("Fullscreen ProgressiveOnShown Strategy - " + str);
    }

    public final nd b() {
        return this.b;
    }

    public void b(md mdVar) {
        wh.p.g(mdVar, "adUnit");
        this.e.b();
    }

    public void b(md mdVar, IronSourceError ironSourceError) {
        wh.p.g(mdVar, "adUnit");
        this.e.a(ironSourceError);
    }

    public void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(mdVar, "adUnit");
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.b(levelPlayAdInfo);
    }

    public final pd c() {
        return this.c;
    }

    public final qd d() {
        return this.d;
    }

    public void loadAd() {
        this.e.loadAd();
    }
}
