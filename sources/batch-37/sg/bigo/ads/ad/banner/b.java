package sg.bigo.ads.ad.banner;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.Map;
import java.util.WeakHashMap;
import sg.bigo.ads.api.Ad;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    private static final Map<InterfaceC0015b, a> a = new WeakHashMap();

    public static final class a {
        public final long[] a;

        private a() {
            this.a = new long[9];
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.banner.b$b, reason: collision with other inner class name */
    public interface InterfaceC0015b {
    }

    public static <T extends Ad> long a(InterfaceC0015b interfaceC0015b, long j) {
        if (j == -1) {
            return -1L;
        }
        return j - j(interfaceC0015b).a[4];
    }

    public static <T extends Ad> void a(InterfaceC0015b interfaceC0015b) {
        a(interfaceC0015b, 0);
    }

    private static <T extends Ad> void a(InterfaceC0015b interfaceC0015b, int i) {
        j(interfaceC0015b).a[i] = SystemClock.elapsedRealtime();
    }

    public static <T extends Ad> void b(InterfaceC0015b interfaceC0015b) {
        a(interfaceC0015b, 1);
    }

    public static <T extends Ad> void c(InterfaceC0015b interfaceC0015b) {
        a(interfaceC0015b, 2);
    }

    public static <T extends Ad> void d(InterfaceC0015b interfaceC0015b) {
        a(interfaceC0015b, 3);
    }

    public static <T extends Ad> void e(InterfaceC0015b interfaceC0015b) {
        a(interfaceC0015b, 4);
    }

    public static <T extends Ad> void f(InterfaceC0015b interfaceC0015b) {
        a(interfaceC0015b, 5);
    }

    public static <T extends Ad> void g(InterfaceC0015b interfaceC0015b) {
        a(interfaceC0015b, 6);
    }

    public static <T extends Ad> void h(InterfaceC0015b interfaceC0015b) {
        a.remove(interfaceC0015b);
    }

    public static <T extends Ad> long i(InterfaceC0015b interfaceC0015b) {
        long[] jArr = j(interfaceC0015b).a;
        return jArr[6] - jArr[4];
    }

    @NonNull
    private static <T extends Ad> a j(InterfaceC0015b interfaceC0015b) {
        Map<InterfaceC0015b, a> map = a;
        a aVar = map.get(interfaceC0015b);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a((byte) 0);
        map.put(interfaceC0015b, aVar2);
        return aVar2;
    }
}
