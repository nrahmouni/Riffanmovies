package y1;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import com.facebook.internal.j0;
import java.util.Set;
import jh.p0;
import jh.r;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: OnDeviceProcessingManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class c {
    public static final c a = new c();
    public static final Set<String> b = p0.f(new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});

    public static final boolean d() {
        if (g2.a.d(c.class)) {
            return false;
        }
        try {
            return (!t.z(t.l()) && !j0.U()) && RemoteServiceWrapper.b();
        } catch (Throwable th) {
            g2.a.b(th, c.class);
            return false;
        }
    }

    public static final void e(final String str, final AppEvent appEvent) {
        if (g2.a.d(c.class)) {
            return;
        }
        try {
            p.g(str, "applicationId");
            p.g(appEvent, "event");
            if (a.c(appEvent)) {
                t.t().execute(new Runnable() { // from class: y1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.f(str, appEvent);
                    }
                });
            }
        } catch (Throwable th) {
            g2.a.b(th, c.class);
        }
    }

    public static final void f(String str, AppEvent appEvent) {
        if (g2.a.d(c.class)) {
            return;
        }
        try {
            p.g(str, "$applicationId");
            p.g(appEvent, "$event");
            RemoteServiceWrapper remoteServiceWrapper = RemoteServiceWrapper.a;
            RemoteServiceWrapper.c(str, r.b(appEvent));
        } catch (Throwable th) {
            g2.a.b(th, c.class);
        }
    }

    public static final void g(final String str, final String str2) {
        if (g2.a.d(c.class)) {
            return;
        }
        try {
            final Context contextL = t.l();
            if (contextL == null || str == null || str2 == null) {
                return;
            }
            t.t().execute(new Runnable() { // from class: y1.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.h(contextL, str2, str);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, c.class);
        }
    }

    public static final void h(Context context, String str, String str2) {
        if (g2.a.d(c.class)) {
            return;
        }
        try {
            p.g(context, "$context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            String strP = p.p(str2, "pingForOnDevice");
            if (sharedPreferences.getLong(strP, 0L) == 0) {
                RemoteServiceWrapper.e(str2);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(strP, System.currentTimeMillis());
                editorEdit.apply();
            }
        } catch (Throwable th) {
            g2.a.b(th, c.class);
        }
    }

    public final boolean c(AppEvent appEvent) {
        boolean z;
        if (g2.a.d(this)) {
            return false;
        }
        try {
            if (appEvent.isImplicit() && b.contains(appEvent.getName())) {
                z = true;
            } else {
                z = false;
            }
            if (!(!appEvent.isImplicit()) && !z) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }
}
