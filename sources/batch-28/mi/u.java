package mi;

import hi.x1;
import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class u {
    public static final boolean a = true;

    public static final v a(Throwable th, String str) throws Throwable {
        if (a) {
            return new v(th, str);
        }
        if (th != null) {
            throw th;
        }
        d();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ v b(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final boolean c(x1 x1Var) {
        return x1Var.r() instanceof v;
    }

    public static final x1 e(s sVar, List<? extends s> list) {
        try {
            return sVar.c(list);
        } catch (Throwable th) {
            return a(th, sVar.b());
        }
    }
}
