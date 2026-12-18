package al;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import uk.f;

/* JADX INFO: compiled from: ShutdownThread.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c extends Thread {
    public static final vk.c c = vk.b.a(c.class);
    public static final c d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f24a;
    public final List<f> b = new CopyOnWriteArrayList();

    public final synchronized void d() {
        try {
            if (!this.f24a) {
                Runtime.getRuntime().addShutdownHook(this);
            }
            this.f24a = true;
        } catch (Exception e) {
            vk.c cVar = c;
            cVar.h(e);
            cVar.k("shutdown already commenced", new Object[0]);
        }
    }

    public final synchronized void f() {
        try {
            this.f24a = false;
            Runtime.getRuntime().removeShutdownHook(this);
        } catch (Exception e) {
            vk.c cVar = c;
            cVar.h(e);
            cVar.i("shutdown already commenced", new Object[0]);
        }
    }

    public static synchronized void a(f fVar) {
        c cVar = d;
        cVar.b.remove(fVar);
        if (cVar.b.size() == 0) {
            cVar.f();
        }
    }

    public static c c() {
        return d;
    }

    public static synchronized void e(f... fVarArr) {
        c cVar = d;
        cVar.b.addAll(Arrays.asList(fVarArr));
        if (cVar.b.size() > 0) {
            cVar.d();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        for (f fVar : d.b) {
            try {
                if (fVar.isStarted()) {
                    fVar.stop();
                    c.i("Stopped {}", new Object[]{fVar});
                }
                if (fVar instanceof uk.d) {
                    ((uk.d) fVar).destroy();
                    c.i("Destroyed {}", new Object[]{fVar});
                }
            } catch (Exception e) {
                c.a(e);
            }
        }
    }
}
