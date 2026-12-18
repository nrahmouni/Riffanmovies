package ui;

import wh.p;

/* JADX INFO: compiled from: Decoding.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface e {

    /* JADX INFO: compiled from: Decoding.kt */
    public static final class a {
        public static <T> T a(e eVar, ri.a<T> aVar) {
            p.g(aVar, "deserializer");
            return (T) aVar.deserialize(eVar);
        }
    }

    boolean C();

    int E(ti.f fVar);

    boolean G();

    byte H();

    yi.c a();

    c b(ti.f fVar);

    <T> T e(ri.a<T> aVar);

    e f(ti.f fVar);

    Void h();

    long i();

    short k();

    double l();

    char o();

    String q();

    int w();

    float z();
}
