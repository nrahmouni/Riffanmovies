package androidx.work;

import androidx.annotation.RequiresApi;
import androidx.core.view.MotionEventCompat;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import wh.p;

/* JADX INFO: compiled from: PeriodicWorkRequest.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class PeriodicWorkRequestKt {
    public static final /* synthetic */ <W extends ListenableWorker> PeriodicWorkRequest.Builder PeriodicWorkRequestBuilder(long j2, TimeUnit timeUnit) {
        p.g(timeUnit, "repeatIntervalTimeUnit");
        p.m(4, "W");
        return new PeriodicWorkRequest.Builder(ListenableWorker.class, j2, timeUnit);
    }

    @RequiresApi(MotionEventCompat.AXIS_SCROLL)
    public static final /* synthetic */ <W extends ListenableWorker> PeriodicWorkRequest.Builder PeriodicWorkRequestBuilder(Duration duration) {
        p.g(duration, "repeatInterval");
        p.m(4, "W");
        return new PeriodicWorkRequest.Builder(ListenableWorker.class, duration);
    }

    public static final /* synthetic */ <W extends ListenableWorker> PeriodicWorkRequest.Builder PeriodicWorkRequestBuilder(long j2, TimeUnit timeUnit, long j3, TimeUnit timeUnit2) {
        p.g(timeUnit, "repeatIntervalTimeUnit");
        p.g(timeUnit2, "flexTimeIntervalUnit");
        p.m(4, "W");
        return new PeriodicWorkRequest.Builder(ListenableWorker.class, j2, timeUnit, j3, timeUnit2);
    }

    @RequiresApi(MotionEventCompat.AXIS_SCROLL)
    public static final /* synthetic */ <W extends ListenableWorker> PeriodicWorkRequest.Builder PeriodicWorkRequestBuilder(Duration duration, Duration duration2) {
        p.g(duration, "repeatInterval");
        p.g(duration2, "flexTimeInterval");
        p.m(4, "W");
        return new PeriodicWorkRequest.Builder(ListenableWorker.class, duration, duration2);
    }
}
