package com.inmobi.media;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class z4 implements E4 {
    public long a;

    public final boolean a(View view, View view2, int i, Object obj) {
        if (view2 == null || view2.getVisibility() != 0) {
            return false;
        }
        if ((view != null ? view.getParent() : null) == null || !view2.isShown()) {
            return false;
        }
        Ya ya = view2 instanceof Ya ? (Ya) view2 : null;
        if (ya == null) {
            return false;
        }
        if (ya.getPlacementType() != 1 && (ya.getHeight() <= 0 || ya.getWidth() <= 0)) {
            return false;
        }
        Rect rect = new Rect();
        if (!ya.getGlobalVisibleRect(rect)) {
            return false;
        }
        this.a = ((long) rect.height()) * ((long) rect.width());
        if (ya.getPlacementType() == 1) {
            ya.setConfiguredArea(ya.getHeight() * ya.getWidth());
        }
        if (ya.getArea() > 0) {
            return ((long) 100) * this.a >= ya.getConfiguredArea() * ((long) i);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00eb */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed */
    /* JADX WARN: Code duplicated, block: B:58:0x010c */
    /* JADX WARN: Code duplicated, block: B:59:0x010e */
    /* JADX WARN: Code duplicated, block: B:62:0x0113 */
    /* JADX WARN: Code duplicated, block: B:65:0x0118 */
    public final boolean a(View view, View view2, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        wh.p.g(view, "rootView");
        wh.p.g(view2, "adView");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        boolean z5 = viewGroup == null || a(viewGroup, view2, i);
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int iIndexOfChild = viewGroup.indexOfChild(view) + 1; iIndexOfChild < childCount; iIndexOfChild++) {
                View childAt = viewGroup.getChildAt(iIndexOfChild);
                wh.p.f(childAt, "getChildAt(...)");
                if (childAt.getVisibility() == 0) {
                    if (view2 instanceof Ya) {
                        if (!(childAt instanceof W6)) {
                            Ya ya = (Ya) view2;
                            Map friendlyViews = ya.getFriendlyViews();
                            if (!(friendlyViews != null ? friendlyViews.containsKey(childAt) : false)) {
                                Rect rect = new Rect();
                                view2.getGlobalVisibleRect(rect);
                                Rect rect2 = new Rect();
                                childAt.getGlobalVisibleRect(rect2);
                                Rect rect3 = new Rect();
                                boolean intersect = rect3.setIntersect(rect, rect2);
                                wh.p.g(rect, "<this>");
                                int i2 = (rect.bottom - rect.top) * (rect.right - rect.left);
                                wh.p.g(rect3, "<this>");
                                int i3 = i2 - ((rect3.bottom - rect3.top) * (rect3.right - rect3.left));
                                float configuredArea = (i / 100) * ya.getConfiguredArea();
                                if (intersect && i3 < configuredArea) {
                                    if (childAt.getAlpha() > 0.3f) {
                                        if (!(childAt instanceof ImageView) || ((ImageView) childAt).getDrawable() == null) {
                                            if (childAt.getBackground() instanceof ColorDrawable) {
                                                Drawable background = childAt.getBackground();
                                                wh.p.e(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                                                if (((ColorDrawable) background).getColor() == 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                            } else if (childAt.getBackground() == null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (childAt.getForeground() instanceof ColorDrawable) {
                                                Drawable foreground = childAt.getForeground();
                                                wh.p.e(foreground, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                                                if (((ColorDrawable) foreground).getColor() == 0) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                            } else if (childAt.getForeground() == null) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z3 && z4) {
                                                z2 = true;
                                            }
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    z = z2 ? false : true;
                                }
                            }
                        }
                    }
                    if (z) {
                        return false;
                    }
                }
            }
        }
        return z5;
    }
}
