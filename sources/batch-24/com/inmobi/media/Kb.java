package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebSettings;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.protobuf.CodedOutputStream;
import com.green.hand.library.R$styleable;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Kb {
    public static final Kb a = new Kb();
    public static Context b = null;
    public static String c = "";
    public static String d;
    public static final AtomicBoolean e;
    public static final ih.h f;
    public static boolean g;
    public static final ExecutorService h;
    public static int i;

    public static final String b() {
        return d;
    }

    public static /* synthetic */ void c() {
    }

    @VisibleForTesting(otherwise = 2)
    public static final void c(Context context) {
        b = context;
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void r() {
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.inmobi");
        p0.startActivity(p1);
    }

    public static final void u() {
        b = null;
        d = null;
        i = 0;
    }

    @VisibleForTesting(otherwise = 2)
    public final void a(int i2) {
        i = i2;
    }

    public final void s() {
        d = null;
        b = null;
        i = 3;
    }

    public final void t() {
        i = 2;
    }

    static {
        String simpleName = Kb.class.getSimpleName();
        e = new AtomicBoolean();
        f = kotlin.b.b(Jb.a);
        wh.p.f(simpleName, "TAG");
        h = Executors.newSingleThreadExecutor(new p5(simpleName));
    }

    public static final void a(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        h.submit(runnable);
    }

    public static final void b(boolean z) {
        g = z;
    }

    @VisibleForTesting(otherwise = 2)
    public static final void c(String str) {
        d = str;
    }

    public static final Context d() {
        return b;
    }

    public static final h7 f() {
        return (h7) f.getValue();
    }

    public static final String k() {
        if (c.length() == 0) {
            Context context = b;
            String str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            try {
                String defaultUserAgent = WebSettings.getDefaultUserAgent(context != null ? context.getApplicationContext() : null);
                wh.p.d(defaultUserAgent);
                str = defaultUserAgent;
                c = str;
            } catch (Exception e2) {
                try {
                    throw new Uc(e2.getMessage());
                } catch (Uc e3) {
                    wh.p.f("Kb", "TAG");
                    w5 w5Var = w5.a;
                    d2 d2Var = new d2(e3);
                    wh.p.g(d2Var, "event");
                    w5.d.a(d2Var);
                    try {
                        String property = System.getProperty("http.agent");
                        if (property != null) {
                            str = property;
                        }
                        wh.p.f("Kb", "TAG");
                    } catch (Exception e4) {
                        wh.p.f("Kb", "TAG");
                        wh.p.f("Kb", "TAG");
                        w5 w5Var2 = w5.a;
                        w5.d.a(c5.a(e4, "event"));
                    }
                } catch (Exception unused) {
                    wh.p.f("Kb", "TAG");
                }
            }
        }
        return c;
    }

    public static final boolean m() {
        return e.get();
    }

    public static final boolean o() {
        return g;
    }

    public static final boolean q() {
        return i == 2;
    }

    @WorkerThread
    public final String h() {
        Context context = b;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6 e6VarA = d6.a(context, "coppa_store");
        wh.p.g("im_accid", "key");
        return e6VarA.a.getString("im_accid", null);
    }

    public final int i() {
        return i;
    }

    public static final void a(boolean z) {
        e.set(z);
        if (z) {
            f().b(new b2(R$styleable.AppCompatTheme_switchStyle, 6, null));
        } else {
            f().b(new b2(R$styleable.AppCompatTheme_textAppearanceLargePopupMenu, 6, null));
        }
    }

    @UiThread
    public static final boolean b(Context context, String str) {
        wh.p.g(context, "context");
        wh.p.g(str, "accountId");
        i = 1;
        b = context.getApplicationContext();
        e.set(true);
        d = str;
        return true;
    }

    @WorkerThread
    public final void a(Context context) {
        wh.p.g(context, "context");
        try {
            s4.a(b(context));
        } catch (Exception unused) {
            wh.p.f("Kb", "TAG");
        }
    }

    public final File b(Context context) {
        return new File(context != null ? context.getFilesDir() : null, "im_cached_content");
    }

    @WorkerThread
    public final void b(String str) {
        wh.p.g(str, "primaryAccountId");
        Context context = b;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = e6.b;
            e6.a(d6.a(context, "coppa_store"), "im_accid", str, false, 4, null);
        }
    }

    @WorkerThread
    public final void a() {
        Context context = b;
        if (context != null) {
            File fileB = b(context);
            if (!fileB.mkdir() && !fileB.isDirectory()) {
                wh.p.f("Kb", "TAG");
            } else {
                wh.p.f("Kb", "TAG");
            }
        }
    }

    public final boolean a(Context context, String str) {
        if (context == null || str == null) {
            return false;
        }
        context.getPackageManager();
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), CodedOutputStream.DEFAULT_BUFFER_SIZE).requestedPermissions;
            if (strArr == null) {
                return false;
            }
            for (String str2 : strArr) {
                if (wh.p.b(str2, str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            wh.p.f("Kb", "TAG");
            return false;
        }
    }

    public static final void a(Context context, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        wh.p.g(activityLifecycleCallbacks, "lifecycleCallbacks");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.getApplication().unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            activity.getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public final void a(Context context, Intent intent) {
        wh.p.g(context, "context");
        wh.p.g(intent, "intent");
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    public final File a(String str) {
        wh.p.g(str, "key");
        a();
        File fileB = b(b);
        int length = str.length() / 2;
        String strSubstring = str.substring(0, length);
        wh.p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String strValueOf = String.valueOf(strSubstring.hashCode() & Integer.MAX_VALUE);
        StringBuilder sb = new StringBuilder();
        sb.append(strValueOf);
        String strSubstring2 = str.substring(length);
        wh.p.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring2.hashCode() & Integer.MAX_VALUE);
        return new File(fileB, sb.toString());
    }
}
