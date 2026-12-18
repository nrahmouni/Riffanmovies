package vl;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: SendingAsync.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class f implements Runnable {
    public static final Logger b = Logger.getLogger(bl.b.class.getName());
    public final bl.b a;

    public abstract void a() throws RouterException;

    public bl.b c() {
        return this.a;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ")";
    }

    public f(bl.b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (Exception e) {
            Throwable thA = om.a.a(e);
            if (thA instanceof InterruptedException) {
                b.log(Level.INFO, "Interrupted protocol '" + getClass().getSimpleName() + "': " + e, thA);
                return;
            }
            throw new RuntimeException("Fatal error while executing protocol '" + getClass().getSimpleName() + "': " + e, e);
        }
    }
}
