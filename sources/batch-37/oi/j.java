package oi;

import hi.k0;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j extends g {
    public final Runnable c;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.c.run();
        } finally {
            this.b.a();
        }
    }

    public String toString() {
        return "Task[" + k0.a(this.c) + '@' + k0.b(this.c) + ", " + this.a + ", " + this.b + ']';
    }

    public j(Runnable runnable, long j, h hVar) {
        super(j, hVar);
        this.c = runnable;
    }
}
