package xi;

import kotlin.Result;

/* JADX INFO: compiled from: CharArrayPool.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h {
    public static final h a = new h();
    public static final jh.i<char[]> b = new jh.i<>();
    public static int c;
    public static final int d;

    public final char[] b() {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) b.t();
            if (cArr != null) {
                c -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[128] : cArr;
    }

    static {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            wh.p.f(property, "getProperty(\"kotlinx.ser…lization.json.pool.size\")");
            obj = Result.constructor-impl(fi.x.q(property));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        d = num != null ? num.intValue() : 1048576;
    }

    public final void a(char[] cArr) {
        wh.p.g(cArr, "array");
        synchronized (this) {
            int i = c;
            if (cArr.length + i < d) {
                c = i + cArr.length;
                b.addLast(cArr);
            }
            ih.s sVar = ih.s.a;
        }
    }
}
