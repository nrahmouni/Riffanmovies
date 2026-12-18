package com.unity3d.services.core.network.core;

import android.content.Context;
import org.chromium.net.CronetEngine;
import wh.p;

/* JADX INFO: compiled from: CronetEngineBuilderFactory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class CronetEngineBuilderFactory {
    public final CronetEngine.Builder createCronetEngineBuilder(Context context) {
        p.g(context, "context");
        return new CronetEngine.Builder(context);
    }
}
