package z6;

import android.content.Context;
import com.inmobi.media.N3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class o1 implements Runnable {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ Context b;

    public /* synthetic */ o1(Integer num, Context context) {
        this.a = num;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N3.a(this.a, this.b);
    }
}
