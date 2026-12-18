package androidx.activity;

import android.graphics.Rect;
import android.view.View;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ProduceKt;
import vh.p;

/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@oh.d(c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", f = "PipHintTracker.kt", l = {87}, m = "invokeSuspend")
public final class PipHintTrackerKt$trackPipAnimationHintView$flow$1 extends SuspendLambda implements p<ji.j<? super Rect>, mh.c<? super s>, Object> {
    public final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipHintTrackerKt$trackPipAnimationHintView$flow$1(View view, mh.c<? super PipHintTrackerKt$trackPipAnimationHintView$flow$1> cVar) {
        super(2, cVar);
        this.$view = view;
    }

    public final mh.c<s> create(Object obj, mh.c<?> cVar) {
        PipHintTrackerKt$trackPipAnimationHintView$flow$1 pipHintTrackerKt$trackPipAnimationHintView$flow$1 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1(this.$view, cVar);
        pipHintTrackerKt$trackPipAnimationHintView$flow$1.L$0 = obj;
        return pipHintTrackerKt$trackPipAnimationHintView$flow$1;
    }

    public final Object invoke(ji.j<? super Rect> jVar, mh.c<? super s> cVar) {
        return ((PipHintTrackerKt$trackPipAnimationHintView$flow$1) create(jVar, cVar)).invokeSuspend(s.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(ji.j jVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i3 == i7 && i2 == i6 && i4 == i8) {
            return;
        }
        wh.p.f(view, "v");
        jVar.o(PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(ji.j jVar, View view) {
        jVar.o(PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(view));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View$OnAttachStateChangeListener, androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1] */
    public final Object invokeSuspend(Object obj) {
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            final ji.j jVar = (ji.j) this.L$0;
            final j jVar2 = new j(jVar);
            final k kVar = new k(jVar, this.$view);
            final View view = this.$view;
            final ?? r3 = new View.OnAttachStateChangeListener() { // from class: androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    wh.p.g(view2, "v");
                    jVar.o(PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(view));
                    view.getViewTreeObserver().addOnScrollChangedListener(kVar);
                    view.addOnLayoutChangeListener(jVar2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    wh.p.g(view2, "v");
                    view2.getViewTreeObserver().removeOnScrollChangedListener(kVar);
                    view2.removeOnLayoutChangeListener(jVar2);
                }
            };
            if (Api19Impl.INSTANCE.isAttachedToWindow(this.$view)) {
                jVar.o(PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(this.$view));
                this.$view.getViewTreeObserver().addOnScrollChangedListener(kVar);
                this.$view.addOnLayoutChangeListener(jVar2);
            }
            this.$view.addOnAttachStateChangeListener(r3);
            final View view2 = this.$view;
            vh.a<s> aVar = new vh.a<s>() { // from class: androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m0invoke();
                    return s.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m0invoke() {
                    view2.getViewTreeObserver().removeOnScrollChangedListener(kVar);
                    view2.removeOnLayoutChangeListener(jVar2);
                    view2.removeOnAttachStateChangeListener(r3);
                }
            };
            this.label = 1;
            if (ProduceKt.a(jVar, aVar, this) == objF) {
                return objF;
            }
        }
        return s.a;
    }
}
