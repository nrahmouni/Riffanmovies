package da;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* JADX INFO: compiled from: UIUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class j0 {
    public static j0 a;
    public static float b;
    public static float c;
    public static float d;

    public int b(int i) {
        return Math.round((i * c) / (1920.0f - d));
    }

    public int f(int i) {
        return Math.round((i * b) / 1080.0f);
    }

    public static j0 c(Context context) {
        if (a == null) {
            a = new j0(context);
        }
        return a;
    }

    public final int d(Context context) {
        return e(context, "com.android.internal.R$dimen", "system_bar_height", 48);
    }

    public j0(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (b == 0.0f || c == 0.0f) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            float fD = d(context);
            d = fD;
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            if (i > i2) {
                b = i2;
                c = i - fD;
            } else {
                b = i;
                c = i2 - fD;
            }
        }
    }

    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int e(Context context, String str, String str2, int i) {
        try {
            Class<?> cls = Class.forName(str);
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField(str2).get(cls.newInstance()).toString()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return i;
        }
    }
}
