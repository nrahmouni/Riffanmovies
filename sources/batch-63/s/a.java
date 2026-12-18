package s;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: compiled from: AnimUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a {

    /* JADX INFO: renamed from: s.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimUtils.java */
    public interface InterfaceC0009a {
        void a(boolean z);
    }

    /* JADX INFO: compiled from: AnimUtils.java */
    public interface b {
        void b(long j2, long j4, long j5);
    }

    public static ViewPropertyAnimatorCompat a(View view) {
        return ViewCompat.animate(view).translationY(0.0f).alpha(1.0f).setDuration(500L);
    }

    public static ViewPropertyAnimatorCompat b(View view) {
        return ViewCompat.animate(view).alpha(1.0f).setDuration(300L);
    }

    public static ViewPropertyAnimatorCompat c(View view) {
        return ViewCompat.animate(view).translationX(0.0f).setDuration(500L).alpha(1.0f);
    }

    public static ViewPropertyAnimatorCompat d(View view, boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(view);
        int height = view.getHeight();
        if (!z) {
            height = -height;
        }
        return viewPropertyAnimatorCompatAnimate.translationY(height).setDuration(500L).alpha(0.1f);
    }

    public static ViewPropertyAnimatorCompat e(View view) {
        return ViewCompat.animate(view).alpha(0.0f).setDuration(300L);
    }

    public static ViewPropertyAnimatorCompat f(View view, boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(view);
        int width = view.getWidth();
        if (!z) {
            width = -width;
        }
        return viewPropertyAnimatorCompatAnimate.translationX(width).setDuration(500L).alpha(0.1f);
    }
}
