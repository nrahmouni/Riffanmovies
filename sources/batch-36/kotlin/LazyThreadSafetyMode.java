package kotlin;

/* JADX INFO: compiled from: Lazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum LazyThreadSafetyMode {
    SYNCHRONIZED,
    PUBLICATION,
    NONE;

    public static final /* synthetic */ ph.a b = kotlin.enums.a.a(a());

    public static ph.a<LazyThreadSafetyMode> getEntries() {
        return b;
    }
}
