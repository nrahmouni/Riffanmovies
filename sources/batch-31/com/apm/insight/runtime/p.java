package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: ThreadWithHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class p {
    private final HandlerThread a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Handler f72d;
    private final Queue<c> b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<Message> f71c = new ConcurrentLinkedQueue();
    private final Object e = new Object();

    /* JADX INFO: compiled from: ThreadWithHandler.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (!p.this.f71c.isEmpty()) {
                if (p.this.f72d != null) {
                    try {
                        p.this.f72d.sendMessageAtFrontOfQueue((Message) p.this.f71c.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
            while (!p.this.b.isEmpty()) {
                c cVar = (c) p.this.b.poll();
                if (p.this.f72d != null) {
                    try {
                        p.this.f72d.sendMessageAtTime(cVar.a, cVar.b);
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ThreadWithHandler.java */
    public class b extends HandlerThread {
        private volatile int a;
        private volatile boolean b;

        public b(String str) {
            super(str);
            this.a = 0;
            this.b = false;
        }

        /* JADX INFO: Infinite loop detected, blocks: 19, insns: 0 */
        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (p.this.e) {
                try {
                    p.this.f72d = new Handler();
                } catch (Throwable th) {
                    throw th;
                }
            }
            p.this.f72d.post(p.this.new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th2) {
                    try {
                        com.apm.insight.b.f.a(com.apm.insight.e.g()).a().c();
                        if (this.a < 5) {
                            com.apm.insight.c.a();
                            j.a(th2, "NPTH_CATCH");
                        } else if (!this.b) {
                            this.b = true;
                            com.apm.insight.c.a();
                            j.a(new RuntimeException(), "NPTH_ERR_MAX");
                        }
                        this.a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ThreadWithHandler.java */
    public static class c {
        public Message a;
        public long b;

        public c(Message message, long j) {
            this.a = message;
            this.b = j;
        }
    }

    static {
        new Object() { // from class: com.apm.insight.runtime.p.1
        };
        new Object() { // from class: com.apm.insight.runtime.p.2
        };
    }

    public final void b() {
        this.a.start();
    }

    public final HandlerThread c() {
        return this.a;
    }

    public p(String str) {
        this.a = new b(str);
    }

    private Message b(Runnable runnable) {
        return Message.obtain(this.f72d, runnable);
    }

    @Nullable
    public final Handler a() {
        return this.f72d;
    }

    private boolean b(Message message, long j) {
        if (this.f72d == null) {
            synchronized (this.e) {
                if (this.f72d == null) {
                    this.b.add(new c(message, j));
                    return true;
                }
            }
        }
        try {
            return this.f72d.sendMessageAtTime(message, j);
        } catch (Throwable unused) {
            return true;
        }
    }

    public final boolean a(Runnable runnable) {
        return a(b(runnable), 0L);
    }

    public final boolean a(Runnable runnable, long j) {
        return a(b(runnable), j);
    }

    private boolean a(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j);
    }
}
