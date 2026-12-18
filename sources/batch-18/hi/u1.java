package hi;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class u1 {
    public static final mi.d0 a = new mi.d0("COMPLETING_ALREADY");
    public static final mi.d0 b = new mi.d0("COMPLETING_WAITING_CHILDREN");
    public static final mi.d0 c = new mi.d0("COMPLETING_RETRY");
    public static final mi.d0 d = new mi.d0("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final mi.d0 f34e = new mi.d0("SEALED");
    public static final z0 f = new z0(false);
    public static final z0 g = new z0(true);

    public static final Object g(Object obj) {
        return obj instanceof h1 ? new i1((h1) obj) : obj;
    }

    public static final Object h(Object obj) {
        h1 h1Var;
        i1 i1Var = obj instanceof i1 ? (i1) obj : null;
        return (i1Var == null || (h1Var = i1Var.a) == null) ? obj : h1Var;
    }
}
