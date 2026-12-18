package hi;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class x1 extends CoroutineDispatcher {
    public abstract x1 r();

    public CoroutineDispatcher limitedParallelism(int i) {
        mi.o.a(i);
        return this;
    }

    public String toString() {
        String strV = v();
        if (strV == null) {
            return k0.a(this) + '@' + k0.b(this);
        }
        return strV;
    }

    public final String v() {
        x1 x1VarR;
        x1 x1VarC = u0.c();
        if (this == x1VarC) {
            return "Dispatchers.Main";
        }
        try {
            x1VarR = x1VarC.r();
        } catch (UnsupportedOperationException unused) {
            x1VarR = null;
        }
        if (this != x1VarR) {
            return null;
        }
        return "Dispatchers.Main.immediate";
    }
}
