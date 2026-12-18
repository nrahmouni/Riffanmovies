package j7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: FileDownloadMessageStation.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class j {
    public static final Executor e = t7.b.a(5, "BlockCompleted");
    public static int f = 10;
    public static int g = 5;
    public final Handler a;
    public final LinkedBlockingQueue<u> b;
    public final Object c;
    public final ArrayList<u> d;

    /* JADX INFO: compiled from: FileDownloadMessageStation.java */
    public class a implements Runnable {
        public final /* synthetic */ u a;

        public a(u uVar) {
            this.a = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.f();
        }
    }

    /* JADX INFO: compiled from: FileDownloadMessageStation.java */
    public static final class b {
        public static final j a = new j(null);
    }

    /* JADX INFO: compiled from: FileDownloadMessageStation.java */
    public static class c implements Handler.Callback {
        public c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                ((u) message.obj).f();
            } else if (i == 2) {
                a((ArrayList) message.obj);
                j.d().h();
            }
            return true;
        }

        public final void a(ArrayList<u> arrayList) {
            for (u uVar : arrayList) {
                if (!j.f(uVar)) {
                    uVar.f();
                }
            }
            arrayList.clear();
        }
    }

    public /* synthetic */ j(a aVar) {
        this();
    }

    public void i(u uVar) {
        j(uVar, false);
    }

    public j() {
        this.c = new Object();
        this.d = new ArrayList<>();
        this.a = new Handler(Looper.getMainLooper(), new c(null));
        this.b = new LinkedBlockingQueue<>();
    }

    public static boolean g() {
        return f > 0;
    }

    public final void c(u uVar) {
        synchronized (this.c) {
            this.b.offer(uVar);
        }
        h();
    }

    public final void e(u uVar) {
        Handler handler = this.a;
        handler.sendMessage(handler.obtainMessage(1, uVar));
    }

    public final void h() {
        synchronized (this.c) {
            if (this.d.isEmpty()) {
                if (this.b.isEmpty()) {
                    return;
                }
                int i = 0;
                if (g()) {
                    int i2 = f;
                    int iMin = Math.min(this.b.size(), g);
                    while (i < iMin) {
                        this.d.add(this.b.remove());
                        i++;
                    }
                    i = i2;
                } else {
                    this.b.drainTo(this.d);
                }
                Handler handler = this.a;
                handler.sendMessageDelayed(handler.obtainMessage(2, this.d), i);
            }
        }
    }

    public static j d() {
        return b.a;
    }

    public static boolean f(u uVar) {
        if (uVar.e()) {
            e.execute(new a(uVar));
            return true;
        }
        return false;
    }

    public void j(u uVar, boolean z) {
        if (uVar.g()) {
            uVar.f();
            return;
        }
        if (f(uVar)) {
            return;
        }
        if (!g() && !this.b.isEmpty()) {
            synchronized (this.c) {
                if (!this.b.isEmpty()) {
                    Iterator<u> it = this.b.iterator();
                    while (it.hasNext()) {
                        e(it.next());
                    }
                }
                this.b.clear();
            }
        }
        if (g() && !z) {
            c(uVar);
        } else {
            e(uVar);
        }
    }
}
