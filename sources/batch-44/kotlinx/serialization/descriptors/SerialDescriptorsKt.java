package kotlinx.serialization.descriptors;

import fi.b0;
import ih.s;
import jh.n;
import ti.a;
import ti.e;
import ti.f;
import ti.h;
import ti.i;
import vh.l;
import vi.r1;
import wh.p;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SerialDescriptorsKt {
    public static final f a(String str, e eVar) {
        p.g(str, "serialName");
        p.g(eVar, "kind");
        if (!b0.k0(str)) {
            return r1.a(str, eVar);
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static final f b(String str, f[] fVarArr, l<? super a, s> lVar) {
        p.g(str, "serialName");
        p.g(fVarArr, "typeParameters");
        p.g(lVar, "builderAction");
        if (!(!b0.k0(str))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        }
        a aVar = new a(str);
        lVar.invoke(aVar);
        return new SerialDescriptorImpl(str, i.a.a, aVar.f().size(), n.X(fVarArr), aVar);
    }

    public static final f c(String str, h hVar, f[] fVarArr, l<? super a, s> lVar) {
        p.g(str, "serialName");
        p.g(hVar, "kind");
        p.g(fVarArr, "typeParameters");
        p.g(lVar, "builder");
        if (!(!b0.k0(str))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        }
        if (!(!p.b(hVar, i.a.a))) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead".toString());
        }
        a aVar = new a(str);
        lVar.invoke(aVar);
        return new SerialDescriptorImpl(str, hVar, aVar.f().size(), n.X(fVarArr), aVar);
    }

    public static /* synthetic */ f d(String str, h hVar, f[] fVarArr, l lVar, int i, Object obj) {
        if ((i & 8) != 0) {
            lVar = new l<a, s>() { // from class: kotlinx.serialization.descriptors.SerialDescriptorsKt$buildSerialDescriptor$1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((a) obj2);
                    return s.a;
                }

                public final void invoke(a aVar) {
                    p.g(aVar, "$this$null");
                }
            };
        }
        return c(str, hVar, fVarArr, lVar);
    }
}
