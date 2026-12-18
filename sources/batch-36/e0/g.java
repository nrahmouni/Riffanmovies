package e0;

import java.io.File;

/* JADX INFO: compiled from: TotalSizeLruDiskUsage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g extends e {
    public final long b;

    public boolean b(File file, long j2, int i) {
        return j2 <= this.b;
    }

    public g(long j2) {
        if (j2 > 0) {
            this.b = j2;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }
}
