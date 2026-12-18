package com.unity3d.ads.beta;

import com.safedk.android.utils.i;
import wh.p;

/* JADX INFO: compiled from: UnityAdsBeta.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class UnityAdsBeta {
    public static final void getToken(TokenConfiguration tokenConfiguration, TokenListener tokenListener) {
        p.g(tokenConfiguration, i.c);
        p.g(tokenListener, "listener");
    }

    public static final String getVersion() {
        return "";
    }

    public static final void initialize(InitializationConfiguration initializationConfiguration, InitializationListener initializationListener) {
        p.g(initializationConfiguration, i.c);
        p.g(initializationListener, "listener");
    }

    public static final boolean isInitialize() {
        return true;
    }
}
