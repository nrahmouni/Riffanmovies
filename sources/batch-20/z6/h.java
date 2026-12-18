package z6;

import com.inmobi.media.C7;
import com.inmobi.media.md;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ C7 a;
    public final /* synthetic */ md b;

    public /* synthetic */ h(C7 c7, md mdVar) {
        this.a = c7;
        this.b = mdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7.a(this.a, this.b);
    }
}
