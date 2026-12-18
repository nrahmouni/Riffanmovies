package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class dY {
    private static int EO(View view, int i) {
        if (i == 3) {
            return BS.Cc(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static boolean IlO(View view, int i) {
        float fIlO = IlO(view);
        return fIlO > 0.0f && fIlO >= ((float) i) / 100.0f;
    }

    private static boolean MY(View view) {
        return view != null && view.isShown();
    }

    public static float IlO(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect)) {
                        return -1.0f;
                    }
                    long jHeight = ((long) rect.height()) * ((long) rect.width());
                    long height = ((long) view.getHeight()) * ((long) view.getWidth());
                    if (height <= 0) {
                        return -1.0f;
                    }
                    return jHeight / height;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static int MY(View view, int i) {
        if (i == 3) {
            return (int) (((double) BS.EO(view.getContext().getApplicationContext())) * 0.7d);
        }
        return 20;
    }

    private static int MY(View view, int i, int i2, boolean z) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!MY(view)) {
            return 1;
        }
        if (IlO(view, i2, z)) {
            return !IlO(view, i) ? 3 : 0;
        }
        return 6;
    }

    private static boolean IlO(View view, int i, boolean z) {
        int iMY = MY(view, i);
        int iEO = EO(view, i);
        if (i == 1 && z) {
            return view.getWidth() > 0 && view.getHeight() > 0;
        }
        return view.getWidth() >= iMY && view.getHeight() >= iEO;
    }

    public static boolean IlO(View view, int i, int i2, boolean z) {
        try {
            if (i2 == 1) {
                while (view != null) {
                    if (view.getVisibility() != 0) {
                        return false;
                    }
                    if ((view instanceof com.bytedance.sdk.openadsdk.core.lEW.xF) || (view instanceof com.bytedance.sdk.openadsdk.core.EO.tV)) {
                        break;
                    }
                    view = (View) view.getParent();
                }
                if (z) {
                    i = 0;
                }
            }
            if (MY(view, i, i2, z) == 0) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
        }
    }
}
