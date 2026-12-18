package z6;

import android.animation.ValueAnimator;
import android.view.View;
import com.inmobi.media.I7;
import com.inmobi.media.Z0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ I7 a;
    public final /* synthetic */ View b;

    public /* synthetic */ e4(I7 i7, View view) {
        this.a = i7;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Z0.b(this.a, this.b, valueAnimator);
    }
}
