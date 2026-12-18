package yl;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: RegistryMaintainer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class h implements Runnable {
    public static Logger d = Logger.getLogger(h.class.getName());
    public final d a;
    public final int b;
    public volatile boolean c = false;

    @Override // java.lang.Runnable
    public void run() {
        this.c = false;
        if (d.isLoggable(Level.FINE)) {
            d.fine("Running registry maintenance loop every milliseconds: " + this.b);
        }
        while (!this.c) {
            try {
                this.a.L();
                Thread.sleep(this.b);
            } catch (InterruptedException unused) {
                this.c = true;
            }
        }
        d.fine("Stopped status on thread received, ending maintenance loop");
    }

    public void stop() {
        if (d.isLoggable(Level.FINE)) {
            d.fine("Setting stopped status on thread");
        }
        this.c = true;
    }

    public h(d dVar, int i) {
        this.a = dVar;
        this.b = i;
    }
}
