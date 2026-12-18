package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RequiresApi(29)
class ViewUtilsApi29 extends ViewUtilsApi23 {
    @Override // androidx.transition.ViewUtilsApi19
    public float getTransitionAlpha(@NonNull View view) {
        return h.a(view);
    }

    @Override // androidx.transition.ViewUtilsApi21
    public void setAnimationMatrix(@NonNull View view, @Nullable Matrix matrix) {
        i.a(view, matrix);
    }

    @Override // androidx.transition.ViewUtilsApi22
    public void setLeftTopRightBottom(@NonNull View view, int i, int i2, int i3, int i4) {
        l.a(view, i, i2, i3, i4);
    }

    @Override // androidx.transition.ViewUtilsApi19
    public void setTransitionAlpha(@NonNull View view, float f) {
        g.a(view, f);
    }

    @Override // androidx.transition.ViewUtilsApi23
    public void setTransitionVisibility(@NonNull View view, int i) {
        m.a(view, i);
    }

    @Override // androidx.transition.ViewUtilsApi21
    public void transformMatrixToGlobal(@NonNull View view, @NonNull Matrix matrix) {
        k.a(view, matrix);
    }

    @Override // androidx.transition.ViewUtilsApi21
    public void transformMatrixToLocal(@NonNull View view, @NonNull Matrix matrix) {
        j.a(view, matrix);
    }
}
