package vi;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class n1<Array> {
    public abstract Array a();

    public abstract void b(int i);

    public abstract int d();

    public static /* synthetic */ void c(n1 n1Var, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
        }
        if ((i2 & 1) != 0) {
            i = n1Var.d() + 1;
        }
        n1Var.b(i);
    }
}
