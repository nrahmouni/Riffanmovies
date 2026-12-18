package da;

import java.util.ArrayList;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;

/* JADX INFO: compiled from: CacheDataUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g {
    public static <T> List<T> d(String str, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        try {
            String strD = la.d.d(BaseApplication.getInstance());
            return !ak.o.b(strD) ? ka.a.e(BaseApplication.getInstance()).c(strD).b(str, cls) : arrayList;
        } catch (Exception unused) {
            return arrayList;
        }
    }

    public static boolean a(String str) {
        if (i0.a(str, i0.c()) > 600000) {
            return true;
        }
        return false;
    }

    public static boolean b(String str) {
        if (i0.a(str, i0.c()) > 21600000) {
            return true;
        }
        return false;
    }

    public static boolean c() {
        return l0.Z();
    }

    public static void e() {
        l0.r0(i0.c());
    }

    public static <T> void f(String str, List<T> list) {
        try {
            String strD = la.d.d(BaseApplication.getInstance());
            if (!ak.o.b(strD)) {
                ka.a.e(BaseApplication.getInstance()).c(strD).d(str, list);
            }
        } catch (Exception unused) {
        }
    }

    public static void g() {
        l0.B0(i0.c());
    }

    public static void h(boolean z) {
        l0.C0(z);
    }
}
