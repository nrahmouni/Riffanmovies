package com.fyber.inneractive.sdk.config;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.fyber.inneractive.sdk.util.u0;
import com.fyber.inneractive.sdk.util.w0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0007e implements r {
    public w0 c;
    public final Y d;
    public final C0006d f;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public boolean b = false;
    public final Handler e = new Handler(Looper.getMainLooper(), new C0004b(this));

    public final void a() {
        IAConfigManager iAConfigManager = IAConfigManager.O;
        C0020s c0020s = iAConfigManager.u;
        if (!c0020s.d) {
            c0020s.c.add(this);
        }
        w0 w0Var = new w0(TimeUnit.MINUTES, iAConfigManager.u.b.a("session_duration", 30, 1));
        this.c = w0Var;
        w0Var.e = this.f;
    }

    @Override // com.fyber.inneractive.sdk.config.r
    public final void onGlobalConfigChanged(C0020s c0020s, C0017o c0017o) {
        w0 w0Var = this.c;
        if (w0Var != null) {
            w0Var.d = false;
            w0Var.f = 0L;
            u0 u0Var = w0Var.c;
            if (u0Var != null) {
                u0Var.removeMessages(1932593528);
            }
            w0 w0Var2 = new w0(TimeUnit.MINUTES, c0017o.a("session_duration", 30, 1), this.c.f);
            this.c = w0Var2;
            w0Var2.e = this.f;
        }
        c0020s.c.remove(this);
    }

    public C0007e(Y y) {
        C0005c c0005c = new C0005c(this);
        this.f = new C0006d(this);
        this.d = y;
        Application application = com.fyber.inneractive.sdk.util.o.a;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(c0005c);
        }
    }
}
