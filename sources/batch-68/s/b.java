package s;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ParamsCreator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class b {
    public int a;
    public int b;

    public int a() {
        int i = this.a;
        if (i >= 1400) {
            return 50;
        }
        if (i >= 1000) {
            return 48;
        }
        return i >= 700 ? 34 : 30;
    }

    public int b() {
        int i = this.a;
        if (i < 1400 && i < 1000) {
            return i >= 700 ? 8 : 5;
        }
        return 12;
    }

    public b(@NonNull Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.a = windowManager.getDefaultDisplay().getWidth();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.b = displayMetrics.densityDpi;
    }
}
