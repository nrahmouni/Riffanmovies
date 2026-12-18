package sg.bigo.ads.common.f;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a {
    private static final a e = new a();
    public boolean a = true;
    public long b;
    public long c;
    public InterfaceC0029a d;

    /* JADX INFO: renamed from: sg.bigo.ads.common.f.a$a, reason: collision with other inner class name */
    public interface InterfaceC0029a {
        void a(long j2, long j4);

        void a(boolean z, long j2, long j4, long j5);
    }

    private a() {
        b();
    }

    public static a a() {
        return e;
    }

    public final void b() {
        this.b = SystemClock.elapsedRealtime();
        this.c = System.currentTimeMillis();
    }

    public final boolean c() {
        return this.b > 0;
    }
}
