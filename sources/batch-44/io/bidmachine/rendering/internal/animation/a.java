package io.bidmachine.rendering.internal.animation;

import android.view.View;
import android.view.ViewPropertyAnimator;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.util.Tag;
import io.bidmachine.util.ViewUtilsKt;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    private final Tag a;
    private final h b;
    private final f c;
    private ViewPropertyAnimator d;
    private final AtomicBoolean e;
    private final Map f;

    public a(Tag tag, h hVar, f fVar) {
        p.g(tag, "tag");
        p.g(hVar, "animatorFactory");
        p.g(fVar, "valuesCalculator");
        this.a = tag;
        this.b = hVar;
        this.c = fVar;
        this.e = new AtomicBoolean(false);
        AnimationEventType animationEventType = AnimationEventType.Appear;
        Boolean bool = Boolean.FALSE;
        this.f = kotlin.collections.a.m(new Pair[]{ih.i.a(animationEventType, bool), ih.i.a(AnimationEventType.Disappear, bool)});
    }

    private final void a(View view, e eVar) {
        view.setAlpha(eVar.a());
        view.setTranslationX(eVar.b());
        view.setTranslationY(eVar.c());
    }

    public final boolean b() {
        return this.e.get();
    }

    public final void a() {
        o.b(this.a, "Cancel animation", new Object[0]);
        this.e.set(false);
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            viewPropertyAnimator.setListener(null);
            viewPropertyAnimator.setUpdateListener(null);
        }
        this.d = null;
    }

    public final void a(View view, AnimationEventType animationEventType) {
        p.g(view, "view");
        p.g(animationEventType, "eventType");
        e eVarB = this.c.b(view, animationEventType);
        a(view, eVarB);
        o.b(this.a, "Prepare animation for event: " + animationEventType + "; initial values: " + eVarB, new Object[0]);
    }

    public final void a(View view, AnimationEventType animationEventType, Runnable runnable, Runnable runnable2) {
        p.g(animationEventType, "eventType");
        o.b(this.a, "Starting animation for event: " + animationEventType, new Object[0]);
        if (runnable != null) {
            runnable.run();
        }
        if (view == null || !ViewUtilsKt.isViewVisible(view) || b()) {
            o.b(this.a, "Animation not started for event: " + animationEventType + "; isAnimating: " + b(), new Object[0]);
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        e eVarA = this.c.a(view, animationEventType);
        ViewPropertyAnimator viewPropertyAnimatorA = this.b.a(view, animationEventType, eVarA);
        if (viewPropertyAnimatorA == null) {
            a(view, eVarA);
            o.b(this.a, "Apply values without animation for event: " + animationEventType + "; target values: " + eVarA, new Object[0]);
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        o.b(this.a, "Start animation for event: " + animationEventType + "; target values: " + eVarA, new Object[0]);
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = viewPropertyAnimatorA.withStartAction(new vf.a(this)).withEndAction(new vf.b(this, runnable2));
        viewPropertyAnimatorWithEndAction.start();
        this.d = viewPropertyAnimatorWithEndAction;
        this.f.put(animationEventType, Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(a aVar) {
        p.g(aVar, "this$0");
        aVar.e.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(a aVar, Runnable runnable) {
        p.g(aVar, "this$0");
        aVar.e.set(false);
        if (runnable != null) {
            runnable.run();
        }
    }
}
