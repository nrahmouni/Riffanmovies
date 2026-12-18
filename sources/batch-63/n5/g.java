package n5;

import k5.l;

/* JADX INFO: compiled from: UnsignedBytes.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g {
    public static int b(byte b) {
        return b & 255;
    }

    public static byte a(long j2) {
        l.h((j2 >> 8) == 0, "out of range: %s", j2);
        return (byte) j2;
    }
}
