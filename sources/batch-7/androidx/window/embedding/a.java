package androidx.window.embedding;

import android.util.Pair;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Predicate {
    public final /* synthetic */ EmbeddingAdapter a;
    public final /* synthetic */ Set b;

    public /* synthetic */ a(EmbeddingAdapter embeddingAdapter, Set set) {
        this.a = embeddingAdapter;
        this.b = set;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.c(this.a, this.b, (Pair) obj);
    }
}
