package com.facebook.ads.redexgen.exocustom;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.KL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class a0 implements LayoutTransition.TransitionListener {
    public final /* synthetic */ a1 A00;

    public a0(a1 a1Var) {
        this.A00 = a1Var;
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        this.A00.A00.A00.A09.setAlpha(1.0f);
        ((KL) this.A00.A00.A00).A0Q.setAlpha(1.0f);
        ((KL) this.A00.A00.A00).A0P.setAlpha(1.0f);
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
    }
}
