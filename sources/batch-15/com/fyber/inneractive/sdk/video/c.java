package com.fyber.inneractive.sdk.video;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.factories.g;
import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.interfaces.f;
import com.fyber.inneractive.sdk.renderers.p;
import com.fyber.inneractive.sdk.renderers.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c implements g {
    public final boolean a(InneractiveAdSpot inneractiveAdSpot) {
        if (inneractiveAdSpot.getAdContent() != null && (inneractiveAdSpot.getAdContent() instanceof S)) {
            return true;
        }
        return false;
    }

    public final f b(InneractiveAdSpot inneractiveAdSpot) {
        boolean z;
        InneractiveAdRequest inneractiveAdRequest = inneractiveAdSpot.getAdContent().a;
        if (inneractiveAdRequest != null && !inneractiveAdRequest.getAllowFullscreen()) {
            z = false;
        } else {
            z = true;
        }
        if (inneractiveAdSpot.getAdContent().d() && z) {
            return new u();
        }
        return new p();
    }
}
