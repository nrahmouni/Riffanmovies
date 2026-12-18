package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import wh.p;

/* JADX INFO: compiled from: OutcomeReceiver.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RequiresApi(31)
public final class OutcomeReceiverKt {
    @RequiresApi(31)
    public static final <R, E extends Throwable> OutcomeReceiver asOutcomeReceiver(mh.c<? super R> cVar) {
        p.g(cVar, "<this>");
        return new ContinuationOutcomeReceiver(cVar);
    }
}
