package ih;

import io.bidmachine.media3.exoplayer.dash.manifest.BaseUrl;

/* JADX INFO: compiled from: UnsignedJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class t {
    public static final int a(int i2, int i4) {
        return wh.p.i(i2 ^ BaseUrl.PRIORITY_UNSET, i4 ^ BaseUrl.PRIORITY_UNSET);
    }

    public static final int b(long j, long j2) {
        return wh.p.j(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    public static final String c(long j, int i2) {
        if (j >= 0) {
            String string = Long.toString(j, fi.a.a(i2));
            wh.p.f(string, "toString(...)");
            return string;
        }
        long j2 = i2;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, fi.a.a(i2));
        wh.p.f(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j4, fi.a.a(i2));
        wh.p.f(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }
}
