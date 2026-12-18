package com.fyber.inneractive.sdk.ignite;

import com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.S;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends IIgniteServiceCallback.Stub {
    public final S a;

    public final void onError(String str) {
        IAlog.a("CancelTaskCallback onError %s", str);
        this.a.a(false);
    }

    public final void onProgress(String str) {
        IAlog.a("CancelTaskCallback onProgress %s", str);
    }

    public final void onScheduled(String str) {
        IAlog.a("CancelTaskCallback onScheduled %s", str);
    }

    public final void onStart(String str) {
        IAlog.a("CancelTaskCallback onStart %s", str);
    }

    public final void onSuccess(String str) {
        IAlog.a("CancelTaskCallback onSuccess %s", str);
        this.a.a(true);
    }

    public a(S s) {
        this.a = s;
    }
}
