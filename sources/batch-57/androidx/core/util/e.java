package androidx.core.util;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Predicate f68a;

    public /* synthetic */ e(Predicate predicate) {
        this.f68a = predicate;
    }

    public final boolean test(Object obj) {
        return Predicate.d(this.f68a, obj);
    }
}
