package j7;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.RemoteException;
import java.io.File;

/* JADX INFO: compiled from: PauseAllMarker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c0 implements Handler.Callback {
    public static File d;
    public static final Long e = 1000L;
    public HandlerThread a;
    public Handler b;
    public final o7.b c;

    public static File c() {
        if (d == null) {
            d = new File(t7.c.a().getCacheDir() + File.separator + ".filedownloader_pause_all_marker.b");
        }
        return d;
    }

    public void d() {
        HandlerThread handlerThread = new HandlerThread("PauseAllChecker");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.a.getLooper(), this);
        this.b = handler;
        handler.sendEmptyMessageDelayed(0, e.longValue());
    }

    public void e() {
        this.b.removeMessages(0);
        this.a.quit();
    }

    public c0(o7.b bVar) {
        this.c = bVar;
    }

    public static void a() {
        File fileC = c();
        if (fileC.exists()) {
            t7.d.a(c0.class, "delete marker file " + fileC.delete(), new Object[0]);
        }
    }

    public static boolean b() {
        return c().exists();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            if (b()) {
                try {
                    this.c.s();
                } catch (RemoteException e2) {
                    t7.d.c(this, e2, "pause all failed", new Object[0]);
                }
                a();
            }
            this.b.sendEmptyMessageDelayed(0, e.longValue());
            return true;
        } catch (Throwable th) {
            a();
            throw th;
        }
    }
}
