package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class n extends c {
    public boolean V;
    Set<String> W;
    boolean X;
    boolean Y;
    long Z;
    boolean aa;
    public String ab;
    public String ac;
    public long ad;
    public boolean ae;
    public long af;
    public BrandSafetyUtils.ScreenShotOrientation ag;
    public boolean ah;
    public h ai;
    public boolean aj;
    public ScheduledFuture<?> ak;
    public boolean al;
    public Activity am;
    boolean an;
    String ao;
    private int ap;

    public boolean E() {
        return this.an;
    }

    public void f(boolean z) {
        this.an = z;
    }

    int F() {
        return this.ap;
    }

    void G() {
        this.ap++;
    }

    void H() {
        this.ap = 0;
    }

    public n(String str, int i, Bundle bundle) {
        super(i, bundle, null, str, null, BrandSafetyUtils.ScreenShotOrientation.a, BrandSafetyUtils.AdType.a);
        this.V = false;
        this.X = true;
        this.Y = true;
        this.aa = false;
        this.ab = null;
        this.ac = null;
        this.ad = 0L;
        this.ae = false;
        this.af = 0L;
        this.ag = BrandSafetyUtils.ScreenShotOrientation.a;
        this.ah = false;
        this.ai = null;
        this.aj = false;
        this.ak = null;
        this.al = false;
        this.an = false;
        this.ap = 0;
        this.ao = null;
        this.W = new HashSet();
        if (str != null) {
            this.aj = CreativeInfoManager.a(str, AdNetworkConfiguration.z, false);
        }
    }

    public n(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        super(str, str2, str3, screenShotOrientation, str4, BrandSafetyUtils.AdType.a);
        this.V = false;
        this.X = true;
        this.Y = true;
        this.aa = false;
        this.ab = null;
        this.ac = null;
        this.ad = 0L;
        this.ae = false;
        this.af = 0L;
        this.ag = BrandSafetyUtils.ScreenShotOrientation.a;
        this.ah = false;
        this.ai = null;
        this.aj = false;
        this.ak = null;
        this.al = false;
        this.an = false;
        this.ap = 0;
        this.ao = null;
        this.q = str5;
    }

    public synchronized void I() {
        this.X = true;
    }

    @Override // com.safedk.android.analytics.brandsafety.c
    public String toString() {
        j jVarL = l();
        StringBuilder sb = new StringBuilder();
        sb.append("maxSdk: ").append(this.v != null ? this.v : ShapeEntity.ShapeArgs.DEFAULT_D).append(", hash: ").append((jVarL == null || jVarL.a == null) ? ShapeEntity.ShapeArgs.DEFAULT_D : jVarL.a).append(", orientation: ").append((jVarL == null || jVarL.f == null) ? ShapeEntity.ShapeArgs.DEFAULT_D : jVarL.f.name()).append(", activity address: ").append(this.B != null ? this.B : ShapeEntity.ShapeArgs.DEFAULT_D).append(", view address: ").append(this.K != null ? this.K : ShapeEntity.ShapeArgs.DEFAULT_D).append(", interstitial activity name: ").append(this.ac != null ? this.ac : ShapeEntity.ShapeArgs.DEFAULT_D).append(", eventId: ").append(this.L != null ? this.L : ShapeEntity.ShapeArgs.DEFAULT_D).append(", isAdFinished: ").append(this.U).append(", number of CIs: ").append(j().size());
        return sb.toString();
    }

    public boolean J() {
        return (this.am == null && (!this.aj || i() == null || i().f() == null)) ? false : true;
    }

    public View K() {
        if (this.am != null) {
            return this.am.getWindow().getDecorView().findViewById(R.id.content);
        }
        if (this.aj && i() != null) {
            return i().f();
        }
        return null;
    }

    public void a(String str, boolean z) {
        if (str != null) {
            if (this.ao == null) {
                this.ao = str;
            } else if (!z || !this.ao.contains(str)) {
                this.ao += "||" + str;
            }
        }
    }

    public void L() {
        e(this.ao);
    }
}
