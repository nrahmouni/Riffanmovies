package vd;

import io.bidmachine.media3.common.util.ListenerSet;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ CopyOnWriteArraySet a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ListenerSet.Event c;

    public /* synthetic */ a(CopyOnWriteArraySet copyOnWriteArraySet, int i, ListenerSet.Event event) {
        this.a = copyOnWriteArraySet;
        this.b = i;
        this.c = event;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenerSet.b(this.a, this.b, this.c);
    }
}
