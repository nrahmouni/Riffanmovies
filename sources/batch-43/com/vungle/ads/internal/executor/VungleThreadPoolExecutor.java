package com.vungle.ads.internal.executor;

import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.task.PriorityRunnable;
import com.vungle.ads.internal.util.Logger;
import ih.s;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: VungleThreadPoolExecutor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class VungleThreadPoolExecutor extends ThreadPoolExecutor {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "VungleThreadPool";
    private final NamedThreadFactory threadFactory;

    /* JADX INFO: compiled from: VungleThreadPoolExecutor.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> Callable<T> getWrappedCallableWithFallback(Callable<T> callable, vh.a<s> aVar) {
            return new d(callable, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: getWrappedCallableWithFallback$lambda-0, reason: not valid java name */
        public static final Object m20getWrappedCallableWithFallback$lambda0(Callable callable, vh.a aVar) {
            p.g(callable, "$command");
            p.g(aVar, "$failFallback");
            try {
                return callable.call();
            } catch (OutOfMemoryError unused) {
                aVar.invoke();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ComparableRunnable getWrappedRunnableWithFail(final Runnable runnable, final Runnable runnable2) {
            return runnable instanceof PriorityRunnable ? new PriorityRunnable() { // from class: com.vungle.ads.internal.executor.VungleThreadPoolExecutor$Companion$getWrappedRunnableWithFail$1
                @Override // java.lang.Comparable
                public int compareTo(Object obj) {
                    p.g(obj, "other");
                    if (!(obj instanceof PriorityRunnable)) {
                        return 0;
                    }
                    return p.i(((PriorityRunnable) obj).getPriority(), getPriority());
                }

                public int getPriority() {
                    return ((PriorityRunnable) runnable).getPriority();
                }

                @Override // java.lang.Runnable
                public void run() {
                    VungleThreadPoolExecutor.Companion.wrapRunnableWithFail(runnable, runnable2);
                }
            } : new ComparableRunnable() { // from class: com.vungle.ads.internal.executor.VungleThreadPoolExecutor$Companion$getWrappedRunnableWithFail$2
                @Override // java.lang.Comparable
                public int compareTo(Object obj) {
                    p.g(obj, "other");
                    Runnable runnable3 = runnable;
                    if (runnable3 instanceof PriorityRunnable) {
                        return ((PriorityRunnable) runnable3).compareTo(obj);
                    }
                    return 0;
                }

                @Override // java.lang.Runnable
                public void run() {
                    VungleThreadPoolExecutor.Companion.wrapRunnableWithFail(runnable, runnable2);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void wrapRunnableWithFail(Runnable runnable, Runnable runnable2) {
            try {
                runnable.run();
            } catch (OutOfMemoryError unused) {
                runnable2.run();
            }
        }
    }

    /* JADX INFO: compiled from: VungleThreadPoolExecutor.kt */
    public interface ComparableRunnable extends Comparable<Object>, Runnable {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        p.g(runnable, "command");
        try {
            super.execute(Companion.getWrappedRunnableWithFail(runnable, new a(this)));
        } catch (Exception e2) {
            Logger.Companion.e(TAG, "execute exception", e2);
        } catch (OutOfMemoryError e4) {
            String str = "execute error in " + executorName() + ": " + e4.getLocalizedMessage();
            Logger.Companion.e(TAG, str, e4);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        p.g(runnable, "task");
        try {
            Future<?> futureSubmit = super.submit(Companion.getWrappedRunnableWithFail(runnable, new c(this)));
            p.f(futureSubmit, "{\n            super.subm…\n            })\n        }");
            return futureSubmit;
        } catch (Exception e2) {
            Logger.Companion.e(TAG, "submit exception", e2);
            return new FutureResult(null);
        } catch (OutOfMemoryError e4) {
            String str = "submit error in " + executorName() + ": " + e4.getLocalizedMessage();
            Logger.Companion.e(TAG, str, e4);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new FutureResult(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: execute$lambda-0, reason: not valid java name */
    public static final void m17execute$lambda0(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        p.g(vungleThreadPoolExecutor, "this$0");
        new OutOfMemory("execute error in " + vungleThreadPoolExecutor.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String executorName() {
        String name;
        NamedThreadFactory namedThreadFactory = this.threadFactory;
        return (namedThreadFactory == null || (name = namedThreadFactory.getName()) == null) ? "VungleThreadPoolExecutor" : name;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: submit$lambda-1, reason: not valid java name */
    public static final void m18submit$lambda1(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        p.g(vungleThreadPoolExecutor, "this$0");
        new OutOfMemory("submit error in " + vungleThreadPoolExecutor.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: submit$lambda-2, reason: not valid java name */
    public static final void m19submit$lambda2(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        p.g(vungleThreadPoolExecutor, "this$0");
        new OutOfMemory("submit error with result in " + vungleThreadPoolExecutor.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final NamedThreadFactory getThreadFactory() {
        return this.threadFactory;
    }

    public final Future<?> submit$vungle_ads_release(Runnable runnable, Runnable runnable2) {
        p.g(runnable, "task");
        p.g(runnable2, "fail");
        try {
            Future<?> futureSubmit = super.submit(Companion.getWrappedRunnableWithFail(runnable, runnable2));
            p.f(futureSubmit, "{\n            super.subm…il(task, fail))\n        }");
            return futureSubmit;
        } catch (Exception e2) {
            Logger.Companion.e(TAG, "submit exception with fail", e2);
            runnable2.run();
            return new FutureResult(null);
        } catch (OutOfMemoryError e4) {
            String str = "submit error with fail in " + executorName() + ": " + e4.getLocalizedMessage();
            Logger.Companion.e(TAG, str, e4);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            runnable2.run();
            return new FutureResult(null);
        }
    }

    public VungleThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, NamedThreadFactory namedThreadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, namedThreadFactory);
        this.threadFactory = namedThreadFactory;
        allowCoreThreadTimeOut(true);
    }

    public final void execute(Runnable runnable, Runnable runnable2) {
        p.g(runnable, "command");
        p.g(runnable2, "fail");
        try {
            super.execute(Companion.getWrappedRunnableWithFail(runnable, runnable2));
        } catch (Exception e2) {
            Logger.Companion.e(TAG, "execute exception with fail", e2);
            runnable2.run();
        } catch (OutOfMemoryError e4) {
            String str = "execute error with fail in " + executorName() + ": " + e4.getLocalizedMessage();
            Logger.Companion.e(TAG, str, e4);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            runnable2.run();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        p.g(runnable, "task");
        try {
            Future<T> futureSubmit = super.submit(Companion.getWrappedRunnableWithFail(runnable, new b(this)), t);
            p.f(futureSubmit, "{\n            super.subm…     }, result)\n        }");
            return futureSubmit;
        } catch (Exception e2) {
            Logger.Companion.e(TAG, "submit exception with result", e2);
            return new FutureResult(null);
        } catch (OutOfMemoryError e4) {
            String str = "submit error with result in " + executorName() + ": " + e4.getLocalizedMessage();
            Logger.Companion.e(TAG, str, e4);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new FutureResult(null);
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        p.g(callable, "task");
        try {
            Future<T> futureSubmit = super.submit(Companion.getWrappedCallableWithFallback(callable, new vh.a<s>() { // from class: com.vungle.ads.internal.executor.VungleThreadPoolExecutor.submit.3
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m21invoke();
                    return s.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m21invoke() {
                    new OutOfMemory("submit callable error in " + VungleThreadPoolExecutor.this.executorName()).logErrorNoReturnValue$vungle_ads_release();
                }
            }));
            p.f(futureSubmit, "override fun <T> submit(…Future<T>\n        }\n    }");
            return futureSubmit;
        } catch (Exception e2) {
            Logger.Companion.e(TAG, "submit exception callable: " + e2);
            return new FutureResult(null);
        } catch (OutOfMemoryError e4) {
            String str = "submit error callable in " + executorName() + ": " + e4.getLocalizedMessage();
            Logger.Companion.e(TAG, str, e4);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new FutureResult(null);
        }
    }
}
