package androidx.core.view;

import android.content.ClipData;
import androidx.core.util.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Predicate f69a;

    public /* synthetic */ a(java.util.function.Predicate predicate) {
        this.f69a = predicate;
    }

    public final boolean test(Object obj) {
        return this.f69a.test((ClipData.Item) obj);
    }
}
