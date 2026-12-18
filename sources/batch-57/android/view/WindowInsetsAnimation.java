package android.view;

import android.annotation.Nullable;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class WindowInsetsAnimation {
    static {
        throw new NoClassDefFoundError();
    }

    public /* synthetic */ WindowInsetsAnimation(int i, @Nullable Interpolator interpolator, long j) {
    }

    public native /* synthetic */ long getDurationMillis();

    public native /* synthetic */ float getFraction();

    public native /* synthetic */ float getInterpolatedFraction();

    @Nullable
    public native /* synthetic */ Interpolator getInterpolator();

    public native /* synthetic */ int getTypeMask();

    public native /* synthetic */ void setFraction(float f);
}
