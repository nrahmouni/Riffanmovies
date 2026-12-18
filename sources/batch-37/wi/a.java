package wi;

import kotlinx.serialization.json.internal.WriteMode;
import xi.a0;
import xi.b0;
import xi.k0;
import xi.n0;
import xi.p0;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class a implements ri.j {
    public static final C0045a d = new C0045a(null);
    public final e a;
    public final yi.c b;
    public final xi.u c;

    /* JADX INFO: renamed from: wi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Json.kt */
    public static final class C0045a extends a {
        public C0045a() {
            super(new e(false, false, false, false, false, false, null, false, false, null, false, false, 4095, null), yi.d.a(), null);
        }

        public /* synthetic */ C0045a(wh.i iVar) {
            this();
        }
    }

    public a(e eVar, yi.c cVar) {
        this.a = eVar;
        this.b = cVar;
        this.c = new xi.u();
    }

    public /* synthetic */ a(e eVar, yi.c cVar, wh.i iVar) {
        this(eVar, cVar);
    }

    public yi.c a() {
        return this.b;
    }

    public final <T> T b(ri.a<T> aVar, String str) {
        wh.p.g(aVar, "deserializer");
        wh.p.g(str, "string");
        n0 n0Var = new n0(str);
        T t3 = (T) new k0(this, WriteMode.OBJ, n0Var, aVar.getDescriptor(), null).e(aVar);
        n0Var.w();
        return t3;
    }

    public final <T> String c(ri.g<? super T> gVar, T t3) {
        wh.p.g(gVar, "serializer");
        b0 b0Var = new b0();
        try {
            a0.a(this, b0Var, gVar, t3);
            return b0Var.toString();
        } finally {
            b0Var.g();
        }
    }

    public final <T> T d(ri.a<T> aVar, kotlinx.serialization.json.b bVar) {
        wh.p.g(aVar, "deserializer");
        wh.p.g(bVar, "element");
        return (T) p0.a(this, bVar, aVar);
    }

    public final e e() {
        return this.a;
    }

    public final xi.u f() {
        return this.c;
    }
}
