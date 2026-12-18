package com.inmobi.media;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class U0 extends Animatable2.AnimationCallback {
    public final /* synthetic */ V0 a;

    public U0(V0 v0) {
        this.a = v0;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        wh.p.g(drawable, "drawable");
        super.onAnimationEnd(drawable);
        this.a.e();
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        wh.p.g(drawable, "drawable");
        super.onAnimationStart(drawable);
    }
}
