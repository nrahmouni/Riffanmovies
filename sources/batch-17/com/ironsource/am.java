package com.ironsource;

import android.util.Log;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class am {
    private static final String g = "am";
    private final com.ironsource.lifecycle.b a;
    private final Runnable b;
    private final dv c;
    private Timer e;
    private final Object d = new Object();
    private final qk f = new a();

    public class a implements qk {
        public a() {
        }

        public void a() {
        }

        public void b() {
            am.this.c.c(System.currentTimeMillis());
            am.this.c();
        }

        public void c() {
            am.this.c.b(System.currentTimeMillis());
            am amVar = am.this;
            amVar.b(amVar.c.a());
        }

        public void d() {
        }
    }

    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            am.this.a.b(am.this.f);
            am.this.c.b();
            am.this.b.run();
        }
    }

    public am(Runnable runnable, com.ironsource.lifecycle.b bVar, dv dvVar) {
        this.b = runnable;
        this.a = bVar;
        this.c = dvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j) {
        synchronized (this.d) {
            c();
            Timer timer = new Timer();
            this.e = timer;
            timer.schedule(new b(), j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        synchronized (this.d) {
            Timer timer = this.e;
            if (timer != null) {
                timer.cancel();
                this.e = null;
            }
        }
    }

    public void a() {
        a(0L);
    }

    public void a(long j) {
        if (j < 0) {
            Log.d(g, "cannot start timer with delay < 0");
            return;
        }
        this.a.a(this.f);
        this.c.a(j);
        if (this.a.e()) {
            this.c.c(System.currentTimeMillis());
        } else {
            b(j);
        }
    }

    public void b() {
        c();
        this.a.b(this.f);
        this.c.b();
    }
}
