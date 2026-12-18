package androidx.datastore.core;

import hi.h;
import hi.i0;
import hi.m1;
import ih.s;
import java.util.concurrent.atomic.AtomicInteger;
import ji.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import mh.c;
import oh.d;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: SimpleActor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SimpleActor<T> {
    private final p<T, c<? super s>, Object> consumeMessage;
    private final a<T> messageQueue;
    private final AtomicInteger remainingMessages;
    private final i0 scope;

    /* JADX INFO: renamed from: androidx.datastore.core.SimpleActor$offer$2, reason: invalid class name */
    /* JADX INFO: compiled from: SimpleActor.kt */
    @d(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {122, 122}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public Object L$0;
        public int label;
        public final /* synthetic */ SimpleActor<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SimpleActor<T> simpleActor, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.this$0 = simpleActor;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass2(this.this$0, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005a */
        /* JADX WARN: Code duplicated, block: B:19:0x005b */
        /* JADX WARN: Code duplicated, block: B:22:0x006b */
        /* JADX WARN: Code duplicated, block: B:23:0x006c */
        /* JADX WARN: Code duplicated, block: B:26:0x007a */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006c -> B:24:0x006e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
            ny4cht.kjvsq2: Regions stack size limit reached
            	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
            	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = nh.a.f()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.c.b(r8)
                r8 = r7
                goto L6e
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1b:
                java.lang.Object r1 = r7.L$0
                vh.p r1 = (vh.p) r1
                kotlin.c.b(r8)
                r4 = r1
                r1 = r0
                r0 = r7
                goto L60
            L26:
                kotlin.c.b(r8)
                androidx.datastore.core.SimpleActor<T> r8 = r7.this$0
                java.util.concurrent.atomic.AtomicInteger r8 = androidx.datastore.core.SimpleActor.access$getRemainingMessages$p(r8)
                int r8 = r8.get()
                if (r8 <= 0) goto L37
                r8 = r3
                goto L38
            L37:
                r8 = 0
            L38:
                if (r8 == 0) goto L7d
                r8 = r7
            L3b:
                androidx.datastore.core.SimpleActor<T> r1 = r8.this$0
                hi.i0 r1 = androidx.datastore.core.SimpleActor.access$getScope$p(r1)
                hi.j0.f(r1)
                androidx.datastore.core.SimpleActor<T> r1 = r8.this$0
                vh.p r1 = androidx.datastore.core.SimpleActor.access$getConsumeMessage$p(r1)
                androidx.datastore.core.SimpleActor<T> r4 = r8.this$0
                ji.a r4 = androidx.datastore.core.SimpleActor.access$getMessageQueue$p(r4)
                r8.L$0 = r1
                r8.label = r3
                java.lang.Object r4 = r4.E(r8)
                if (r4 != r0) goto L5b
                return r0
            L5b:
                r6 = r0
                r0 = r8
                r8 = r4
                r4 = r1
                r1 = r6
            L60:
                r5 = 0
                r0.L$0 = r5
                r0.label = r2
                java.lang.Object r8 = r4.invoke(r8, r0)
                if (r8 != r1) goto L6c
                return r1
            L6c:
                r8 = r0
                r0 = r1
            L6e:
                androidx.datastore.core.SimpleActor<T> r1 = r8.this$0
                java.util.concurrent.atomic.AtomicInteger r1 = androidx.datastore.core.SimpleActor.access$getRemainingMessages$p(r1)
                int r1 = r1.decrementAndGet()
                if (r1 != 0) goto L3b
                ih.s r8 = ih.s.a
                return r8
            L7d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.SimpleActor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleActor(i0 i0Var, final l<? super Throwable, s> lVar, final p<? super T, ? super Throwable, s> pVar, p<? super T, ? super c<? super s>, ? extends Object> pVar2) {
        wh.p.g(i0Var, "scope");
        wh.p.g(lVar, "onComplete");
        wh.p.g(pVar, "onUndeliveredElement");
        wh.p.g(pVar2, "consumeMessage");
        this.scope = i0Var;
        this.consumeMessage = pVar2;
        this.messageQueue = ji.d.b(Integer.MAX_VALUE, null, null, 6, null);
        this.remainingMessages = new AtomicInteger(0);
        m1 m1Var = (m1) i0Var.getCoroutineContext().get(m1.X7);
        if (m1Var == null) {
            return;
        }
        m1Var.s(new l<Throwable, s>() { // from class: androidx.datastore.core.SimpleActor.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return s.a;
            }

            public final void invoke(Throwable th) {
                s sVar;
                lVar.invoke(th);
                ((SimpleActor) this).messageQueue.J(th);
                do {
                    Object objF = kotlinx.coroutines.channels.a.f(((SimpleActor) this).messageQueue.x());
                    if (objF == null) {
                        sVar = null;
                    } else {
                        pVar.invoke(objF, th);
                        sVar = s.a;
                    }
                } while (sVar != null);
            }
        });
    }

    public final void offer(T t) throws Throwable {
        Object objO = this.messageQueue.o(t);
        if (objO instanceof kotlinx.coroutines.channels.a.a) {
            Throwable thE = kotlinx.coroutines.channels.a.e(objO);
            if (thE != null) {
                throw thE;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!kotlinx.coroutines.channels.a.i(objO)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.remainingMessages.getAndIncrement() == 0) {
            h.d(this.scope, null, null, new AnonymousClass2(this, null), 3, null);
        }
    }
}
