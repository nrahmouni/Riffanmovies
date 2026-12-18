package o1;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class r implements Callable {
    public final /* synthetic */ t.b a;

    public /* synthetic */ r(t.b bVar) {
        this.a = bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return t.d(this.a);
    }
}
