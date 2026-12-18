package androidx.core.content;

import androidx.core.util.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class o implements Predicate {
    public final /* synthetic */ Class a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Predicate f15b;

    public /* synthetic */ o(Class cls, Predicate predicate) {
        this.a = cls;
        this.f15b = predicate;
    }

    public final boolean test(Object obj) {
        return IntentSanitizer.Builder.p(this.a, this.f15b, obj);
    }
}
