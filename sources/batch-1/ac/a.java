package ac;

import android.content.Context;
import android.widget.RelativeLayout;
import cc.e;
import cc.g;
import wb.f;
import wb.h;
import wb.j;
import wb.k;
import wb.l;

/* JADX INFO: compiled from: ScarAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a extends j {
    public bc.a e;

    /* JADX INFO: renamed from: ac.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ScarAdapter.java */
    public class RunnableC0000a implements Runnable {
        public final /* synthetic */ e a;
        public final /* synthetic */ yb.c b;

        /* JADX INFO: renamed from: ac.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScarAdapter.java */
        public class C0001a implements yb.b {
            public C0001a() {
            }

            public void onAdLoaded() {
                ((j) a.this).b.put(RunnableC0000a.this.b.c(), RunnableC0000a.this.a);
            }
        }

        public RunnableC0000a(e eVar, yb.c cVar) {
            this.a = eVar;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(new C0001a());
        }
    }

    /* JADX INFO: compiled from: ScarAdapter.java */
    public class b implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ yb.c b;

        /* JADX INFO: renamed from: ac.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScarAdapter.java */
        public class C0002a implements yb.b {
            public C0002a() {
            }

            public void onAdLoaded() {
                ((j) a.this).b.put(b.this.b.c(), b.this.a);
            }
        }

        public b(g gVar, yb.c cVar) {
            this.a = gVar;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(new C0002a());
        }
    }

    /* JADX INFO: compiled from: ScarAdapter.java */
    public class c implements Runnable {
        public final /* synthetic */ cc.c a;

        public c(cc.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(null);
        }
    }

    public void f(Context context, RelativeLayout relativeLayout, yb.c cVar, int i, int i2, f fVar) {
        k.a(new c(new cc.c(context, relativeLayout, this.e, cVar, i, i2, ((j) this).d, fVar)));
    }

    public void d(Context context, yb.c cVar, wb.g gVar) {
        k.a(new RunnableC0000a(new e(context, this.e, cVar, ((j) this).d, gVar), cVar));
    }

    public void g(Context context, yb.c cVar, h hVar) {
        k.a(new b(new g(context, this.e, cVar, ((j) this).d, hVar), cVar));
    }

    public a(wb.c<l> cVar, String str) {
        super(cVar);
        bc.a aVar = new bc.a(new xb.a(str));
        this.e = aVar;
        ((j) this).a = new dc.b(aVar);
    }
}
