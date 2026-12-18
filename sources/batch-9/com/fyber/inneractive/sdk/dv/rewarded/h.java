package com.fyber.inneractive.sdk.dv.rewarded;

import android.app.Activity;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.G;
import com.fyber.inneractive.sdk.flow.N;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends N implements com.fyber.inneractive.sdk.dv.interstitial.a {
    public com.fyber.inneractive.sdk.external.g w;
    public boolean x = false;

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

    public final void a() {
    }

    public final void a(com.fyber.inneractive.sdk.interfaces.e eVar, Activity activity) throws InneractiveUnitController.AdDisplayError {
        super.a(eVar, activity);
        if (activity == null) {
            IAlog.f("%sYou must pass activity in order to show rewarded", new Object[]{IAlog.a(this)});
            throw new InneractiveUnitController.AdDisplayError("No activity context");
        }
        x xVar = ((A) this).b;
        if (xVar != null) {
            com.fyber.inneractive.sdk.a aVar = (com.fyber.inneractive.sdk.a) xVar;
            if (aVar.i != null) {
                aVar.a(this, activity);
                return;
            }
        }
        IAlog.f("%sad content is null aborting", new Object[]{IAlog.a(this)});
        throw new InneractiveUnitController.AdDisplayError("Ad content is null");
    }

    public final /* bridge */ /* synthetic */ boolean b(x xVar) {
        return false;
    }

    public final void k() {
    }

    public final boolean t() {
        return false;
    }

    public final void b() {
        i iVar;
        x xVar = ((A) this).b;
        if (xVar != null && (iVar = (i) ((x) ((com.fyber.inneractive.sdk.a) xVar)).b) != null) {
            A.a(iVar);
        }
        A.a(com.fyber.inneractive.sdk.cache.session.enums.a.CLICK, com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO);
        a(w(), Float.NaN, Float.NaN);
    }

    public final void g() {
        InneractiveUnitController.EventsListener eventsListener;
        if (this.x || (eventsListener = ((A) this).c) == null) {
            return;
        }
        this.x = true;
        ((InneractiveFullscreenAdEventsListener) eventsListener).onAdDismissed(((A) this).a);
    }

    public final void onReward() {
        com.fyber.inneractive.sdk.external.g gVar = this.w;
        if (gVar != null) {
            G g = (G) t.a(InneractiveFullscreenUnitController.a(gVar.a));
            InneractiveFullScreenAdRewardedListener inneractiveFullScreenAdRewardedListener = gVar.a.b;
            if (inneractiveFullScreenAdRewardedListener != null && g != null) {
                inneractiveFullScreenAdRewardedListener.onAdRewarded(g);
            }
            F();
        }
        A.a(com.fyber.inneractive.sdk.cache.session.enums.a.COMPLETION, com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO);
    }

    public final void u() {
        x xVar = ((A) this).b;
        if (xVar != null) {
            b((i) ((x) ((com.fyber.inneractive.sdk.a) xVar)).b);
        }
        A.a(com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION, com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO);
        C();
    }

    public final void a(com.fyber.inneractive.sdk.external.g gVar) {
        this.w = gVar;
    }
}
