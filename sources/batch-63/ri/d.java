package ri;

import kotlin.KotlinNothingValueException;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d {
    public static final <T> a<? extends T> a(vi.b<T> bVar, ui.c cVar, String str) {
        p.g(bVar, "<this>");
        p.g(cVar, "decoder");
        a<? extends T> aVarC = bVar.c(cVar, str);
        if (aVarC != null) {
            return aVarC;
        }
        vi.c.b(str, bVar.e());
        throw new KotlinNothingValueException();
    }

    public static final <T> g<T> b(vi.b<T> bVar, ui.f fVar, T t) {
        p.g(bVar, "<this>");
        p.g(fVar, "encoder");
        p.g(t, "value");
        g<T> gVarD = bVar.d(fVar, t);
        if (gVarD != null) {
            return gVarD;
        }
        vi.c.a(s.b(t.getClass()), bVar.e());
        throw new KotlinNothingValueException();
    }
}
