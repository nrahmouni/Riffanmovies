package com.fyber.inneractive.sdk.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u0 extends Handler {
    public final WeakReference a;

    public u0(w0 w0Var) {
        super(Looper.getMainLooper());
        this.a = new WeakReference(w0Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        w0 w0Var = (w0) this.a.get();
        if (w0Var != null && message.what == 1932593528 && !w0Var.d) {
            w0Var.a(message.getWhen());
        }
    }
}
