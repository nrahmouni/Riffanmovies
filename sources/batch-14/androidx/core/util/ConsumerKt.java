package androidx.core.util;

import androidx.annotation.RequiresApi;
import wh.p;

/* JADX INFO: compiled from: Consumer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@RequiresApi(24)
public final class ConsumerKt {
    @RequiresApi(24)
    public static final <T> java.util.function.Consumer<T> asConsumer(mh.c<? super T> cVar) {
        p.g(cVar, "<this>");
        return new ContinuationConsumer(cVar);
    }
}
