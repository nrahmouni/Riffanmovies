package androidx.work;

import androidx.work.impl.utils.futures.SettableFuture;
import hi.m1;
import ih.s;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import o5.i;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class JobListenableFuture<R> implements i<R> {
    private final m1 job;
    private final SettableFuture<R> underlying;

    public JobListenableFuture(m1 m1Var, SettableFuture<R> settableFuture) {
        p.g(m1Var, "job");
        p.g(settableFuture, "underlying");
        this.job = m1Var;
        this.underlying = settableFuture;
        m1Var.s(new l<Throwable, s>(this) { // from class: androidx.work.JobListenableFuture.1
            public final /* synthetic */ JobListenableFuture<R> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return s.a;
            }

            public final void invoke(Throwable th) {
                if (th == null) {
                    if (!((JobListenableFuture) this.this$0).underlying.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                } else {
                    if (th instanceof CancellationException) {
                        ((JobListenableFuture) this.this$0).underlying.cancel(true);
                        return;
                    }
                    SettableFuture settableFuture2 = ((JobListenableFuture) this.this$0).underlying;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    settableFuture2.setException(th);
                }
            }
        });
    }

    public void addListener(Runnable runnable, Executor executor) {
        this.underlying.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.underlying.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public R get() {
        return (R) this.underlying.get();
    }

    @Override // java.util.concurrent.Future
    public R get(long j, TimeUnit timeUnit) {
        return (R) this.underlying.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.underlying.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.underlying.isDone();
    }

    public final void complete(R r) {
        this.underlying.set(r);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ JobListenableFuture(m1 m1Var, SettableFuture settableFuture, int i, wh.i iVar) {
        if ((i & 2) != 0) {
            settableFuture = SettableFuture.create();
            p.f(settableFuture, "create()");
        }
        this(m1Var, settableFuture);
    }
}
