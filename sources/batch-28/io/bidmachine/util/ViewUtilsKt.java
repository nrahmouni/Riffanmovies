package io.bidmachine.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import androidx.annotation.CallSuper;
import androidx.annotation.RequiresApi;
import androidx.core.view.x1;
import hi.o;
import ih.s;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import mh.c;
import nh.a;
import oh.f;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ViewUtilsKt {
    public static final void addPadding(View view, int i, int i2, int i3, int i4) {
        p.g(view, "<this>");
        view.setPadding(view.getPaddingLeft() + i, view.getPaddingTop() + i2, view.getPaddingRight() + i3, view.getPaddingBottom() + i4);
    }

    public static final void addSingleViewSafely(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams) {
        p.g(viewGroup, "<this>");
        p.g(view, "view");
        try {
            viewGroup.removeAllViews();
            s sVar = s.a;
        } catch (Throwable unused) {
        }
        addViewSafely(viewGroup, view, layoutParams);
    }

    public static /* synthetic */ void addSingleViewSafely$default(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i, Object obj) {
        if ((i & 2) != 0) {
            layoutParams = null;
        }
        addSingleViewSafely(viewGroup, view, layoutParams);
    }

    public static final void addViewSafely(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams) {
        p.g(viewGroup, "<this>");
        p.g(view, "view");
        try {
            removeFromParent(view);
            if (layoutParams != null) {
                viewGroup.addView(view, layoutParams);
            } else {
                viewGroup.addView(view);
            }
            s sVar = s.a;
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void addViewSafely$default(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i, Object obj) {
        if ((i & 2) != 0) {
            layoutParams = null;
        }
        addViewSafely(viewGroup, view, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View$OnLayoutChangeListener, io.bidmachine.util.ViewUtilsKt$awaitLayout$2$listener$1] */
    public static final Object awaitLayout(final View view, c<? super View> cVar) {
        final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            final ?? r2 = new View.OnLayoutChangeListener() { // from class: io.bidmachine.util.ViewUtilsKt$awaitLayout$2$listener$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    p.g(view2, "view");
                    view.removeOnLayoutChangeListener(this);
                    oVar.resumeWith(Result.constructor-impl(view2));
                }
            };
            oVar.z(new l<Throwable, s>() { // from class: io.bidmachine.util.ViewUtilsKt$awaitLayout$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return s.a;
                }

                public final void invoke(Throwable th) {
                    view.removeOnLayoutChangeListener(r2);
                }
            });
            view.addOnLayoutChangeListener(r2);
        } else {
            oVar.resumeWith(Result.constructor-impl(view));
        }
        Object objY = oVar.y();
        if (objY == a.f()) {
            f.c(cVar);
        }
        return objY;
    }

    public static final boolean belongTo(View view, ViewGroup viewGroup) {
        p.g(view, "<this>");
        p.g(viewGroup, "parent");
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return p.b(parent, viewGroup) || belongTo((View) parent, viewGroup);
        }
        return false;
    }

    public static final void doOnLayout(View view, final l<? super View, s> lVar) {
        p.g(view, "<this>");
        p.g(lVar, "action");
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: io.bidmachine.util.ViewUtilsKt.doOnLayout.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    p.g(view2, "view");
                    view2.removeOnLayoutChangeListener(this);
                    lVar.invoke(view2);
                }
            });
        } else {
            lVar.invoke(view);
        }
    }

    public static final Activity findActivity(View view) {
        p.g(view, "<this>");
        View viewFindContentOrRootView = findContentOrRootView(view);
        Context context = viewFindContentOrRootView != null ? viewFindContentOrRootView.getContext() : null;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public static final View findContentOrRootView(View view) {
        p.g(view, "<this>");
        View view2 = null;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
        }
        return view2;
    }

    public static final <T extends View> T findViewByClassName(ViewGroup viewGroup, Class<T> cls) {
        T t;
        p.g(viewGroup, "<this>");
        p.g(cls, "viewClass");
        try {
            if (p.b(viewGroup.getClass(), cls)) {
                return viewGroup;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof ViewGroup) && (t = (T) findViewByClassName((ViewGroup) childAt, cls)) != null) {
                    return t;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Window findWindow(View view) {
        p.g(view, "<this>");
        Activity activityFindActivity = findActivity(view);
        if (activityFindActivity != null) {
            return activityFindActivity.getWindow();
        }
        return null;
    }

    public static final Rect getLocationInWindow(View view) {
        p.g(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return new Rect(iArr[0], iArr[1], view.getWidth() + iArr[0], view.getHeight() + iArr[1]);
    }

    public static final void hideViewSafely(final View view) {
        if (view == null) {
            return;
        }
        UiUtils.onUiThread(new SafeRunnable() { // from class: io.bidmachine.util.ViewUtilsKt.hideViewSafely.1
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) throws Throwable {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }

            public void onRun() {
                view.setVisibility(8);
            }
        });
    }

    public static final boolean isViewTransparent(View view) {
        p.g(view, "<this>");
        return view.getAlpha() == 0.0f;
    }

    public static final boolean isViewVisible(View view) {
        p.g(view, "<this>");
        return ViewUtils.isViewVisible(view.getVisibility());
    }

    public static final s removeFromParent(View view) {
        p.g(view, "<this>");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        viewGroup.removeView(view);
        return s.a;
    }

    public static final void setBackgroundColorSafely(View view, Integer num) {
        if (view == null || num == null) {
            return;
        }
        try {
            view.setBackgroundColor(num.intValue());
            s sVar = s.a;
        } catch (Throwable unused) {
        }
    }

    @RequiresApi(api = 30)
    public static final void setInsetsChanger(View view, int i) {
        p.g(view, "<this>");
        view.setOnApplyWindowInsetsListener(new cg.a(i));
    }

    public static /* synthetic */ void setInsetsChanger$default(View view, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout();
        }
        setInsetsChanger(view, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets setInsetsChanger$lambda$3(int i, View view, WindowInsets windowInsets) {
        p.g(view, "selfView");
        p.g(windowInsets, "windowInsets");
        Insets insetsA = x1.a(windowInsets, i);
        p.f(insetsA, "windowInsets.getInsets(typeInsets)");
        view.setPadding(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
        return windowInsets;
    }

    public static final void showViewSafely(final View view) {
        if (view == null) {
            return;
        }
        UiUtils.onUiThread(new SafeRunnable() { // from class: io.bidmachine.util.ViewUtilsKt.showViewSafely.1
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) throws Throwable {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }

            public void onRun() {
                view.setVisibility(0);
            }
        });
    }
}
