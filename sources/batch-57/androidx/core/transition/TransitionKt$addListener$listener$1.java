package androidx.core.transition;

import android.transition.Transition;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class TransitionKt$addListener$listener$1 implements Transition.TransitionListener {
    public final /* synthetic */ l<Transition, s> $onCancel;
    public final /* synthetic */ l<Transition, s> $onEnd;
    public final /* synthetic */ l<Transition, s> $onPause;
    public final /* synthetic */ l<Transition, s> $onResume;
    public final /* synthetic */ l<Transition, s> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionKt$addListener$listener$1(l<? super Transition, s> lVar, l<? super Transition, s> lVar2, l<? super Transition, s> lVar3, l<? super Transition, s> lVar4, l<? super Transition, s> lVar5) {
        this.$onEnd = lVar;
        this.$onResume = lVar2;
        this.$onPause = lVar3;
        this.$onCancel = lVar4;
        this.$onStart = lVar5;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
        p.g(transition, "transition");
        this.$onCancel.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        p.g(transition, "transition");
        this.$onEnd.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
        p.g(transition, "transition");
        this.$onPause.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
        p.g(transition, "transition");
        this.$onResume.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        p.g(transition, "transition");
        this.$onStart.invoke(transition);
    }
}
