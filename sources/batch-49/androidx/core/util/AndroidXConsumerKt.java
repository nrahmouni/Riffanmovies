package androidx.core.util;

import wh.p;

/* JADX INFO: compiled from: AndroidXConsumer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AndroidXConsumerKt {
    public static final <T> Consumer<T> asAndroidXConsumer(mh.c<? super T> cVar) {
        p.g(cVar, "<this>");
        return new AndroidXContinuationConsumer(cVar);
    }
}
