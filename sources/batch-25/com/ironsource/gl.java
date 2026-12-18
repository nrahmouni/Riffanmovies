package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.sdk.mediation.R;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;
import java.util.UUID;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class gl implements v5 {
    public static final a n = new a(null);
    private final UUID a;
    private final String b;
    private final v6 c;
    private final LevelPlayBannerAdView.Config d;
    private final m1 e;
    private final ji f;
    private LevelPlayAdSize g;
    private LevelPlayBannerAdViewListener h;
    private String i;
    private u5 j;
    private Boolean k;
    private Placement l;
    private boolean m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final Pair<String, LevelPlayBannerAdView.Config> a(Context context, AttributeSet attributeSet) {
            wh.p.g(context, "context");
            String str = "";
            if (attributeSet == null) {
                return ih.i.a("", LevelPlayBannerAdView.Config.Companion.empty());
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LevelPlayBannerAdView);
            wh.p.f(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…le.LevelPlayBannerAdView)");
            try {
                LevelPlayBannerAdView.Config.Builder builder = new LevelPlayBannerAdView.Config.Builder();
                int i = R.styleable.LevelPlayBannerAdView_bidFloor;
                if (typedArrayObtainStyledAttributes.hasValue(i)) {
                    builder.setBidFloor(typedArrayObtainStyledAttributes.getFloat(i, -1.0f));
                }
                String string = typedArrayObtainStyledAttributes.getString(R.styleable.LevelPlayBannerAdView_adSize);
                if (string != null) {
                    builder.setAdSize(LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(string));
                }
                String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.LevelPlayBannerAdView_adUnitId);
                if (string2 != null) {
                    str = string2;
                }
                return ih.i.a(str, builder.build());
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public gl(UUID uuid, String str, v6 v6Var, LevelPlayBannerAdView.Config config, m1 m1Var) {
        wh.p.g(uuid, "adId");
        wh.p.g(str, "adUnitId");
        wh.p.g(v6Var, "bannerContainer");
        wh.p.g(config, "config");
        wh.p.g(m1Var, "adTools");
        this.a = uuid;
        this.b = str;
        this.c = v6Var;
        this.d = config;
        this.e = m1Var;
        this.f = qm.r.d().o();
        LevelPlayAdSize adSize = config.getAdSize();
        this.g = adSize == null ? LevelPlayAdSize.BANNER : adSize;
        String placementName = config.getPlacementName();
        this.i = placementName == null ? "" : placementName;
        m1Var.e().a(new n(IronSource.AD_UNIT.BANNER, uuid, str));
        Double bidFloor = config.getBidFloor();
        if (bidFloor != null) {
            m1Var.e().f().a(bidFloor.doubleValue());
        }
    }

    public /* synthetic */ gl(UUID uuid, String str, v6 v6Var, LevelPlayBannerAdView.Config config, m1 m1Var, int i, wh.i iVar) {
        this((i & 1) != 0 ? pf.a.a() : uuid, str, v6Var, config, (i & 16) != 0 ? new m1(IronSource.AD_UNIT.BANNER, c2.b.a) : m1Var);
    }

    private final u5 a() {
        Placement placement;
        this.l = this.e.a(this.i);
        Context context = this.c.getContext();
        if (context instanceof Activity) {
            ContextProvider.getInstance().updateActivity((Activity) context);
        }
        UUID uuid = this.a;
        String str = this.b;
        Placement placement2 = this.l;
        Placement placement3 = null;
        if (placement2 == null) {
            wh.p.y("bannerPlacement");
            placement = null;
        } else {
            placement = placement2;
        }
        i6 i6Var = new i6(uuid, str, placement, this.g, null, null, this.f.a(), this.d.getBidFloor(), 48, null);
        this.e.e().a(new a2(this.e, i6Var, null, 4, null));
        ISBannerSize iSBannerSizeA = this.e.a(i6Var.h());
        xb xbVarE = this.e.e();
        m1 m1Var = this.e;
        Placement placement4 = this.l;
        if (placement4 == null) {
            wh.p.y("bannerPlacement");
        } else {
            placement3 = placement4;
        }
        xbVarE.a(new x6(m1Var, iSBannerSizeA, placement3.getPlacementName()));
        return new u5(this, this.e, i6Var, this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(gl glVar) {
        wh.p.g(glVar, "this$0");
        if (!glVar.m) {
            IronLog.INTERNAL.warning(m1.a(glVar.e, "Banner not loaded", null, 2, null));
            return;
        }
        if (glVar.j == null) {
            IronLog.INTERNAL.warning(m1.a(glVar.e, "Banner already destroyed", null, 2, null));
            return;
        }
        zl.a(glVar.e, new yy(glVar), 0L, 2, null);
        u5 u5Var = glVar.j;
        if (u5Var != null) {
            u5Var.k();
        }
        glVar.j = null;
        glVar.k = null;
        glVar.h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(gl glVar, LevelPlayAdSize levelPlayAdSize) {
        wh.p.g(glVar, "this$0");
        wh.p.g(levelPlayAdSize, "$adSize");
        if (glVar.m) {
            return;
        }
        glVar.g = levelPlayAdSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(gl glVar, LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        wh.p.g(glVar, "this$0");
        glVar.h = levelPlayBannerAdViewListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(gl glVar, String str) {
        wh.p.g(glVar, "this$0");
        wh.p.g(str, "$placementName");
        if (glVar.m) {
            return;
        }
        glVar.i = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayAdError levelPlayAdError, gl glVar) {
        wh.p.g(levelPlayAdError, "$it");
        wh.p.g(glVar, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLoadFailed() error: " + levelPlayAdError);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = glVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoadFailed(levelPlayAdError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayAdInfo levelPlayAdInfo, gl glVar) {
        wh.p.g(levelPlayAdInfo, "$adInfo");
        wh.p.g(glVar, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdClicked() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = glVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdClicked(levelPlayAdInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayAdInfo levelPlayAdInfo, LevelPlayAdError levelPlayAdError, gl glVar) {
        wh.p.g(levelPlayAdInfo, "$adInfo");
        wh.p.g(levelPlayAdError, "$it");
        wh.p.g(glVar, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdDisplayFailed() adInfo " + levelPlayAdInfo + " error: " + levelPlayAdError);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = glVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayFailed(levelPlayAdInfo, levelPlayAdError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(boolean z, LevelPlayAdInfo levelPlayAdInfo, gl glVar) {
        wh.p.g(levelPlayAdInfo, "$adInfo");
        wh.p.g(glVar, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLoaded() isReload: " + z + " adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = glVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoaded(levelPlayAdInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(gl glVar) {
        wh.p.g(glVar, "this$0");
        glVar.c.removeAllViews();
        ViewParent parent = glVar.c.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(glVar.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(LevelPlayAdInfo levelPlayAdInfo, gl glVar) {
        wh.p.g(levelPlayAdInfo, "$adInfo");
        wh.p.g(glVar, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdDisplayed() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = glVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayed(levelPlayAdInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(gl glVar) {
        wh.p.g(glVar, "this$0");
        if (glVar.m) {
            IronLog.INTERNAL.warning(m1.a(glVar.e, "Banner load already called", null, 2, null));
            return;
        }
        glVar.m = true;
        if (glVar.h()) {
            u5 u5VarA = glVar.a();
            Boolean bool = glVar.k;
            if (bool != null) {
                if (bool.booleanValue()) {
                    u5VarA.q();
                } else {
                    u5VarA.p();
                }
            }
            u5VarA.l();
            glVar.j = u5VarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(LevelPlayAdInfo levelPlayAdInfo, gl glVar) {
        wh.p.g(levelPlayAdInfo, "$adInfo");
        wh.p.g(glVar, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLeftApplication() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = glVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLeftApplication(levelPlayAdInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(gl glVar) {
        wh.p.g(glVar, "this$0");
        glVar.e.e().f().b();
        u5 u5Var = glVar.j;
        if (u5Var != null) {
            u5Var.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(LevelPlayAdInfo levelPlayAdInfo, gl glVar) {
        wh.p.g(levelPlayAdInfo, "$adInfo");
        wh.p.g(glVar, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdScreenDismissed() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = glVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdCollapsed(levelPlayAdInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(gl glVar) {
        wh.p.g(glVar, "this$0");
        glVar.e.e().f().c();
        u5 u5Var = glVar.j;
        if (u5Var != null) {
            u5Var.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(LevelPlayAdInfo levelPlayAdInfo, gl glVar) {
        wh.p.g(levelPlayAdInfo, "$adInfo");
        wh.p.g(glVar, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdScreenPresented() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = glVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdExpanded(levelPlayAdInfo);
        }
    }

    private final boolean h() {
        LevelPlayAdError levelPlayAdError;
        if (this.b.length() == 0) {
            String string = this.a.toString();
            wh.p.f(string, "adId.toString()");
            levelPlayAdError = new LevelPlayAdError(string, this.b, 624, "Ad unit ID should be specified");
        } else {
            if (this.e.g()) {
                hl hlVarA = qm.r.d().t().a();
                if (hlVarA != null && hlVarA.a(this.b, LevelPlay.AdFormat.BANNER)) {
                    return true;
                }
                LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this.h;
                if (levelPlayBannerAdViewListener != null) {
                    String string2 = this.a.toString();
                    wh.p.f(string2, "adId.toString()");
                    levelPlayBannerAdViewListener.onAdLoadFailed(new LevelPlayAdError(string2, this.b, 626, "Invalid ad unit id"));
                }
                return false;
            }
            String string3 = this.a.toString();
            wh.p.f(string3, "adId.toString()");
            levelPlayAdError = new LevelPlayAdError(string3, this.b, 625, "load must be called after init success callback");
        }
        a(levelPlayAdError);
        return false;
    }

    public void a(LevelPlayAdError levelPlayAdError) {
        if (levelPlayAdError != null) {
            this.e.e(new zy(levelPlayAdError, this));
        }
    }

    public void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.e(new ty(levelPlayAdInfo, this));
    }

    public void a(LevelPlayAdInfo levelPlayAdInfo, LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        if (levelPlayAdError != null) {
            this.e.e(new wy(levelPlayAdInfo, levelPlayAdError, this));
        }
    }

    public void a(LevelPlayAdInfo levelPlayAdInfo, boolean z) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.e(new az(z, levelPlayAdInfo, this));
    }

    public final void a(LevelPlayAdSize levelPlayAdSize) {
        wh.p.g(levelPlayAdSize, "adSize");
        IronLog.API.info("LevelPlayBannerAdView.setBannerAdSize() adSize: " + levelPlayAdSize);
        this.e.d(new sy(this, levelPlayAdSize));
    }

    public final void a(LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        IronLog.API.info("LevelPlayBannerAdView.setBannerListener()");
        this.e.d(new ry(this, levelPlayBannerAdViewListener));
    }

    public final void a(String str) {
        wh.p.g(str, qs.f1);
        IronLog.API.info("LevelPlayBannerAdView.setPlacementName() placementName: " + str);
        this.e.d(new bz(this, str));
    }

    public final void b() {
        IronLog.API.info("LevelPlayBannerAdView.destroyBanner()");
        this.e.d(new xy(this));
    }

    public void b(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.e(new vy(levelPlayAdInfo, this));
    }

    public final UUID c() {
        return this.a;
    }

    public void c(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.e(new oy(levelPlayAdInfo, this));
    }

    public final LevelPlayAdSize d() {
        return this.g;
    }

    public void d(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.e(new my(levelPlayAdInfo, this));
    }

    public final String e() {
        return this.b;
    }

    public void e(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.e.e(new uy(levelPlayAdInfo, this));
    }

    public final LevelPlayBannerAdViewListener f() {
        return this.h;
    }

    public final String g() {
        return this.i;
    }

    public final void i() {
        IronLog.API.info("LevelPlayBannerAdView.loadAd()");
        this.e.d(new py(this));
    }

    public final void j() {
        ih.s sVar;
        IronLog.API.info("LevelPlayBannerAdView.pauseAutoRefresh()");
        if (this.j != null) {
            this.e.d(new qy(this));
            sVar = ih.s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            this.k = Boolean.FALSE;
        }
    }

    public final void k() {
        ih.s sVar;
        IronLog.API.info("LevelPlayBannerAdView.resumeAutoRefresh()");
        if (this.j != null) {
            this.e.d(new ny(this));
            sVar = ih.s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            this.k = Boolean.TRUE;
        }
    }
}
