package ec;

import android.content.Context;
import android.widget.RelativeLayout;
import gc.e;
import gc.g;
import wb.f;
import wb.h;
import wb.j;
import wb.k;
import wb.l;

/* JADX INFO: compiled from: ScarAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public fc.a f28e;

    /* JADX INFO: renamed from: ec.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ScarAdapter.java */
    public class RunnableC0006a implements Runnable {
        public final /* synthetic */ e a;
        public final /* synthetic */ yb.c b;

        /* JADX INFO: renamed from: ec.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScarAdapter.java */
        public class C0007a implements yb.b {
            public C0007a() {
            }

            @Override // yb.b
            public void onAdLoaded() {
                ((j) a.this).b.put(RunnableC0006a.this.b.c(), RunnableC0006a.this.a);
            }
        }

        public RunnableC0006a(e eVar, yb.c cVar) {
            this.a = eVar;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(new C0007a());
        }
    }

    /* JADX INFO: compiled from: ScarAdapter.java */
    public class b implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ yb.c b;

        /* JADX INFO: renamed from: ec.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScarAdapter.java */
        public class C0008a implements yb.b {
            public C0008a() {
            }

            @Override // yb.b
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
            this.a.a(new C0008a());
        }
    }

    /* JADX INFO: compiled from: ScarAdapter.java */
    public class c implements Runnable {
        public final /* synthetic */ gc.c a;

        public c(gc.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(null);
        }
    }

    public void f(Context context, RelativeLayout relativeLayout, yb.c cVar, int i, int i2, f fVar) {
        k.a(new c(new gc.c(context, relativeLayout, this.f28e, cVar, i, i2, ((j) this).d, fVar)));
    }

    public void d(Context context, yb.c cVar, wb.g gVar) {
        k.a(new RunnableC0006a(new e(context, this.f28e, cVar, ((j) this).d, gVar), cVar));
    }

    public void g(Context context, yb.c cVar, h hVar) {
        k.a(new b(new g(context, this.f28e, cVar, ((j) this).d, hVar), cVar));
    }

    public a(wb.c<l> cVar, String str) {
        super(cVar);
        fc.a aVar = new fc.a(new xb.a(str));
        this.f28e = aVar;
        ((j) this).a = new hc.b(aVar);
    }
}
