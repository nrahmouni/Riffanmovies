package i4;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MediaSourceEventListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface b0 {

    /* JADX INFO: compiled from: MediaSourceEventListener.java */
    public static final class a {
        public final int a;

        @Nullable
        public final r.a b;
        public final CopyOnWriteArrayList<C0006a> c;
        public final long d;

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        public void C(c5.h hVar, Uri uri, Map<String, List<String>> map, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            E(new b(hVar, uri, map, j3, j4, j5), new c(i, i2, format, i3, obj, k(j), k(j2)), iOException, z);
        }

        public void G(c5.h hVar, int i, long j) {
            F(hVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j);
        }

        public void N(int i, long j, long j2) {
            O(new c(1, i, null, 3, null, k(j), k(j2)));
        }

        public void l(int i, @Nullable Format format, int i2, @Nullable Object obj, long j) {
            m(new c(1, i, format, i2, obj, k(j), -9223372036854775807L));
        }

        public void w(c5.h hVar, Uri uri, Map<String, List<String>> map, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            y(new b(hVar, uri, map, j3, j4, j5), new c(i, i2, format, i3, obj, k(j), k(j2)));
        }

        public void z(c5.h hVar, Uri uri, Map<String, List<String>> map, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            B(new b(hVar, uri, map, j3, j4, j5), new c(i, i2, format, i3, obj, k(j), k(j2)));
        }

        /* JADX INFO: renamed from: i4.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaSourceEventListener.java */
        public static final class C0006a {
            public final Handler a;
            public final b0 b;

            public C0006a(Handler handler, b0 b0Var) {
                this.a = handler;
                this.b = b0Var;
            }
        }

        public a(CopyOnWriteArrayList<C0006a> copyOnWriteArrayList, int i, @Nullable r.a aVar, long j) {
            this.c = copyOnWriteArrayList;
            this.a = i;
            this.b = aVar;
            this.d = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(b0 b0Var, c cVar) {
            b0Var.t(this.a, this.b, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(b0 b0Var, b bVar, c cVar) {
            b0Var.f(this.a, this.b, bVar, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(b0 b0Var, b bVar, c cVar) {
            b0Var.s(this.a, this.b, bVar, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(b0 b0Var, b bVar, c cVar, IOException iOException, boolean z) {
            b0Var.p(this.a, this.b, bVar, cVar, iOException, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(b0 b0Var, b bVar, c cVar) {
            b0Var.l(this.a, this.b, bVar, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(b0 b0Var, r.a aVar) {
            b0Var.q(this.a, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(b0 b0Var, r.a aVar) {
            b0Var.c(this.a, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(b0 b0Var, r.a aVar) {
            b0Var.v(this.a, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(b0 b0Var, r.a aVar, c cVar) {
            b0Var.d(this.a, aVar, cVar);
        }

        public void A(c5.h hVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3) {
            z(hVar, uri, map, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        public void B(b bVar, c cVar) {
            for (C0006a c0006a : this.c) {
                K(c0006a.a, new z(this, c0006a.b, bVar, cVar));
            }
        }

        public void D(c5.h hVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3, IOException iOException, boolean z) {
            C(hVar, uri, map, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3, iOException, z);
        }

        public void E(b bVar, c cVar, IOException iOException, boolean z) {
            for (C0006a c0006a : this.c) {
                K(c0006a.a, new t(this, c0006a.b, bVar, cVar, iOException, z));
            }
        }

        public void F(c5.h hVar, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3) {
            H(new b(hVar, hVar.a, Collections.emptyMap(), j3, 0L, 0L), new c(i, i2, format, i3, obj, k(j), k(j2)));
        }

        public void H(b bVar, c cVar) {
            for (C0006a c0006a : this.c) {
                K(c0006a.a, new w(this, c0006a.b, bVar, cVar));
            }
        }

        public void I() {
            r.a aVar = (r.a) e5.a.e(this.b);
            for (C0006a c0006a : this.c) {
                K(c0006a.a, new u(this, c0006a.b, aVar));
            }
        }

        public void J() {
            r.a aVar = (r.a) e5.a.e(this.b);
            for (C0006a c0006a : this.c) {
                K(c0006a.a, new y(this, c0006a.b, aVar));
            }
        }

        public void L() {
            r.a aVar = (r.a) e5.a.e(this.b);
            for (C0006a c0006a : this.c) {
                K(c0006a.a, new v(this, c0006a.b, aVar));
            }
        }

        public void M(b0 b0Var) {
            for (C0006a c0006a : this.c) {
                if (c0006a.b == b0Var) {
                    this.c.remove(c0006a);
                }
            }
        }

        public void O(c cVar) {
            r.a aVar = (r.a) e5.a.e(this.b);
            for (C0006a c0006a : this.c) {
                K(c0006a.a, new x(this, c0006a.b, aVar, cVar));
            }
        }

        @CheckResult
        public a P(int i, @Nullable r.a aVar, long j) {
            return new a(this.c, i, aVar, j);
        }

        public void j(Handler handler, b0 b0Var) {
            e5.a.a((handler == null || b0Var == null) ? false : true);
            this.c.add(new C0006a(handler, b0Var));
        }

        public void m(c cVar) {
            for (C0006a c0006a : this.c) {
                K(c0006a.a, new s(this, c0006a.b, cVar));
            }
        }

        public void x(c5.h hVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3) {
            w(hVar, uri, map, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        public void y(final b bVar, final c cVar) {
            for (C0006a c0006a : this.c) {
                final b0 b0Var = c0006a.b;
                K(c0006a.a, new Runnable() { // from class: i4.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.o(b0Var, bVar, cVar);
                    }
                });
            }
        }

        public final void K(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }

        public final long k(long j) {
            long jB = j3.j.b(j);
            if (jB == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.d + jB;
        }
    }

    default void c(int i, r.a aVar) {
    }

    default void d(int i, r.a aVar, c cVar) {
    }

    default void f(int i, @Nullable r.a aVar, b bVar, c cVar) {
    }

    default void l(int i, @Nullable r.a aVar, b bVar, c cVar) {
    }

    default void p(int i, @Nullable r.a aVar, b bVar, c cVar, IOException iOException, boolean z) {
    }

    default void q(int i, r.a aVar) {
    }

    default void s(int i, @Nullable r.a aVar, b bVar, c cVar) {
    }

    default void t(int i, @Nullable r.a aVar, c cVar) {
    }

    default void v(int i, r.a aVar) {
    }

    /* JADX INFO: compiled from: MediaSourceEventListener.java */
    public static final class b {
        public final c5.h a;
        public final Uri b;
        public final Map<String, List<String>> c;
        public final long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f60e;
        public final long f;

        public b(c5.h hVar, Uri uri, Map<String, List<String>> map, long j, long j2, long j3) {
            this.a = hVar;
            this.b = uri;
            this.c = map;
            this.d = j;
            this.f60e = j2;
            this.f = j3;
        }
    }

    /* JADX INFO: compiled from: MediaSourceEventListener.java */
    public static final class c {
        public final int a;
        public final int b;

        @Nullable
        public final Format c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final Object f61e;
        public final long f;
        public final long g;

        public c(int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            this.a = i;
            this.b = i2;
            this.c = format;
            this.d = i3;
            this.f61e = obj;
            this.f = j;
            this.g = j2;
        }
    }
}
