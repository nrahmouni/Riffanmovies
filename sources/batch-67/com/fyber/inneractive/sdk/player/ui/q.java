package com.fyber.inneractive.sdk.player.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f210a;

    public q(t tVar) {
        this.f210a = tVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        t tVar = this.f210a;
        ViewGroup viewGroup = tVar.r;
        if (viewGroup != null && viewGroup.getParent() != null) {
            ((View) tVar.r.getParent()).setOnTouchListener(null);
        }
    }
}
