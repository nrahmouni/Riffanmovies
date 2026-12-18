package o1;

import android.os.Handler;
import com.facebook.GraphRequest;

/* JADX INFO: compiled from: RequestProgress.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i0 {
    public final Handler a;
    public final GraphRequest b;
    public final long c;
    public long d;
    public long e;
    public long f;

    public i0(Handler handler, GraphRequest graphRequest) {
        wh.p.g(graphRequest, "request");
        this.a = handler;
        this.b = graphRequest;
        this.c = t.A();
    }

    public static final void e(GraphRequest.b bVar, long j, long j2) {
        ((GraphRequest.f) bVar).b(j, j2);
    }

    public final void b(long j) {
        long j2 = this.d + j;
        this.d = j2;
        if (j2 >= this.e + this.c || j2 >= this.f) {
            d();
        }
    }

    public final void c(long j) {
        this.f += j;
    }

    public final void d() {
        if (this.d > this.e) {
            final GraphRequest.b bVarO = this.b.o();
            final long j = this.f;
            if (j <= 0 || !(bVarO instanceof GraphRequest.f)) {
                return;
            }
            final long j2 = this.d;
            Handler handler = this.a;
            if ((handler == null ? null : Boolean.valueOf(handler.post(new Runnable() { // from class: o1.h0
                @Override // java.lang.Runnable
                public final void run() {
                    i0.e(bVarO, j2, j);
                }
            }))) == null) {
                ((GraphRequest.f) bVarO).b(j2, j);
            }
            this.e = this.d;
        }
    }
}
