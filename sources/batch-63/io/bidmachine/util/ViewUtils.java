package io.bidmachine.util;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.annotation.RequiresApi;
import ih.s;
import kf.b;
import sg.bigo.ads.api.AdTag;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ViewUtils {
    public static final ViewUtils INSTANCE = new ViewUtils();

    private ViewUtils() {
    }

    public static final void addSingleViewSafely(ViewGroup viewGroup, View view) {
        p.g(viewGroup, b.RUBY_CONTAINER);
        p.g(view, "view");
        addSingleViewSafely(viewGroup, view, null);
    }

    public static final void addViewSafely(ViewGroup viewGroup, View view) {
        p.g(viewGroup, b.RUBY_CONTAINER);
        p.g(view, "view");
        addViewSafely(viewGroup, view, null);
    }

    public static final boolean isViewVisible(int i) {
        return i == 0;
    }

    @RequiresApi(api = AdTag.MULTI_SLIDE)
    public static final void setInsetsChanger(View view) {
        p.g(view, "view");
        setInsetsChanger(view, WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
    }

    public static final String visibilityToString(int i) {
        if (i == 0) {
            return "VISIBLE";
        }
        if (i != 4) {
            return i != 8 ? "unknown" : "GONE";
        }
        return "INVISIBLE";
    }

    public static final void addSingleViewSafely(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams) {
        p.g(viewGroup, b.RUBY_CONTAINER);
        p.g(view, "view");
        ViewUtilsKt.addSingleViewSafely(viewGroup, view, layoutParams);
    }

    public static /* synthetic */ void addSingleViewSafely$default(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i, Object obj) {
        if ((i & 4) != 0) {
            layoutParams = null;
        }
        addSingleViewSafely(viewGroup, view, layoutParams);
    }

    public static final void addViewSafely(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams) {
        p.g(viewGroup, b.RUBY_CONTAINER);
        p.g(view, "view");
        ViewUtilsKt.addViewSafely(viewGroup, view, layoutParams);
    }

    public static /* synthetic */ void addViewSafely$default(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i, Object obj) {
        if ((i & 4) != 0) {
            layoutParams = null;
        }
        addViewSafely(viewGroup, view, layoutParams);
    }

    public static final boolean belongTo(View view, ViewGroup viewGroup) {
        p.g(view, "child");
        p.g(viewGroup, "parent");
        return ViewUtilsKt.belongTo(view, viewGroup);
    }

    public static final ViewGroup.LayoutParams createMatchParentParams() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    public static final void doOnLayout(View view, l<? super View, s> lVar) {
        p.g(view, "view");
        p.g(lVar, "action");
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new ViewUtilsKt.doOnLayout.1(lVar));
        } else {
            lVar.invoke(view);
        }
    }

    public static final View findContentOrRootView(View view) {
        p.g(view, "view");
        return ViewUtilsKt.findContentOrRootView(view);
    }

    public static final <T extends View> T findViewByClassName(ViewGroup viewGroup, Class<T> cls) {
        p.g(viewGroup, "parent");
        p.g(cls, "viewClass");
        return (T) ViewUtilsKt.findViewByClassName(viewGroup, cls);
    }

    public static final Rect getLocationInWindow(View view) {
        p.g(view, "view");
        return ViewUtilsKt.getLocationInWindow(view);
    }

    public static final boolean isViewTransparent(View view) {
        p.g(view, "view");
        return ViewUtilsKt.isViewTransparent(view);
    }

    public static final boolean isViewVisible(View view) {
        p.g(view, "view");
        return ViewUtilsKt.isViewVisible(view);
    }

    public static final s removeFromParent(View view) {
        p.g(view, "view");
        return ViewUtilsKt.removeFromParent(view);
    }

    @RequiresApi(api = AdTag.MULTI_SLIDE)
    public static final void setInsetsChanger(View view, int i) {
        p.g(view, "view");
        ViewUtilsKt.setInsetsChanger(view, i);
    }

    public static /* synthetic */ void setInsetsChanger$default(View view, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout();
        }
        setInsetsChanger(view, i);
    }

    public static final int generateViewId() {
        return View.generateViewId();
    }

    public static final void hideViewSafely(View view) {
        ViewUtilsKt.hideViewSafely(view);
    }

    public static final void setBackgroundColorSafely(View view, Integer num) {
        ViewUtilsKt.setBackgroundColorSafely(view, num);
    }

    public static final void showViewSafely(View view) {
        ViewUtilsKt.showViewSafely(view);
    }
}
