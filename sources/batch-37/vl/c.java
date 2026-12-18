package vl;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: ReceivingAsync.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class c<M extends UpnpMessage> implements Runnable {
    public static final Logger c = Logger.getLogger(bl.b.class.getName());
    public final bl.b a;
    public M b;

    public abstract void a() throws RouterException;

    public boolean e() throws InterruptedException {
        return true;
    }

    public M c() {
        return this.b;
    }

    public bl.b d() {
        return this.a;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ")";
    }

    public c(bl.b bVar, M m) {
        this.a = bVar;
        this.b = m;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zE;
        try {
            zE = e();
        } catch (InterruptedException unused) {
            c.info("Protocol wait before execution interrupted (on shutdown?): " + getClass().getSimpleName());
            zE = false;
        }
        if (zE) {
            try {
                a();
            } catch (Exception e) {
                Throwable thA = om.a.a(e);
                if (thA instanceof InterruptedException) {
                    c.log(Level.INFO, "Interrupted protocol '" + getClass().getSimpleName() + "': " + e, thA);
                    return;
                }
                throw new RuntimeException("Fatal error while executing protocol '" + getClass().getSimpleName() + "': " + e, e);
            }
        }
    }
}
