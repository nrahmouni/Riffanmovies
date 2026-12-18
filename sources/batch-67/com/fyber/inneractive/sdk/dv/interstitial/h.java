package com.fyber.inneractive.sdk.dv.interstitial;

import android.app.Activity;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.N;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class h extends N implements a {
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

    public final void a() {
    }

    public final void a(com.fyber.inneractive.sdk.external.g gVar) {
    }

    public final /* bridge */ /* synthetic */ boolean b(x xVar) {
        return false;
    }

    public final void k() {
    }

    @Override // com.fyber.inneractive.sdk.dv.interstitial.a
    public final void onReward() {
    }

    public final boolean t() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.dv.interstitial.a
    public final void b() {
        i iVar;
        x xVar = ((A) this).b;
        if (xVar != null && (iVar = (i) ((x) ((com.fyber.inneractive.sdk.a) xVar)).b) != null) {
            A.a(iVar);
        }
        A.a(com.fyber.inneractive.sdk.cache.session.enums.a.CLICK, com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO);
        a(w(), Float.NaN, Float.NaN);
    }

    @Override // com.fyber.inneractive.sdk.dv.interstitial.a
    public final void g() {
        InneractiveUnitController.EventsListener eventsListener;
        if (this.w || (eventsListener = ((A) this).c) == null) {
            return;
        }
        this.w = true;
        ((InneractiveFullscreenAdEventsListener) eventsListener).onAdDismissed(((A) this).a);
    }

    @Override // com.fyber.inneractive.sdk.dv.interstitial.a
    public final void u() {
        x xVar = ((A) this).b;
        if (xVar != null) {
            b((i) ((x) ((com.fyber.inneractive.sdk.a) xVar)).b);
        }
        A.a(com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION, com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO);
        C();
    }

    public final void a(com.fyber.inneractive.sdk.interfaces.e eVar, Activity activity) throws InneractiveUnitController.AdDisplayError {
        super.a(eVar, activity);
        if (activity != null) {
            x xVar = ((A) this).b;
            if (xVar != null) {
                com.fyber.inneractive.sdk.a aVar = (com.fyber.inneractive.sdk.a) xVar;
                if (((com.fyber.inneractive.sdk.dv.a) aVar).i != null) {
                    aVar.a(this, activity);
                    return;
                }
            }
            IAlog.f("%sad content is null aborting", new Object[]{IAlog.a(this)});
            throw new InneractiveUnitController.AdDisplayError("Ad content is null");
        }
        IAlog.f("%sYou must pass activity in order to show interstitial", new Object[]{IAlog.a(this)});
        throw new InneractiveUnitController.AdDisplayError("No activity context");
    }
}
