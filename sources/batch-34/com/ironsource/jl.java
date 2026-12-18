package com.ironsource;

import android.app.Activity;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.UUID;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class jl implements cd {
    public static final a n = new a(null);
    public static final String o = "Fullscreen Ad Internal";
    private final LevelPlay.AdFormat a;
    private final String b;
    private final b c;
    private final m1 d;
    private final bd e;
    private final v1 f;
    private final bg g;
    private final p9 h;
    private final ih.h i;
    private kl j;
    private final UUID k;
    private ld l;
    private fb m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final boolean a(String str, LevelPlay.AdFormat adFormat) {
            wh.p.g(str, "placementName");
            wh.p.g(adFormat, "adFormat");
            m1 m1VarA = m1.a.a(com.unity3d.mediation.a.a(adFormat), c2.b.a);
            if (!m1VarA.g()) {
                m1VarA.e().a().a(str, "SDK is not initialized", false);
                return false;
            }
            k8 k8VarA = qm.r.d().y().a(str, adFormat);
            boolean zD = k8VarA.d();
            m1VarA.e().a().a(str, k8VarA.e(), zD);
            return zD;
        }
    }

    public interface b {
        Double getBidFloor();
    }

    public static final class c {
        private final m1 a;
        private final bd b;
        private final bg c;
        private final p9 d;
        private final pf e;
        private final b f;

        public c(m1 m1Var, bd bdVar, bg bgVar, p9 p9Var, pf pfVar, b bVar) {
            wh.p.g(m1Var, "adTools");
            wh.p.g(bdVar, "adControllerFactory");
            wh.p.g(bgVar, IronSourceConstants.EVENTS_PROVIDER);
            wh.p.g(p9Var, "currentTimeProvider");
            wh.p.g(pfVar, "idFactory");
            wh.p.g(bVar, "config");
            this.a = m1Var;
            this.b = bdVar;
            this.c = bgVar;
            this.d = p9Var;
            this.e = pfVar;
            this.f = bVar;
        }

        public final bd a() {
            return this.b;
        }

        public final m1 b() {
            return this.a;
        }

        public final b c() {
            return this.f;
        }

        public final p9 d() {
            return this.d;
        }

        public final pf e() {
            return this.e;
        }

        public final bg f() {
            return this.c;
        }
    }

    public static final class d extends Lambda implements vh.a<ad> {
        public d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final ad invoke() {
            return jl.this.c();
        }
    }

    public static final class e implements nd {
        public final /* synthetic */ e1 b;

        public e(e1 e1Var) {
            this.b = e1Var;
        }

        public md a(boolean z, pd pdVar) {
            wh.p.g(pdVar, "listener");
            u1 u1VarA = jl.this.h().a(z, this.b);
            return new md(qm.r.c(), new u2(jl.this.g(), u1VarA, c2.b.a), u1VarA, pdVar, null, null, null, null, 240, null);
        }
    }

    public jl(LevelPlay.AdFormat adFormat, String str, b bVar, m1 m1Var, bd bdVar, v1 v1Var, bg bgVar, p9 p9Var, pf pfVar) {
        wh.p.g(adFormat, "adFormat");
        wh.p.g(str, "adUnitId");
        wh.p.g(bVar, "config");
        wh.p.g(m1Var, "adTools");
        wh.p.g(bdVar, "fullscreenAdControllerFactory");
        wh.p.g(v1Var, "adUnitDataFactory");
        wh.p.g(bgVar, "mediationServicesProvider");
        wh.p.g(p9Var, "currentTimeProvider");
        wh.p.g(pfVar, "idFactory");
        this.a = adFormat;
        this.b = str;
        this.c = bVar;
        this.d = m1Var;
        this.e = bdVar;
        this.f = v1Var;
        this.g = bgVar;
        this.h = p9Var;
        this.i = kotlin.b.b(new d());
        UUID uuidA = pfVar.a();
        this.k = uuidA;
        this.l = new dd(this, null, 2, null);
        m1Var.e().a(new n(com.unity3d.mediation.a.a(adFormat), uuidA, str));
        q();
    }

    public /* synthetic */ jl(LevelPlay.AdFormat adFormat, String str, b bVar, m1 m1Var, bd bdVar, v1 v1Var, bg bgVar, p9 p9Var, pf pfVar, int i, wh.i iVar) {
        this(adFormat, str, bVar, m1Var, bdVar, v1Var, (i & 64) != 0 ? qm.r.d() : bgVar, p9Var, pfVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Activity activity, jl jlVar, String str) {
        wh.p.g(activity, "$activity");
        wh.p.g(jlVar, "this$0");
        ContextProvider.getInstance().updateActivity(activity);
        jlVar.d.e().h().d();
        jlVar.l.a(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jl jlVar, long j) {
        wh.p.g(jlVar, "this$0");
        jlVar.d.e().f().a(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jl jlVar, long j, LevelPlayAdError levelPlayAdError) {
        String errorMessage;
        wh.p.g(jlVar, "this$0");
        zo zoVarF = jlVar.d.e().f();
        int errorCode = levelPlayAdError != null ? levelPlayAdError.getErrorCode() : 0;
        if (levelPlayAdError == null || (errorMessage = levelPlayAdError.getErrorMessage()) == null) {
            errorMessage = RootConfig.DEFAULT_URL;
        }
        zoVarF.a(j, errorCode, errorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jl jlVar, LevelPlayAdError levelPlayAdError) {
        wh.p.g(jlVar, "this$0");
        wh.p.g(levelPlayAdError, "$error");
        jlVar.d.e().h().a(levelPlayAdError);
    }

    public static /* synthetic */ void a(jl jlVar, LevelPlayAdError levelPlayAdError, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        jlVar.a(levelPlayAdError, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jl jlVar, LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(jlVar, "this$0");
        wh.p.g(levelPlayAdError, "$error");
        wh.p.g(levelPlayAdInfo, "$adInfo");
        kl klVar = jlVar.j;
        if (klVar != null) {
            klVar.onAdDisplayFailed(levelPlayAdError, levelPlayAdInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jl jlVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(jlVar, "this$0");
        wh.p.g(levelPlayAdInfo, "$adInfo");
        kl klVar = jlVar.j;
        if (klVar != null) {
            klVar.onAdLoaded(levelPlayAdInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jl jlVar, LevelPlayReward levelPlayReward) {
        wh.p.g(jlVar, "this$0");
        wh.p.g(levelPlayReward, "$reward");
        kl klVar = jlVar.j;
        if (klVar != null) {
            klVar.onAdRewarded(levelPlayReward, jlVar.l.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayAdError levelPlayAdError, jl jlVar) {
        kl klVar;
        wh.p.g(jlVar, "this$0");
        if (levelPlayAdError == null || (klVar = jlVar.j) == null) {
            return;
        }
        klVar.onAdLoadFailed(levelPlayAdError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(jl jlVar) {
        wh.p.g(jlVar, "this$0");
        jlVar.d.e().f().a();
        jlVar.l.loadAd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(jl jlVar, LevelPlayAdError levelPlayAdError) {
        wh.p.g(jlVar, "this$0");
        wh.p.g(levelPlayAdError, "$error");
        jlVar.l.a(levelPlayAdError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(jl jlVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(jlVar, "this$0");
        wh.p.g(levelPlayAdInfo, "$adInfo");
        jlVar.l.onAdInfoChanged(levelPlayAdInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ad c() {
        e1 e1Var = new e1(com.unity3d.mediation.a.a(this.a), this.k, this.b, null, this.g.o().a(), this.c.getBidFloor(), 8, null);
        e eVar = new e(e1Var);
        xb xbVarE = this.d.e();
        m1 m1Var = this.d;
        xbVarE.a(new a2(m1Var, e1Var, m1Var.b(this.a, this.b).b().b()));
        return this.e.a(this, this.d, e1Var, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(jl jlVar) {
        wh.p.g(jlVar, "this$0");
        jlVar.l.onAdClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(jl jlVar, LevelPlayAdError levelPlayAdError) {
        wh.p.g(jlVar, "this$0");
        wh.p.g(levelPlayAdError, "$error");
        jlVar.l.onAdLoadFailed(levelPlayAdError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(jl jlVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(jlVar, "this$0");
        wh.p.g(levelPlayAdInfo, "$adInfo");
        jlVar.l.onAdLoaded(levelPlayAdInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(jl jlVar) {
        wh.p.g(jlVar, "this$0");
        jlVar.l.onAdClosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(jl jlVar) {
        wh.p.g(jlVar, "this$0");
        jlVar.l.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(jl jlVar) {
        wh.p.g(jlVar, "this$0");
        jlVar.l.a();
    }

    private final void q() {
        Double bidFloor = this.c.getBidFloor();
        if (bidFloor != null) {
            this.d.e().f().a(bidFloor.doubleValue());
        }
    }

    public void a() {
        this.d.d(new pz(this));
    }

    public final void a(Activity activity, String str) {
        wh.p.g(activity, "activity");
        this.d.d(new mz(activity, this, str));
    }

    public final void a(dd.a aVar) {
        wh.p.g(aVar, "status");
        this.l = new dd(this, aVar);
    }

    public final void a(kl klVar) {
        this.j = klVar;
    }

    public final void a(ld ldVar) {
        wh.p.g(ldVar, a9.h.P);
        this.l = ldVar;
    }

    public void a(final LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.d.d(new Runnable() { // from class: com.ironsource.xz
            @Override // java.lang.Runnable
            public final void run() {
                jl.b(this.a, levelPlayAdError);
            }
        });
    }

    public final void a(final LevelPlayAdError levelPlayAdError, final long j) {
        IronLog.INTERNAL.verbose(m1.a(this.d, "onAdLoadFailed error: " + levelPlayAdError, null, 2, null));
        this.d.d(new Runnable() { // from class: com.ironsource.yz
            @Override // java.lang.Runnable
            public final void run() {
                jl.a(this.a, j, levelPlayAdError);
            }
        });
        this.d.e(new Runnable() { // from class: com.ironsource.zz
            @Override // java.lang.Runnable
            public final void run() {
                jl.a(levelPlayAdError, this);
            }
        });
    }

    public final void a(LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdError, "error");
        wh.p.g(levelPlayAdInfo, "adInfo");
        IronLog.INTERNAL.verbose(m1.a(this.d, "onAdDisplayFailed error: " + levelPlayAdError + ", adInfo: " + levelPlayAdInfo, null, 2, null));
        this.d.d(new kz(this, levelPlayAdError));
        this.d.e(new sz(this, levelPlayAdError, levelPlayAdInfo));
    }

    public final void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        IronLog.INTERNAL.verbose(m1.a(this.d, "onAdLoaded adInfo: " + levelPlayAdInfo, null, 2, null));
        this.d.d(new a00(this, fb.a(this.m)));
        this.d.e(new lz(this, levelPlayAdInfo));
    }

    public void a(LevelPlayReward levelPlayReward) {
        wh.p.g(levelPlayReward, "reward");
        IronLog.INTERNAL.verbose(m1.a(this.d, "onAdRewarded adInfo: " + this.l.c() + " reward: " + levelPlayReward, null, 2, null));
        this.d.e(new oz(this, levelPlayReward));
    }

    public final void a(String str) {
        wh.p.g(str, "message");
        this.d.e().h().f("Fullscreen Ad Internal - " + str);
    }

    public void b() {
        this.d.d(new vz(this));
    }

    public final ad d() {
        return (ad) this.i.getValue();
    }

    public final LevelPlay.AdFormat e() {
        return this.a;
    }

    public final UUID f() {
        return this.k;
    }

    public final m1 g() {
        return this.d;
    }

    public final v1 h() {
        return this.f;
    }

    public final String i() {
        return this.b;
    }

    public final b j() {
        return this.c;
    }

    public final p9 k() {
        return this.h;
    }

    public final kl l() {
        return this.j;
    }

    public final bg m() {
        return this.g;
    }

    public final boolean n() {
        h1 h1VarD = this.l.d();
        this.d.e().e().a(Boolean.valueOf(h1VarD.a()), h1VarD instanceof h1.a ? ((h1.a) h1VarD).c() : null);
        return h1VarD.a();
    }

    public final void o() {
        this.m = new fb();
        this.d.d(new qz(this));
    }

    public void onAdClicked() {
        this.d.d(new Runnable() { // from class: com.ironsource.wz
            @Override // java.lang.Runnable
            public final void run() {
                jl.c(this.a);
            }
        });
    }

    public void onAdClosed() {
        this.d.d(new rz(this));
    }

    public void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.d.d(new nz(this, levelPlayAdInfo));
    }

    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.d.d(new tz(this, levelPlayAdError));
    }

    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.d.d(new uz(this, levelPlayAdInfo));
    }

    public final void p() {
        a(new id(this, this.h));
        d().i();
    }
}
