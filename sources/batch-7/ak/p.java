package ak;

import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import me.goldze.mvvmhabit.R;

/* JADX INFO: compiled from: ToastUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p {
    public static int a = 81;
    public static int b;
    public static WeakReference<View> g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f6c = (int) (((double) (r.a().getResources().getDisplayMetrics().density * 64.0f)) + 0.5d);
    public static int d = 301989888;
    public static int e = -1;
    public static int f = 301989888;
    public static Handler h = new Handler(Looper.getMainLooper());

    public static void c(CharSequence charSequence) {
        a(charSequence, 0);
    }

    public static void a(CharSequence charSequence, int i) {
        Toast toastMakeText;
        boolean z;
        View view;
        WeakReference<View> weakReference = g;
        if (weakReference == null || (view = weakReference.get()) == null) {
            toastMakeText = null;
            z = false;
        } else {
            toastMakeText = new Toast(r.a());
            toastMakeText.setView(view);
            toastMakeText.setDuration(i);
            z = true;
        }
        if (!z) {
            if (f != 301989888) {
                SpannableString spannableString = new SpannableString(charSequence);
                spannableString.setSpan(new ForegroundColorSpan(f), 0, spannableString.length(), 33);
                toastMakeText = Toast.makeText(r.a(), spannableString, i);
            } else {
                toastMakeText = Toast.makeText(r.a(), charSequence, i);
            }
        }
        View view2 = toastMakeText.getView();
        int i2 = e;
        if (i2 != -1) {
            view2.setBackgroundResource(i2);
        } else {
            int i3 = d;
            if (i3 != 301989888) {
                view2.setBackgroundColor(i3);
            }
        }
        toastMakeText.setGravity(a, b, f6c);
        toastMakeText.show();
    }

    public static void b(CharSequence charSequence) {
        View viewInflate = LayoutInflater.from(r.a()).inflate(R.layout.toast_text_layout, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.tv_message)).setText(charSequence);
        Toast toast = new Toast(r.a());
        toast.setGravity(17, 0, 0);
        toast.setDuration(0);
        toast.setView(viewInflate);
        toast.show();
    }
}
