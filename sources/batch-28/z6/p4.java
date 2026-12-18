package z6;

import android.content.Context;
import com.inmobi.media.ca;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class p4 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ p4(Context context, boolean z) {
        this.a = context;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ca.a(this.a, this.b);
    }
}
