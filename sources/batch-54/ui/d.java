package ui;

import ri.g;
import wh.p;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface d {

    /* JADX INFO: compiled from: Encoding.kt */
    public static final class a {
        public static boolean a(d dVar, ti.f fVar, int i) {
            p.g(fVar, "descriptor");
            return true;
        }
    }

    void D(ti.f fVar, int i, long j4);

    void E(ti.f fVar, int i, String str);

    void F(ti.f fVar, int i, boolean z);

    <T> void G(ti.f fVar, int i, g<? super T> gVar, T t);

    void c(ti.f fVar);

    void e(ti.f fVar, int i, char c);

    f g(ti.f fVar, int i);

    boolean h(ti.f fVar, int i);

    void i(ti.f fVar, int i, float f);

    void n(ti.f fVar, int i, double d);

    void r(ti.f fVar, int i, byte b);

    void v(ti.f fVar, int i, int i2);

    <T> void y(ti.f fVar, int i, g<? super T> gVar, T t);

    void z(ti.f fVar, int i, short s);
}
