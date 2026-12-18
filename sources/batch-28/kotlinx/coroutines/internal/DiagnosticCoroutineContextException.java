package kotlinx.coroutines.internal;

import kotlin.coroutines.d;

/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DiagnosticCoroutineContextException extends RuntimeException {
    public final transient d a;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.a.toString();
    }

    public DiagnosticCoroutineContextException(d dVar) {
        this.a = dVar;
    }
}
