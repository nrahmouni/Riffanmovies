package ji;

import hi.d1;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Channels.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class h {
    public static final void a(l<?> lVar, Throwable th) {
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = d1.a("Channel was consumed, consumer had failed", th);
            }
        }
        lVar.a(cancellationExceptionA);
    }
}
