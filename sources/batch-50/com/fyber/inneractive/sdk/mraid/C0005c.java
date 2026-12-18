package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.external.InneractiveAdSpot;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.mraid.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class C0005c implements com.fyber.inneractive.sdk.factories.g {
    public final /* synthetic */ IAMraidKit a;

    public C0005c(IAMraidKit iAMraidKit) {
        this.a = iAMraidKit;
    }

    public final boolean a(InneractiveAdSpot inneractiveAdSpot) {
        return IAMraidKit.access$000(this.a, inneractiveAdSpot);
    }

    public final com.fyber.inneractive.sdk.interfaces.f b(InneractiveAdSpot inneractiveAdSpot) {
        return new com.fyber.inneractive.sdk.renderers.s();
    }
}
