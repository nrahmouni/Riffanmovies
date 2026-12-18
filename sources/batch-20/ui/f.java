package ui;

import ri.g;
import wh.p;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface f {

    /* JADX INFO: compiled from: Encoding.kt */
    public static final class a {
        public static void b(f fVar) {
        }

        public static d a(f fVar, ti.f fVar2, int i) {
            p.g(fVar2, "descriptor");
            return fVar.b(fVar2);
        }

        public static <T> void c(f fVar, g<? super T> gVar, T t) {
            p.g(gVar, "serializer");
            if (gVar.getDescriptor().b()) {
                fVar.j(gVar, t);
            } else if (t == null) {
                fVar.x();
            } else {
                fVar.C();
                fVar.j(gVar, t);
            }
        }

        public static <T> void d(f fVar, g<? super T> gVar, T t) {
            p.g(gVar, "serializer");
            gVar.serialize(fVar, t);
        }
    }

    d A(ti.f fVar, int i);

    void B(char c);

    void C();

    yi.c a();

    d b(ti.f fVar);

    void f(byte b);

    <T> void j(g<? super T> gVar, T t);

    void k(short s);

    void l(boolean z);

    void m(float f);

    void p(int i);

    void q(String str);

    f s(ti.f fVar);

    void t(ti.f fVar, int i);

    void u(double d);

    void w(long j);

    void x();
}
