package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.flow.T;
import com.fyber.inneractive.sdk.renderers.u;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class InneractiveAdViewVideoContentController extends T {
    public void pauseVideo() {
    }

    public void playVideo() {
    }

    public void setControlledRenderer(u uVar) {
        new WeakReference(uVar);
    }

    public boolean canControl(InneractiveAdSpot inneractiveAdSpot) {
        if (inneractiveAdSpot.getAdContent() instanceof S) {
            return true;
        }
        return false;
    }
}
