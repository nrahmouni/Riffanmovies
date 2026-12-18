package uk;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: AbstractLifeCycle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class a implements f {
    public static final vk.c i = vk.b.a(a.class);
    public final Object a = new Object();
    public final int b = -1;
    public final int c = 0;
    public final int d = 1;
    public final int e = 2;
    public final int f = 3;
    public volatile int g = 0;
    public final CopyOnWriteArrayList<f.a> h = new CopyOnWriteArrayList<>();

    public void d0() throws Exception {
    }

    public void e0() throws Exception {
    }

    public final void h0(Throwable th) {
        this.g = -1;
        i.c("FAILED " + this + ": " + th, th);
        Iterator<f.a> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().E(this, th);
        }
    }

    public final void i0() {
        this.g = 2;
        i.i("STARTED {}", new Object[]{this});
        Iterator<f.a> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().q(this);
        }
    }

    public final void k0() {
        this.g = 0;
        i.i("{} {}", new Object[]{"STOPPED", this});
        Iterator<f.a> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().g(this);
        }
    }

    public boolean G() {
        return this.g == 1;
    }

    public String f0() {
        int i2 = this.g;
        if (i2 == -1) {
            return "FAILED";
        }
        if (i2 == 0) {
            return "STOPPED";
        }
        if (i2 == 1) {
            return "STARTING";
        }
        if (i2 == 2) {
            return "STARTED";
        }
        if (i2 != 3) {
            return null;
        }
        return "STOPPING";
    }

    public boolean isRunning() {
        int i2 = this.g;
        return i2 == 2 || i2 == 1;
    }

    public boolean isStarted() {
        return this.g == 2;
    }

    public boolean isStopped() {
        return this.g == 0;
    }

    public final void j0() {
        i.i("starting {}", new Object[]{this});
        this.g = 1;
        Iterator<f.a> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().h(this);
        }
    }

    public final void l0() {
        i.i("stopping {}", new Object[]{this});
        this.g = 3;
        Iterator<f.a> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().z(this);
        }
    }

    public boolean q() {
        return this.g == 3;
    }

    public final void start() throws Exception {
        synchronized (this.a) {
            try {
                try {
                    if (this.g != 2 && this.g != 1) {
                        j0();
                        d0();
                        i0();
                    }
                } catch (Error e) {
                    h0(e);
                    throw e;
                } catch (Exception e2) {
                    h0(e2);
                    throw e2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void stop() throws Exception {
        synchronized (this.a) {
            try {
                try {
                    if (this.g != 3 && this.g != 0) {
                        l0();
                        e0();
                        k0();
                    }
                } catch (Error e) {
                    h0(e);
                    throw e;
                } catch (Exception e2) {
                    h0(e2);
                    throw e2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String g0(f fVar) {
        if (fVar.G()) {
            return "STARTING";
        }
        if (fVar.isStarted()) {
            return "STARTED";
        }
        if (fVar.q()) {
            return "STOPPING";
        }
        if (fVar.isStopped()) {
            return "STOPPED";
        }
        return "FAILED";
    }
}
