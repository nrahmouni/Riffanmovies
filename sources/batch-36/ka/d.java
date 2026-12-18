package ka;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: compiled from: ManagerRetriever.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d {
    public static final d b = new d();
    public volatile b a;

    public static d d() {
        return b;
    }

    public b b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a save or read on a null Context");
        }
        if (!(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return c((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return a((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                return b(((ContextWrapper) context).getBaseContext());
            }
        }
        return e(context);
    }

    public final b e(Context context) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = new b(context.getApplicationContext());
                }
            }
        }
        return this.a;
    }

    public b a(Activity activity) {
        return b(activity.getApplicationContext());
    }

    public b c(FragmentActivity fragmentActivity) {
        return b(fragmentActivity.getApplicationContext());
    }
}
