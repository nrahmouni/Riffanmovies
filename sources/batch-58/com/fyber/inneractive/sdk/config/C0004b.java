package com.fyber.inneractive.sdk.config;

import android.os.Handler;
import android.os.Message;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.u0;
import com.fyber.inneractive.sdk.util.w0;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0004b implements Handler.Callback {
    public final /* synthetic */ C0007e a;

    public C0004b(C0007e c0007e) {
        this.a = c0007e;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 123) {
            return false;
        }
        C0007e c0007e = this.a;
        if (c0007e.a.compareAndSet(false, true)) {
            if (c0007e.a.get() && c0007e.c != null) {
                IAlog.a("startCounting", new Object[0]);
                w0 w0Var = c0007e.c;
                w0Var.getClass();
                u0 u0Var = new u0(w0Var);
                w0Var.c = u0Var;
                w0Var.d = false;
                u0Var.sendEmptyMessage(1932593528);
            }
            IAlog.a("Pause signal", new Object[0]);
        }
        return true;
    }
}
