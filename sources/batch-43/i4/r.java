package i4;

import android.os.Handler;
import androidx.annotation.Nullable;
import j3.u0;
import java.io.IOException;

/* JADX INFO: compiled from: MediaSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface r {

    /* JADX INFO: compiled from: MediaSource.java */
    public static final class a {
        public final Object a;
        public final int b;
        public final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f143e;

        public a(Object obj) {
            this(obj, -1L);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.b == aVar.b && this.c == aVar.c && this.f142d == aVar.f142d && this.f143e == aVar.f143e;
        }

        public a(Object obj, long j) {
            this(obj, -1, -1, j, -1);
        }

        public a a(Object obj) {
            return this.a.equals(obj) ? this : new a(obj, this.b, this.c, this.f142d, this.f143e);
        }

        public boolean b() {
            return this.b != -1;
        }

        public int hashCode() {
            return ((((((((527 + this.a.hashCode()) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.f142d)) * 31) + this.f143e;
        }

        public a(Object obj, long j, int i) {
            this(obj, -1, -1, j, i);
        }

        public a(Object obj, int i, int i2, long j) {
            this(obj, i, i2, j, -1);
        }

        public a(Object obj, int i, int i2, long j, int i3) {
            this.a = obj;
            this.b = i;
            this.c = i2;
            this.f142d = j;
            this.f143e = i3;
        }
    }

    /* JADX INFO: compiled from: MediaSource.java */
    public interface b {
        void a(r rVar, u0 u0Var);
    }

    void a(q qVar);

    void b(b bVar);

    void c(b bVar);

    void d(Handler handler, b0 b0Var);

    @Nullable
    default Object getTag() {
        return null;
    }

    q h(a aVar, c5.b bVar, long j);

    void i(b bVar);

    void j(b bVar, @Nullable c5.q qVar);

    void k(b0 b0Var);

    void maybeThrowSourceInfoRefreshError() throws IOException;
}
