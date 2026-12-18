package androidx.core.util;

import ih.s;
import wh.p;

/* JADX INFO: compiled from: Runnable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class RunnableKt {
    public static final Runnable asRunnable(mh.c<? super s> cVar) {
        p.g(cVar, "<this>");
        return new ContinuationRunnable(cVar);
    }
}
