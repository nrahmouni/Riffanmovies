package kotlinx.coroutines;

import hi.m1;
import java.util.concurrent.CancellationException;
import wh.p;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class JobCancellationException extends CancellationException {
    public final transient m1 job;

    public JobCancellationException createCopy() {
        return null;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof JobCancellationException) {
                JobCancellationException jobCancellationException = (JobCancellationException) obj;
                if (!p.b(jobCancellationException.getMessage(), getMessage()) || !p.b(jobCancellationException.job, this.job) || !p.b(jobCancellationException.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }

    public JobCancellationException(String str, Throwable th, m1 m1Var) {
        super(str);
        this.job = m1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public int hashCode() {
        int iHashCode;
        String message = getMessage();
        p.d(message);
        int iHashCode2 = ((message.hashCode() * 31) + this.job.hashCode()) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            iHashCode = cause.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }
}
