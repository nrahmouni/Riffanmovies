package androidx.core.os;

import wh.n;
import wh.p;

/* JADX INFO: compiled from: Trace.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class TraceKt {
    public static final <T> T trace(String str, vh.a<? extends T> aVar) {
        p.g(str, "sectionName");
        p.g(aVar, "block");
        TraceCompat.beginSection(str);
        try {
            return aVar.invoke();
        } finally {
            n.b(1);
            TraceCompat.endSection();
            n.a(1);
        }
    }
}
