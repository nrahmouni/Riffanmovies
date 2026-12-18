package e2;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.instrument.InstrumentData;
import com.vungle.ads.internal.signals.SignalKey;
import d2.j;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: ANRDetector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {
    public static final b a = new b();
    public static final int b = Process.myUid();
    public static final ScheduledExecutorService c = Executors.newSingleThreadScheduledExecutor();
    public static String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Runnable f47e = new Runnable() { // from class: e2.a
        @Override // java.lang.Runnable
        public final void run() {
            b.b();
        }
    };

    public static final void b() {
        if (g2.a.d(b.class)) {
            return;
        }
        try {
            Object systemService = t.l().getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            c((ActivityManager) systemService);
        } catch (Exception unused) {
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }

    @VisibleForTesting
    public static final void c(ActivityManager activityManager) {
        if (g2.a.d(b.class) || activityManager == null) {
            return;
        }
        try {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState == null) {
                return;
            }
            for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == b) {
                    Thread thread = Looper.getMainLooper().getThread();
                    p.f(thread, "getMainLooper().thread");
                    String strG = j.g(thread);
                    if (!p.b(strG, d) && j.k(thread)) {
                        d = strG;
                        InstrumentData.a aVar = InstrumentData.a.a;
                        InstrumentData.a.a(processErrorStateInfo.shortMsg, strG).g();
                    }
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }

    @VisibleForTesting
    public static final void d() {
        if (g2.a.d(b.class)) {
            return;
        }
        try {
            c.scheduleAtFixedRate(f47e, 0L, SignalKey.TEMPLATE_SIGNAL, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }
}
