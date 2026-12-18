package androidx.window.embedding;

import android.view.WindowMetrics;
import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c implements Predicate {
    public final /* synthetic */ SplitRule a;

    public /* synthetic */ c(SplitRule splitRule) {
        this.a = splitRule;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.b(this.a, (WindowMetrics) obj);
    }
}
