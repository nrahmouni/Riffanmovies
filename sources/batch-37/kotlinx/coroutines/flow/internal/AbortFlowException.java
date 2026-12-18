package kotlinx.coroutines.flow.internal;

import java.util.concurrent.CancellationException;
import ki.c;

/* JADX INFO: compiled from: FlowExceptions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class AbortFlowException extends CancellationException {
    public final transient c<?> owner;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public AbortFlowException(c<?> cVar) {
        super("Flow was aborted, no more elements needed");
        this.owner = cVar;
    }
}
