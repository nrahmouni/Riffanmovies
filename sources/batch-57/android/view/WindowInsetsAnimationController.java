package android.view;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.Insets;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public /* synthetic */ interface WindowInsetsAnimationController {
    static {
        throw new NoClassDefFoundError();
    }

    /* synthetic */ void finish(boolean z);

    /* synthetic */ float getCurrentAlpha();

    /* synthetic */ float getCurrentFraction();

    @NonNull
    /* synthetic */ Insets getCurrentInsets();

    @NonNull
    /* synthetic */ Insets getHiddenStateInsets();

    @NonNull
    /* synthetic */ Insets getShownStateInsets();

    /* synthetic */ int getTypes();

    /* synthetic */ boolean isCancelled();

    /* synthetic */ boolean isFinished();

    /* synthetic */ void setInsetsAndAlpha(@Nullable Insets insets, float f, float f2);
}
