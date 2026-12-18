package com.fyber.inneractive.sdk.network;

import android.app.Application;
import android.os.HandlerThread;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class f implements com.fyber.inneractive.sdk.util.e0 {
    public com.fyber.inneractive.sdk.util.d0 d;
    public int e;
    public final LinkedBlockingQueue a = new LinkedBlockingQueue();
    public JSONArray b = new JSONArray();
    public boolean f = false;
    public boolean g = false;
    public final HandlerThread c = new HandlerThread("EventCollectorHandlerThread", 0);

    public final void a(Application application) {
        if (!this.g) {
            this.g = true;
            this.c.start();
            com.fyber.inneractive.sdk.util.d0 d0Var = new com.fyber.inneractive.sdk.util.d0(this.c.getLooper(), this);
            this.d = d0Var;
            this.f = true;
            this.e = 30;
            if (d0Var.hasMessages(12312329)) {
                this.d.removeMessages(12312329);
            }
            long j = this.e * 1000;
            com.fyber.inneractive.sdk.util.d0 d0Var2 = this.d;
            if (d0Var2 != null) {
                d0Var2.post(new c(this, 12312329, j));
            }
        }
        application.registerActivityLifecycleCallbacks(new d(this));
    }
}
