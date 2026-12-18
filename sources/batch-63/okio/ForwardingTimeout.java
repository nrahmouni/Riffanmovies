package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import wh.p;

/* JADX INFO: compiled from: ForwardingTimeout.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ForwardingTimeout extends Timeout {
    private Timeout delegate;

    public long deadlineNanoTime() {
        return this.delegate.deadlineNanoTime();
    }

    /* JADX INFO: renamed from: setDelegate, reason: collision with other method in class */
    public final /* synthetic */ void m43setDelegate(Timeout timeout) {
        p.g(timeout, "<set-?>");
        this.delegate = timeout;
    }

    public ForwardingTimeout(Timeout timeout) {
        p.g(timeout, "delegate");
        this.delegate = timeout;
    }

    public Timeout clearDeadline() {
        return this.delegate.clearDeadline();
    }

    public Timeout clearTimeout() {
        return this.delegate.clearTimeout();
    }

    public Timeout deadlineNanoTime(long j2) {
        return this.delegate.deadlineNanoTime(j2);
    }

    public final Timeout delegate() {
        return this.delegate;
    }

    public boolean hasDeadline() {
        return this.delegate.hasDeadline();
    }

    public final ForwardingTimeout setDelegate(Timeout timeout) {
        p.g(timeout, "delegate");
        this.delegate = timeout;
        return this;
    }

    public void throwIfReached() throws IOException {
        this.delegate.throwIfReached();
    }

    public Timeout timeout(long j2, TimeUnit timeUnit) {
        p.g(timeUnit, "unit");
        return this.delegate.timeout(j2, timeUnit);
    }

    public long timeoutNanos() {
        return this.delegate.timeoutNanos();
    }
}
