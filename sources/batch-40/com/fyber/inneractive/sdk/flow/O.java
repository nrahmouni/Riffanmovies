package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.W;
import com.fyber.inneractive.sdk.web.j0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class O extends w {
    public IAmraidWebViewController i;

    @Override // com.fyber.inneractive.sdk.flow.x
    public boolean isVideoAd() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final void a() {
        if (this.g != null && d()) {
            W w = this.g;
            w.y = true;
            w.D = false;
            w.b.h.remove(w);
            w.i = null;
            IAlog.a("destroy internalStoreWebpageController", new Object[0]);
            this.g = null;
        }
        IAmraidWebViewController iAmraidWebViewController = this.i;
        if (iAmraidWebViewController != null) {
            com.fyber.inneractive.sdk.measurement.tracker.f fVar = ((j0) iAmraidWebViewController).I;
            if (fVar != null) {
                fVar.a(false);
            }
            this.i.e();
            this.i = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean d() {
        com.fyber.inneractive.sdk.config.L l;
        UnitDisplayType unitDisplayType;
        com.fyber.inneractive.sdk.config.T t = this.d;
        if (t == null || (l = ((com.fyber.inneractive.sdk.config.S) t).c) == null || (unitDisplayType = l.b) == null) {
            return false;
        }
        return unitDisplayType.isFullscreenUnit();
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean f() {
        IAmraidWebViewController iAmraidWebViewController = this.i;
        return (iAmraidWebViewController == null || ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b == null) ? false : true;
    }

    public O(com.fyber.inneractive.sdk.config.T t, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(t, rVar);
    }
}
