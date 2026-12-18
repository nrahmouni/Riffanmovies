package sg.bigo.ads.core.player;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    public c a;
    public Map<String, b> b = new HashMap();
    public Map<String, RunnableC0027a> c = new HashMap();

    /* JADX INFO: renamed from: sg.bigo.ads.core.player.a$a, reason: collision with other inner class name */
    public class RunnableC0027a implements Runnable {
        public WeakReference<sg.bigo.ads.common.h.a> a;

        public RunnableC0027a(sg.bigo.ads.common.h.a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    WeakReference<sg.bigo.ads.common.h.a> weakReference = RunnableC0027a.this.a;
                    if (weakReference == null || weakReference.get() == null) {
                        return;
                    }
                    RunnableC0027a runnableC0027a = RunnableC0027a.this;
                    a.this.c.remove(runnableC0027a.a.get().a);
                    RunnableC0027a runnableC0027a2 = RunnableC0027a.this;
                    a.this.a.c(runnableC0027a2.a.get());
                }
            });
        }
    }

    public class b implements Runnable {
        public sg.bigo.ads.common.h.a a;

        public b(sg.bigo.ads.common.h.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    b bVar = b.this;
                    sg.bigo.ads.common.h.a aVar = bVar.a;
                    if (aVar != null) {
                        a.this.b.remove(aVar.a);
                        b bVar2 = b.this;
                        a.this.a.b(bVar2.a);
                        str = "call onDownloadFillTime";
                    } else {
                        str = "downloadInfo is null, not call onDownloadFillTime";
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "AdFillStrategyManager", str);
                }
            });
        }
    }

    public interface c {
        void b(sg.bigo.ads.common.h.a aVar);

        void c(sg.bigo.ads.common.h.a aVar);
    }

    public a(c cVar) {
        this.a = cVar;
    }

    public final void a(sg.bigo.ads.common.h.a aVar) {
        if (aVar.c()) {
            if (aVar.e() > 0) {
                c(aVar);
            }
            if (aVar.f() > 0) {
                if (this.c.containsKey(aVar.a)) {
                    sg.bigo.ads.common.n.d.a(this.c.remove(aVar.a));
                }
                RunnableC0027a runnableC0027a = new RunnableC0027a(aVar);
                this.c.put(aVar.a, runnableC0027a);
                sg.bigo.ads.common.n.d.a(3, runnableC0027a, ((long) aVar.f()) * 1000);
            }
        }
    }

    public final void b(sg.bigo.ads.common.h.a aVar) {
        if (this.c.containsKey(aVar.a)) {
            sg.bigo.ads.common.n.d.a(this.c.get(aVar.a));
            this.c.remove(aVar.a);
        }
    }

    public final void c(sg.bigo.ads.common.h.a aVar) {
        if (this.b.containsKey(aVar.a)) {
            sg.bigo.ads.common.n.d.a(this.b.remove(aVar.a));
            sg.bigo.ads.common.t.a.a(0, 3, "AdFillStrategyManager", "fillTimeRunnableList.containsKey: " + aVar.a);
        }
        b bVar = new b(aVar);
        this.b.put(aVar.a, bVar);
        sg.bigo.ads.common.n.d.a(3, bVar, ((long) aVar.e()) * 1000);
        sg.bigo.ads.common.t.a.a(0, 3, "AdFillStrategyManager", "startFillTimeRunnable at: " + aVar.e());
    }
}
