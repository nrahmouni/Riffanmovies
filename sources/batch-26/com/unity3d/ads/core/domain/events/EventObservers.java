package com.unity3d.ads.core.domain.events;

import ih.s;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: EventObservers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class EventObservers {
    private final DiagnosticEventObserver diagnosticEventObserver;
    private final OperativeEventObserver operativeEventObserver;
    private final TransactionEventObserver transactionEventObserver;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.EventObservers$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: EventObservers.kt */
    @d(c = "com.unity3d.ads.core.domain.events.EventObservers", f = "EventObservers.kt", l = {16, 17, 18}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EventObservers.this.invoke(this);
        }
    }

    public EventObservers(OperativeEventObserver operativeEventObserver, DiagnosticEventObserver diagnosticEventObserver, TransactionEventObserver transactionEventObserver) {
        p.g(operativeEventObserver, "operativeEventObserver");
        p.g(diagnosticEventObserver, "diagnosticEventObserver");
        p.g(transactionEventObserver, "transactionEventObserver");
        this.operativeEventObserver = operativeEventObserver;
        this.diagnosticEventObserver = diagnosticEventObserver;
        this.transactionEventObserver = transactionEventObserver;
    }

    public final DiagnosticEventObserver getDiagnosticEventObserver() {
        return this.diagnosticEventObserver;
    }

    public final OperativeEventObserver getOperativeEventObserver() {
        return this.operativeEventObserver;
    }

    public final TransactionEventObserver getTransactionEventObserver() {
        return this.transactionEventObserver;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0072 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object invoke(c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        EventObservers eventObservers;
        TransactionEventObserver transactionEventObserver;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        Object objF = a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                eventObservers = (EventObservers) anonymousClass1.L$0;
                kotlin.c.b(obj);
            } else if (i2 == 2) {
                eventObservers = (EventObservers) anonymousClass1.L$0;
                kotlin.c.b(obj);
                transactionEventObserver = eventObservers.transactionEventObserver;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                if (transactionEventObserver.invoke(anonymousClass1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
        kotlin.c.b(obj);
        OperativeEventObserver operativeEventObserver = this.operativeEventObserver;
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        if (operativeEventObserver.invoke(anonymousClass1) == objF) {
            return objF;
        }
        eventObservers = this;
        DiagnosticEventObserver diagnosticEventObserver = eventObservers.diagnosticEventObserver;
        anonymousClass1.L$0 = eventObservers;
        anonymousClass1.label = 2;
        if (diagnosticEventObserver.invoke(anonymousClass1) == objF) {
            return objF;
        }
        transactionEventObserver = eventObservers.transactionEventObserver;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 3;
        if (transactionEventObserver.invoke(anonymousClass1) == objF) {
            return objF;
        }
        return s.a;
    }
}
