package kotlinx.serialization.json.internal;

import ih.s;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.b;
import ri.g;
import ti.e;
import ti.f;
import ti.h;
import vh.l;
import wh.p;
import wi.a;
import xi.c0;

/* JADX INFO: compiled from: TreeJsonEncoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class TreeJsonEncoderKt {
    public static final <T> b c(a aVar, T t, g<? super T> gVar) {
        p.g(aVar, "<this>");
        p.g(gVar, "serializer");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        new c0(aVar, new l<b, s>() { // from class: kotlinx.serialization.json.internal.TreeJsonEncoderKt$writeJson$encoder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b) obj);
                return s.a;
            }

            public final void invoke(b bVar) {
                p.g(bVar, "it");
                objectRef.element = bVar;
            }
        }).j(gVar, t);
        Object obj = objectRef.element;
        if (obj != null) {
            return (b) obj;
        }
        p.y("result");
        return null;
    }

    public static final boolean b(f fVar) {
        if (!(fVar.getKind() instanceof e) && fVar.getKind() != h.b.a) {
            return false;
        }
        return true;
    }
}
