package s;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import chuangyuan.ycj.videolibrary.R;

/* JADX INFO: compiled from: ToastUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d {
    public static int a = (int) (((double) (f.getContext().getResources().getDisplayMetrics().density * 64.0f)) + 0.5d);
    public static int b = 301989888;
    public static int c = -1;
    public static int d = 301989888;
    public static Handler e = new Handler(Looper.getMainLooper());

    public static void a(CharSequence charSequence) {
        View viewInflate = LayoutInflater.from(f.getContext()).inflate(R.layout.toast_text_layout, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.tv_message)).setText(charSequence);
        Toast toast = new Toast(f.getContext());
        toast.setGravity(17, 0, 0);
        toast.setDuration(0);
        toast.setView(viewInflate);
        toast.show();
    }
}
