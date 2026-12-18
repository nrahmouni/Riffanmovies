package ui;

import wh.p;

/* JADX INFO: compiled from: Decoding.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface c {

    /* JADX INFO: compiled from: Decoding.kt */
    public static final class a {
        public static int a(c cVar, ti.f fVar) {
            p.g(fVar, "descriptor");
            return -1;
        }

        public static boolean b(c cVar) {
            return false;
        }

        public static /* synthetic */ Object c(c cVar, ti.f fVar, int i, ri.a aVar, Object obj, int i2, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return cVar.A(fVar, i, aVar, obj);
        }
    }

    <T> T A(ti.f fVar, int i, ri.a<T> aVar, T t);

    byte B(ti.f fVar, int i);

    int D(ti.f fVar);

    boolean F(ti.f fVar, int i);

    yi.c a();

    void c(ti.f fVar);

    double g(ti.f fVar, int i);

    boolean j();

    float m(ti.f fVar, int i);

    char n(ti.f fVar, int i);

    int p(ti.f fVar);

    long r(ti.f fVar, int i);

    e s(ti.f fVar, int i);

    short t(ti.f fVar, int i);

    String u(ti.f fVar, int i);

    <T> T x(ti.f fVar, int i, ri.a<T> aVar, T t);

    int y(ti.f fVar, int i);
}
