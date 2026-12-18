package androidx.core.util;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Predicate f67a;
    public final /* synthetic */ Predicate b;

    public /* synthetic */ d(Predicate predicate, Predicate predicate2) {
        this.f67a = predicate;
        this.b = predicate2;
    }

    public final boolean test(Object obj) {
        return Predicate.c(this.f67a, this.b, obj);
    }
}
