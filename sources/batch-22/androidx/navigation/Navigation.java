package androidx.navigation;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.core.app.ActivityCompat;
import ei.n;
import java.lang.ref.WeakReference;
import kotlin.sequences.SequencesKt___SequencesKt;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Navigation {
    public static final Navigation INSTANCE = new Navigation();

    private Navigation() {
    }

    public static final View.OnClickListener createNavigateOnClickListener(@IdRes int i) {
        return createNavigateOnClickListener$default(i, null, 2, null);
    }

    public static final View.OnClickListener createNavigateOnClickListener(@IdRes int i, Bundle bundle) {
        return new c(i, bundle);
    }

    public static final NavController findNavController(Activity activity, @IdRes int i) {
        p.g(activity, "activity");
        View viewRequireViewById = ActivityCompat.requireViewById(activity, i);
        p.f(viewRequireViewById, "requireViewById<View>(activity, viewId)");
        NavController navControllerFindViewNavController = INSTANCE.findViewNavController(viewRequireViewById);
        if (navControllerFindViewNavController != null) {
            return navControllerFindViewNavController;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + i);
    }

    public static final View.OnClickListener createNavigateOnClickListener(NavDirections navDirections) {
        p.g(navDirections, "directions");
        return new b(navDirections);
    }

    public static /* synthetic */ View.OnClickListener createNavigateOnClickListener$default(int i, Bundle bundle, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        return createNavigateOnClickListener(i, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createNavigateOnClickListener$lambda-1, reason: not valid java name */
    public static final void m10createNavigateOnClickListener$lambda1(NavDirections navDirections, View view) {
        p.g(navDirections, "$directions");
        p.f(view, "view");
        findNavController(view).navigate(navDirections);
    }

    private final NavController findViewNavController(View view) {
        return (NavController) SequencesKt___SequencesKt.t(SequencesKt___SequencesKt.z(n.h(view, new l<View, View>() { // from class: androidx.navigation.Navigation.findViewNavController.1
            public final View invoke(View view2) {
                p.g(view2, "it");
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new l<View, NavController>() { // from class: androidx.navigation.Navigation.findViewNavController.2
            public final NavController invoke(View view2) {
                p.g(view2, "it");
                return Navigation.INSTANCE.getViewNavController(view2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavController getViewNavController(View view) {
        Object tag = view.getTag(R.id.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (NavController) ((WeakReference) tag).get();
        }
        if (tag instanceof NavController) {
            return (NavController) tag;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createNavigateOnClickListener$lambda-0, reason: not valid java name */
    public static final void m9createNavigateOnClickListener$lambda0(int i, Bundle bundle, View view) {
        p.f(view, "view");
        findNavController(view).navigate(i, bundle);
    }

    public static final void setViewNavController(View view, NavController navController) {
        p.g(view, "view");
        view.setTag(R.id.nav_controller_view_tag, navController);
    }

    public static final NavController findNavController(View view) {
        p.g(view, "view");
        NavController navControllerFindViewNavController = INSTANCE.findViewNavController(view);
        if (navControllerFindViewNavController != null) {
            return navControllerFindViewNavController;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }
}
