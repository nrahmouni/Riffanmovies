package li;

import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: FlowExceptions.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class h {
    public static final void a(AbortFlowException abortFlowException, ki.c<?> cVar) {
        if (abortFlowException.owner != cVar) {
            throw abortFlowException;
        }
    }
}
