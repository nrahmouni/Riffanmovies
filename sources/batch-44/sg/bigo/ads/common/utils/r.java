package sg.bigo.ads.common.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class r {
    public static final r a = new r() { // from class: sg.bigo.ads.common.utils.r.1
        @Override // sg.bigo.ads.common.utils.r
        public final long a(int i) {
            return ((long) i) * 1000;
        }
    };
    public static final r b = new r() { // from class: sg.bigo.ads.common.utils.r.2
        @Override // sg.bigo.ads.common.utils.r
        public final long a(int i) {
            return ((long) i) * 60000;
        }
    };
    public static final r c = new r() { // from class: sg.bigo.ads.common.utils.r.3
        @Override // sg.bigo.ads.common.utils.r
        public final long a(int i) {
            return ((long) i) * 3600000;
        }
    };
    public static final r d = new r() { // from class: sg.bigo.ads.common.utils.r.4
        @Override // sg.bigo.ads.common.utils.r
        public final long a(int i) {
            return ((long) i) * 86400000;
        }
    };
    private static a e = null;
    private static long f = 1619452800L;

    public static class a {
        private final long a;
        private final long b = SystemClock.elapsedRealtime();

        public a(long j2) {
            this.a = j2;
        }

        public final long a() {
            return this.a + (SystemClock.elapsedRealtime() - this.b);
        }
    }

    private r() {
    }

    public /* synthetic */ r(byte b2) {
        this();
    }

    public static long a() {
        long jCurrentTimeMillis = System.currentTimeMillis() - sg.bigo.ads.common.x.a.e();
        if (jCurrentTimeMillis > 0) {
            return jCurrentTimeMillis;
        }
        sg.bigo.ads.common.x.a.f();
        return System.currentTimeMillis();
    }

    public static void a(long j2) {
        if (j2 < f) {
            return;
        }
        a aVar = new a(j2 * 1000);
        if (e == null) {
            e = aVar;
        } else if (aVar.a() > e.a()) {
            e = aVar;
        }
    }

    public static long b() {
        a aVar = e;
        return aVar == null ? System.currentTimeMillis() : aVar.a();
    }

    public long a(int i) {
        return i;
    }
}
