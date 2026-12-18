package lb;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import nb.i;

/* JADX INFO: compiled from: RefreshContent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface b {
    void a(MotionEvent motionEvent);

    void b(boolean z);

    ValueAnimator.AnimatorUpdateListener c(int i);

    void d(int i, int i2, int i3);

    void e(e eVar, View view, View view2);

    boolean f();

    void g(i iVar);

    @NonNull
    View getView();

    @NonNull
    View h();

    boolean i();
}
