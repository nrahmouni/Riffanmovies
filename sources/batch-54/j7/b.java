package j7;

import android.os.SystemClock;

/* JADX INFO: compiled from: DownloadSpeedMonitor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b implements t, s {
    public long a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f = 1000;

    public void reset() {
        this.e = 0;
        this.a = 0L;
    }

    public void c(int i) {
        this.f = i;
    }

    public void e(long j4) {
        if (this.d <= 0) {
            return;
        }
        long j5 = j4 - this.c;
        this.a = 0L;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.d;
        if (jUptimeMillis <= 0) {
            this.e = (int) j5;
        } else {
            this.e = (int) (j5 / jUptimeMillis);
        }
    }

    public void update(long j4) {
        if (this.f <= 0) {
            return;
        }
        boolean z = true;
        if (this.a != 0) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.a;
            if (jUptimeMillis >= this.f || (this.e == 0 && jUptimeMillis > 0)) {
                int i = (int) ((j4 - this.b) / jUptimeMillis);
                this.e = i;
                this.e = Math.max(0, i);
            } else {
                z = false;
            }
        }
        if (z) {
            this.b = j4;
            this.a = SystemClock.uptimeMillis();
        }
    }

    public void b(long j4) {
        this.d = SystemClock.uptimeMillis();
        this.c = j4;
    }
}
