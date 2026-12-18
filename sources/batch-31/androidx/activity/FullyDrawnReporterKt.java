package androidx.activity;

import ih.s;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import vh.l;
import wh.n;

/* JADX INFO: compiled from: FullyDrawnReporter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class FullyDrawnReporterKt {

    /* JADX INFO: renamed from: androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1, reason: invalid class name */
    /* JADX INFO: compiled from: FullyDrawnReporter.kt */
    @oh.d(c = "androidx.activity.FullyDrawnReporterKt", f = "FullyDrawnReporter.kt", l = {188}, m = "reportWhenComplete")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(mh.c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullyDrawnReporterKt.reportWhenComplete(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [ih.s, java.lang.Object] */
    public static final Object reportWhenComplete(FullyDrawnReporter fullyDrawnReporter, l<? super mh.c<? super s>, ? extends Object> lVar, mh.c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        FullyDrawnReporter fullyDrawnReporter2;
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
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                kotlin.c.b(obj);
                fullyDrawnReporter.addReporter();
                if (fullyDrawnReporter.isFullyDrawnReported()) {
                    return s.a;
                }
                anonymousClass1.L$0 = fullyDrawnReporter;
                anonymousClass1.label = 1;
                fullyDrawnReporter2 = fullyDrawnReporter;
                if (lVar.invoke(anonymousClass1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FullyDrawnReporter fullyDrawnReporter3 = (FullyDrawnReporter) anonymousClass1.L$0;
                kotlin.c.b(obj);
                fullyDrawnReporter2 = fullyDrawnReporter3;
            }
            n.b(1);
            fullyDrawnReporter2.removeReporter();
            n.a(1);
            fullyDrawnReporter = s.a;
            return fullyDrawnReporter;
        } catch (Throwable th) {
            n.b(1);
            fullyDrawnReporter.removeReporter();
            n.a(1);
            throw th;
        }
    }

    private static final Object reportWhenComplete$$forInline(FullyDrawnReporter fullyDrawnReporter, l<? super mh.c<? super s>, ? extends Object> lVar, mh.c<? super s> cVar) {
        fullyDrawnReporter.addReporter();
        if (fullyDrawnReporter.isFullyDrawnReported()) {
            return s.a;
        }
        try {
            lVar.invoke(cVar);
            return s.a;
        } finally {
            n.b(1);
            fullyDrawnReporter.removeReporter();
            n.a(1);
        }
    }
}
