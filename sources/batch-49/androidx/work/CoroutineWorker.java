package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.SettableFuture;
import hi.h;
import hi.i0;
import hi.j0;
import hi.m1;
import hi.o;
import hi.p1;
import hi.u0;
import hi.z;
import ih.s;
import java.util.concurrent.ExecutionException;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import o5.i;
import oh.d;
import oh.f;
import vh.p;

/* JADX INFO: compiled from: CoroutineWorker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class CoroutineWorker extends ListenableWorker {
    private final CoroutineDispatcher coroutineContext;
    private final SettableFuture<ListenableWorker.Result> future;
    private final z job;

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    public abstract Object doWork(c<? super ListenableWorker.Result> cVar);

    public Object getForegroundInfo(c<? super ForegroundInfo> cVar) {
        return getForegroundInfo$suspendImpl(this, cVar);
    }

    public final i<ForegroundInfo> getForegroundInfoAsync() {
        z zVarB = p1.b(null, 1, null);
        i0 i0VarA = j0.a(getCoroutineContext().plus(zVarB));
        JobListenableFuture jobListenableFuture = new JobListenableFuture(zVarB, null, 2, null);
        h.d(i0VarA, null, null, new C00261(jobListenableFuture, this, null), 3, null);
        return jobListenableFuture;
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$getForegroundInfoAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @d(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {134}, m = "invokeSuspend")
    public static final class C00261 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ JobListenableFuture<ForegroundInfo> $jobFuture;
        public Object L$0;
        public int label;
        public final /* synthetic */ CoroutineWorker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00261(JobListenableFuture<ForegroundInfo> jobListenableFuture, CoroutineWorker coroutineWorker, c<? super C00261> cVar) {
            super(2, cVar);
            this.$jobFuture = jobListenableFuture;
            this.this$0 = coroutineWorker;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new C00261(this.$jobFuture, this.this$0, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00261) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            JobListenableFuture<ForegroundInfo> jobListenableFuture;
            Object objF = a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    jobListenableFuture = (JobListenableFuture) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                JobListenableFuture<ForegroundInfo> jobListenableFuture2 = this.$jobFuture;
                CoroutineWorker coroutineWorker = this.this$0;
                this.L$0 = jobListenableFuture2;
                this.label = 1;
                Object foregroundInfo = coroutineWorker.getForegroundInfo(this);
                if (foregroundInfo == objF) {
                    return objF;
                }
                jobListenableFuture = jobListenableFuture2;
                obj = foregroundInfo;
            }
            jobListenableFuture.complete(obj);
            return s.a;
        }
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$startWork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @d(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
    public static final class C00271 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public C00271(c<? super C00271> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return CoroutineWorker.this.new C00271(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00271) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.label = 1;
                    obj = coroutineWorker.doWork(this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                CoroutineWorker.this.getFuture$work_runtime_ktx_release().set((ListenableWorker.Result) obj);
            } catch (Throwable th) {
                CoroutineWorker.this.getFuture$work_runtime_ktx_release().setException(th);
            }
            return s.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        wh.p.g(context, "appContext");
        wh.p.g(workerParameters, "params");
        this.job = p1.b(null, 1, null);
        SettableFuture<ListenableWorker.Result> settableFutureCreate = SettableFuture.create();
        wh.p.f(settableFutureCreate, "create()");
        this.future = settableFutureCreate;
        settableFutureCreate.addListener(new Runnable() { // from class: androidx.work.CoroutineWorker.1
            @Override // java.lang.Runnable
            public final void run() {
                if (CoroutineWorker.this.getFuture$work_runtime_ktx_release().isCancelled()) {
                    m1.a.a(CoroutineWorker.this.getJob$work_runtime_ktx_release(), null, 1, null);
                }
            }
        }, getTaskExecutor().getBackgroundExecutor());
        this.coroutineContext = u0.a();
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, c cVar) {
        throw new IllegalStateException("Not implemented");
    }

    public CoroutineDispatcher getCoroutineContext() {
        return this.coroutineContext;
    }

    public final SettableFuture<ListenableWorker.Result> getFuture$work_runtime_ktx_release() {
        return this.future;
    }

    public final z getJob$work_runtime_ktx_release() {
        return this.job;
    }

    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(ForegroundInfo foregroundInfo, c<? super s> cVar) throws Throwable {
        Object objY;
        i foregroundAsync = setForegroundAsync(foregroundInfo);
        wh.p.f(foregroundAsync, "setForegroundAsync(foregroundInfo)");
        if (foregroundAsync.isDone()) {
            try {
                objY = foregroundAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
            oVar.E();
            foregroundAsync.addListener(new ListenableFutureKt.await.2.1(oVar, foregroundAsync), DirectExecutor.INSTANCE);
            objY = oVar.y();
            if (objY == a.f()) {
                f.c(cVar);
            }
        }
        if (objY == a.f()) {
            return objY;
        }
        return s.a;
    }

    public final Object setProgress(Data data, c<? super s> cVar) throws Throwable {
        Object objY;
        i progressAsync = setProgressAsync(data);
        wh.p.f(progressAsync, "setProgressAsync(data)");
        if (progressAsync.isDone()) {
            try {
                objY = progressAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
            oVar.E();
            progressAsync.addListener(new ListenableFutureKt.await.2.1(oVar, progressAsync), DirectExecutor.INSTANCE);
            objY = oVar.y();
            if (objY == a.f()) {
                f.c(cVar);
            }
        }
        if (objY == a.f()) {
            return objY;
        }
        return s.a;
    }

    public final i<ListenableWorker.Result> startWork() {
        h.d(j0.a(getCoroutineContext().plus(this.job)), null, null, new C00271(null), 3, null);
        return this.future;
    }
}
