package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.util.IAlog;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class Q implements InneractiveUnitController {
    public WeakReference<G> mAdSpot;
    public Set<InneractiveContentController> mContentControllers = new HashSet();
    public InneractiveUnitController.EventsListener mEventsListener;
    public InneractiveContentController mSelectedContentController;

    public abstract boolean supports(InneractiveAdSpot inneractiveAdSpot);

    public abstract boolean supportsRefresh();

    public void addContentController(InneractiveContentController inneractiveContentController) {
        this.mContentControllers.add(inneractiveContentController);
    }

    public void destroy() {
        Iterator<InneractiveContentController> it = this.mContentControllers.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.mContentControllers.clear();
        this.mSelectedContentController = null;
        this.mAdSpot = null;
    }

    public InneractiveAdSpot getAdSpot() {
        return (G) com.fyber.inneractive.sdk.util.t.a(this.mAdSpot);
    }

    public InneractiveUnitController.EventsListener getEventsListener() {
        return this.mEventsListener;
    }

    public InneractiveContentController getSelectedContentController() {
        return this.mSelectedContentController;
    }

    public void selectContentController() {
        InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) com.fyber.inneractive.sdk.util.t.a(this.mAdSpot);
        if (inneractiveAdSpot == null) {
            IAlog.f("selectContentController called, but ad spot is null", new Object[0]);
            return;
        }
        for (InneractiveContentController inneractiveContentController : this.mContentControllers) {
            H h = (H) inneractiveContentController;
            if (h.canControl(inneractiveAdSpot)) {
                this.mSelectedContentController = inneractiveContentController;
                h.setAdSpot(inneractiveAdSpot);
            }
        }
    }

    public void setAdSpot(G g) {
        this.mAdSpot = new WeakReference<>(g);
    }

    public void setEventsListener(InneractiveUnitController.EventsListener eventsListener) {
        this.mEventsListener = eventsListener;
    }

    public boolean canRefreshAd() {
        return supportsRefresh();
    }

    public String logPrefix() {
        return IAlog.a(this);
    }
}
