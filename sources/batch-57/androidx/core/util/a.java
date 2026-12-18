package androidx.core.util;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Predicate f65a;
    public final /* synthetic */ Predicate b;

    public /* synthetic */ a(Predicate predicate, Predicate predicate2) {
        this.f65a = predicate;
        this.b = predicate2;
    }

    public final boolean test(Object obj) {
        return Predicate.b(this.f65a, this.b, obj);
    }
}
