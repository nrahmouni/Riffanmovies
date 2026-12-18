package android.graphics.drawable;

import android.annotation.NonNull;
import android.graphics.Canvas;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public /* synthetic */ class AnimatedImageDrawable extends Drawable implements Animatable2 {
    static {
        throw new NoClassDefFoundError();
    }

    @Override // android.graphics.drawable.Animatable2
    public native /* synthetic */ void clearAnimationCallbacks();

    @Override // android.graphics.drawable.Drawable
    public native /* synthetic */ void draw(@NonNull Canvas canvas);

    @Override // android.graphics.drawable.Drawable
    public native /* synthetic */ int getIntrinsicHeight();

    @Override // android.graphics.drawable.Drawable
    public native /* synthetic */ int getIntrinsicWidth();

    @Override // android.graphics.drawable.Animatable
    public native /* synthetic */ boolean isRunning();

    @Override // android.graphics.drawable.Animatable2
    public native /* synthetic */ void registerAnimationCallback(@NonNull Animatable2.AnimationCallback animationCallback);

    public native /* synthetic */ void setRepeatCount(int i);

    @Override // android.graphics.drawable.Animatable
    public native /* synthetic */ void start();

    @Override // android.graphics.drawable.Animatable
    public native /* synthetic */ void stop();
}
