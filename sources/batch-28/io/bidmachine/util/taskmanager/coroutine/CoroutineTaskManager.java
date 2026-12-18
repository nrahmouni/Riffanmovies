package io.bidmachine.util.taskmanager.coroutine;

import hi.h;
import hi.i0;
import hi.j0;
import hi.m1;
import hi.o0;
import ih.s;
import io.bidmachine.util.taskmanager.BaseTaskManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineStart;
import mh.c;
import nh.a;
import wh.p;

/* JADX INFO: compiled from: CoroutineTaskManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class CoroutineTaskManager extends BaseTaskManager {
    private final i0 coroutineScope;
    private final Map<Runnable, m1> jobMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoroutineTaskManager(d dVar) {
        this(j0.a(dVar));
        p.g(dVar, "coroutineContext");
    }

    public /* bridge */ /* synthetic */ void execute(Runnable runnable) throws Throwable {
        super.execute(runnable);
    }

    public /* bridge */ /* synthetic */ boolean executeSafely(Runnable runnable) {
        return super.executeSafely(runnable);
    }

    public /* bridge */ /* synthetic */ void schedule(Runnable runnable, long j, TimeUnit timeUnit) throws Throwable {
        super.schedule(runnable, j, timeUnit);
    }

    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j) {
        return super.scheduleSafely(runnable, j);
    }

    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j, TimeUnit timeUnit) {
        return super.scheduleSafely(runnable, j, timeUnit);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager$scheduleTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: CoroutineTaskManager.kt */
    @oh.d(c = "io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager$scheduleTask$1", f = "CoroutineTaskManager.kt", l = {30}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements vh.p<i0, c<? super s>, Object> {
        public final /* synthetic */ long $delayMs;
        public final /* synthetic */ Runnable $task;
        private /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ CoroutineTaskManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, CoroutineTaskManager coroutineTaskManager, Runnable runnable, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$delayMs = j;
            this.this$0 = coroutineTaskManager;
            this.$task = runnable;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delayMs, this.this$0, this.$task, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                i0 i0Var = (i0) this.L$0;
                long j = this.$delayMs;
                if (j > 0) {
                    this.L$0 = i0Var;
                    this.label = 1;
                    if (o0.a(j, this) == objF) {
                        return objF;
                    }
                }
            }
            try {
                this.$task.run();
                s sVar = s.a;
            } catch (Throwable unused) {
            }
            this.this$0.cancel(this.$task);
            return s.a;
        }
    }

    public CoroutineTaskManager(i0 i0Var) {
        p.g(i0Var, "coroutineScope");
        this.coroutineScope = i0Var;
        this.jobMap = new ConcurrentHashMap();
    }

    public void cancelTask(Runnable runnable) throws Throwable {
        p.g(runnable, "task");
        m1 m1VarRemove = this.jobMap.remove(runnable);
        if (m1VarRemove != null) {
            m1.a.a(m1VarRemove, null, 1, null);
        }
    }

    public final i0 getCoroutineScope() {
        return this.coroutineScope;
    }

    public final int getScheduledTaskCount() {
        return this.jobMap.size();
    }

    public void scheduleTask(Runnable runnable, long j) throws Throwable {
        p.g(runnable, "task");
        m1 m1VarD = h.d(this.coroutineScope, null, CoroutineStart.LAZY, new AnonymousClass1(j, this, runnable, null), 1, null);
        this.jobMap.put(runnable, m1VarD);
        m1VarD.start();
    }
}
