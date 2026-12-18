package k5;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class k {
    public static final j a = b();

    /* JADX INFO: compiled from: Platform.java */
    public static final class b implements j {
        public b() {
        }
    }

    public static j b() {
        return new b();
    }

    public static boolean c(String str) {
        return str == null || str.isEmpty();
    }

    public static String a(String str) {
        if (c(str)) {
            return null;
        }
        return str;
    }
}
