package com.fyber.inneractive.sdk.renderers;

import android.view.View;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.Y;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.N;
import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.player.controller.F;
import com.fyber.inneractive.sdk.util.C;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p extends N implements F {
    public boolean w = false;

    public final boolean G() {
        return false;
    }

    public final int I() {
        return 0;
    }

    public final int J() {
        return 0;
    }

    public final long K() {
        return 0L;
    }

    public final boolean L() {
        return false;
    }

    public final long a(long j) {
        return 0L;
    }

    public final C a(String str, g0 g0Var, boolean z) {
        return new C(com.fyber.inneractive.sdk.util.F.FAILED, new Exception("No Companion clicked"));
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.external.g gVar) {
    }

    public final void a(boolean z) {
    }

    public final void a(boolean z, Orientation orientation) {
    }

    public final void c() {
    }

    public final void e() {
    }

    public final void i() {
    }

    public final void j() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void k() {
        this.w = true;
        x xVar = ((A) this).b;
        if (xVar != null) {
        }
        IAlog.a("%sunit controller is null!", IAlog.a(this));
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void m() {
    }

    public final void onCompleted() {
    }

    public final void onPlayerError() {
    }

    public final void onProgress(int i, int i2) {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void r() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final boolean t() {
        return false;
    }

    public final C a(g0 g0Var, com.fyber.inneractive.sdk.util.g gVar) {
        T t;
        L l;
        x xVar = ((A) this).b;
        if (xVar != null && (t = ((x) ((S) xVar)).d) != null && (l = ((com.fyber.inneractive.sdk.config.S) t).c) != null) {
            UnitDisplayType unitDisplayType = l.b;
            Y y = IAConfigManager.O.x;
            com.fyber.inneractive.sdk.cache.session.enums.c cVar = unitDisplayType == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO;
            com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.CLICK;
            com.fyber.inneractive.sdk.cache.session.e eVar = y.a;
            if (eVar != null) {
                com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar));
            }
        }
        throw null;
    }

    public final /* bridge */ /* synthetic */ boolean b(x xVar) {
        return false;
    }

    public final void destroy() {
        if (!this.w) {
            k();
        }
        ((A) this).b = null;
        super.destroy();
    }

    public final void h() {
        a(new WebViewRendererProcessHasGoneError());
    }

    public final void f() {
        IAlog.a("%snShownCloseButton", IAlog.a(this));
    }

    public final void a(String str, String str2) {
        IAlog.a(IAlog.a(this) + "full screen video ad renderer callback: onSuspiciousNoUserWebActionDetected", new Object[0]);
    }

    public final void a(View view, String str) {
        if (view == null || view.getContext() == null) {
            return;
        }
        InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(view.getContext(), str);
        a(c(view), Float.NaN, Float.NaN);
    }

    public final void a(View view) {
        a(c(view), Float.NaN, Float.NaN);
    }
}
