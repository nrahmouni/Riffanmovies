package com.fyber.inneractive.sdk.external;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.U;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.factories.h;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.E;
import com.fyber.inneractive.sdk.flow.F;
import com.fyber.inneractive.sdk.flow.P;
import com.fyber.inneractive.sdk.flow.Q;
import com.fyber.inneractive.sdk.flow.o;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;
import com.fyber.inneractive.sdk.util.t;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class InneractiveAdViewUnitController extends Q implements E, InneractiveFullscreenAdActivity.FullScreenRendererProvider {
    public static final int DISABLED_REFRESH_INTERVAL = -1;
    public final HashSet a;
    public boolean b;
    public ViewGroup c;
    public final int d;
    public int mAdContentHeight;
    public int mAdContentWidth;

    public InneractiveAdViewUnitController() {
        this.b = false;
        this.mAdContentWidth = -1;
        this.mAdContentHeight = -1;
        this.d = 0;
        this.a = new HashSet();
    }

    public final void a() {
        this.b = true;
        Iterator it = new HashSet(this.a).iterator();
        while (it.hasNext()) {
            ((InneractiveAdRenderer) it.next()).destroy();
        }
        this.a.clear();
        this.c = null;
        super.destroy();
    }

    public void refreshAd() {
        IAlog.a("InneractiveFullscreenUnitController refreshAd called", new Object[0]);
        InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) t.a(((Q) this).mAdSpot);
        if (inneractiveAdSpot == null || !(inneractiveAdSpot instanceof P)) {
            return;
        }
        ((P) inneractiveAdSpot).a(this);
    }

    public boolean supportsRefresh() {
        return true;
    }

    public int getAdContentHeight() {
        int iN;
        for (InneractiveAdRenderer inneractiveAdRenderer : this.a) {
            if ((inneractiveAdRenderer instanceof com.fyber.inneractive.sdk.interfaces.d) && (iN = ((com.fyber.inneractive.sdk.interfaces.d) inneractiveAdRenderer).n()) > 0) {
                return iN;
            }
        }
        return this.mAdContentHeight;
    }

    public int getAdContentWidth() {
        int iD;
        for (InneractiveAdRenderer inneractiveAdRenderer : this.a) {
            if ((inneractiveAdRenderer instanceof com.fyber.inneractive.sdk.interfaces.d) && (iD = ((com.fyber.inneractive.sdk.interfaces.d) inneractiveAdRenderer).d()) > 0) {
                return iD;
            }
        }
        return this.mAdContentWidth;
    }

    public com.fyber.inneractive.sdk.interfaces.f getFullscreenRenderer() {
        com.fyber.inneractive.sdk.interfaces.f fVarB;
        InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) t.a(((Q) this).mAdSpot);
        for (com.fyber.inneractive.sdk.factories.g gVar : h.a.a) {
            if (gVar.a(inneractiveAdSpot)) {
                fVarB = gVar.b(inneractiveAdSpot);
                this.a.add(fVarB);
                return fVarB;
            }
        }
        fVarB = null;
        this.a.add(fVarB);
        return fVarB;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveUnitController
    public InneractiveContentController getSelectedContentController() {
        return ((Q) this).mSelectedContentController;
    }

    public void onAdRefreshFailed(InneractiveAdSpot inneractiveAdSpot, InneractiveErrorCode inneractiveErrorCode) {
        for (InneractiveAdRenderer inneractiveAdRenderer : new HashSet(this.a)) {
            if (inneractiveAdRenderer instanceof com.fyber.inneractive.sdk.interfaces.d) {
                ((com.fyber.inneractive.sdk.interfaces.d) inneractiveAdRenderer).p();
                return;
            }
        }
    }

    public void onAdRefreshed(InneractiveAdSpot inneractiveAdSpot) {
        com.fyber.inneractive.sdk.interfaces.d dVar;
        Iterator it = new HashSet(this.a).iterator();
        while (true) {
            if (!it.hasNext()) {
                dVar = null;
                break;
            }
            InneractiveAdRenderer inneractiveAdRenderer = (InneractiveAdRenderer) it.next();
            if (inneractiveAdRenderer instanceof com.fyber.inneractive.sdk.interfaces.d) {
                dVar = (com.fyber.inneractive.sdk.interfaces.d) inneractiveAdRenderer;
                if (dVar.a(inneractiveAdSpot.getAdContent())) {
                    break;
                }
            }
        }
        if (dVar != null) {
            dVar.a(null);
        } else {
            onAdRefreshFailed(inneractiveAdSpot, InneractiveErrorCode.SDK_INTERNAL_ERROR);
        }
        try {
            if (inneractiveAdSpot instanceof F) {
                int i = IAlog.a;
                IAlog.d("%s %s", new Object[]{"AD_REFRESH", ((o) ((F) inneractiveAdSpot).h).d.b()});
            }
        } catch (Exception unused) {
        }
        IAlog.a("InneractiveFullscreenUnitController onAdRefreshed called", new Object[0]);
    }

    public void unbindView(View view) {
        if (this.c != view) {
            IAlog.f("%s unbindView invoked with incorrect view, was - %s received - %s", new Object[]{logPrefix(), this.c, view});
        } else {
            this.c = null;
        }
        IAlog.a("%sPPPP unbindView called with %s", new Object[]{logPrefix(), view});
        IAlog.a("%sPPPP spot is %s", new Object[]{logPrefix(), ((Q) this).mAdSpot});
        for (InneractiveAdRenderer inneractiveAdRenderer : new HashSet(this.a)) {
            if (inneractiveAdRenderer instanceof com.fyber.inneractive.sdk.interfaces.d) {
                com.fyber.inneractive.sdk.interfaces.d dVar = (com.fyber.inneractive.sdk.interfaces.d) inneractiveAdRenderer;
                if (dVar.b(view)) {
                    IAlog.a("%sPPPP unbindView unbinding renderer %s", new Object[]{logPrefix(), inneractiveAdRenderer});
                    dVar.s();
                    this.a.remove(dVar);
                    return;
                }
            }
        }
    }

    public void bindView(ViewGroup viewGroup) {
        com.fyber.inneractive.sdk.interfaces.d dVarA;
        IAlog.a("%sPPPP bindView called with parent: %s", new Object[]{logPrefix(), viewGroup});
        InneractiveAdSpot adSpot = getAdSpot();
        if (adSpot == null) {
            IAlog.f("InneractiveFullscreenUnitController was not attached to an ad spot", new Object[0]);
            return;
        }
        IAlog.a("%sPPPP bindView spot is %s", new Object[]{logPrefix(), adSpot});
        for (InneractiveAdRenderer inneractiveAdRenderer : new HashSet(this.a)) {
            if (inneractiveAdRenderer instanceof com.fyber.inneractive.sdk.interfaces.d) {
                com.fyber.inneractive.sdk.interfaces.d dVar = (com.fyber.inneractive.sdk.interfaces.d) inneractiveAdRenderer;
                if (dVar.b(viewGroup)) {
                    dVar.l();
                    IAlog.a("%sPPPP bindAdToRenderer returning an already attached renderer %s", new Object[]{logPrefix(), dVar});
                    return;
                }
            }
        }
        this.c = viewGroup;
        Iterator it = com.fyber.inneractive.sdk.factories.b.a.a.iterator();
        while (true) {
            if (it.hasNext()) {
                com.fyber.inneractive.sdk.factories.a aVar = (com.fyber.inneractive.sdk.factories.a) it.next();
                if (aVar.a(adSpot)) {
                    dVarA = aVar.a();
                    break;
                }
            } else {
                dVarA = null;
                break;
            }
        }
        int i = this.d;
        if (i != 0) {
            dVarA.a(i);
        }
        if (dVarA != null) {
            ((A) dVarA).initialize(adSpot);
            selectContentController();
            dVarA.a(viewGroup);
            this.a.add(dVarA);
            IAlog.a("%sPPPP bindView created renderer %s", new Object[]{logPrefix(), dVarA});
            return;
        }
        IAlog.f("%sCould not find a renderer for the given spot! Did you add the appropriate module to your project?", new Object[]{logPrefix()});
    }

    public boolean canRefreshAd() {
        if (!supportsRefresh()) {
            return false;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (!((InneractiveAdRenderer) it.next()).canRefreshAd()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveUnitController
    public void destroy() {
        if (Looper.myLooper() != null && Looper.getMainLooper() == Looper.myLooper()) {
            a();
        } else {
            r.b.post(new f(this));
        }
    }

    public boolean supports(InneractiveAdSpot inneractiveAdSpot) {
        S s = (S) inneractiveAdSpot.getAdContent().d;
        if (s.e != null) {
            return false;
        }
        L l = s.c;
        if (l != null) {
            if (UnitDisplayType.BANNER.equals(l.b) || UnitDisplayType.MRECT.equals(l.b)) {
                return true;
            }
            if (UnitDisplayType.INTERSTITIAL.equals(l.b)) {
                if (inneractiveAdSpot.getCurrentProcessedRequest() == null || !inneractiveAdSpot.getCurrentProcessedRequest().getAllowFullscreen()) {
                    return false;
                }
                return true;
            }
        }
        U u = s.f;
        if (u == null || (!UnitDisplayType.LANDSCAPE.equals(u.j) && !UnitDisplayType.SQUARE.equals(u.j) && !UnitDisplayType.MRECT.equals(u.j))) {
            return false;
        }
        return true;
    }

    public void unbindFullscreenRenderer(com.fyber.inneractive.sdk.interfaces.f fVar) {
        WeakReference weakReference;
        IAlog.a("%sremoving full screen ad renderer %s", new Object[]{logPrefix(), fVar});
        HashSet hashSet = this.a;
        if (hashSet != null) {
            hashSet.remove(fVar);
        }
        if (!this.b) {
            for (InneractiveAdRenderer inneractiveAdRenderer : new HashSet(this.a)) {
                if (inneractiveAdRenderer instanceof com.fyber.inneractive.sdk.interfaces.d) {
                    ((com.fyber.inneractive.sdk.interfaces.d) inneractiveAdRenderer).q();
                    if (((Q) this).mEventsListener != null && (weakReference = ((Q) this).mAdSpot) != null && weakReference.get() != null) {
                        ((InneractiveAdViewEventsListener) ((Q) this).mEventsListener).onAdCollapsed((InneractiveAdSpot) ((Q) this).mAdSpot.get());
                    }
                }
            }
        }
    }

    public InneractiveAdViewUnitController(int i) {
        this();
        if (i >= 30) {
            IAlog.a("InneractiveAdViewUnitController: Overriding remote config refresh interval to: %d", new Object[]{Integer.valueOf(i)});
            this.d = i;
        } else {
            IAlog.a("InneractiveAdViewUnitController: Overriding remote config refresh interval - value too low. Setting to default: %d -> %d", new Object[]{Integer.valueOf(i), 30});
            this.d = 30;
        }
    }

    public InneractiveAdViewUnitController(boolean z) {
        this();
        if (z) {
            this.d = -1;
        }
    }
}
