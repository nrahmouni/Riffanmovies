package j3;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ CopyOnWriteArrayList a;
    public final /* synthetic */ d.b b;

    public /* synthetic */ r(CopyOnWriteArrayList copyOnWriteArrayList, d.b bVar) {
        this.a = copyOnWriteArrayList;
        this.b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.q(this.a, this.b);
    }
}
