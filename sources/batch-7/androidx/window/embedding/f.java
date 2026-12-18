package androidx.window.embedding;

import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ ExtensionEmbeddingBackend.SplitListenerWrapper a;
    public final /* synthetic */ List b;

    public /* synthetic */ f(ExtensionEmbeddingBackend.SplitListenerWrapper splitListenerWrapper, List list) {
        this.a = splitListenerWrapper;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExtensionEmbeddingBackend.SplitListenerWrapper.a(this.a, this.b);
    }
}
