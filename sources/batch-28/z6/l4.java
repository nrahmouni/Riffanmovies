package z6;

import android.content.Context;
import android.content.Intent;
import com.inmobi.media.ac;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class l4 implements Runnable {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ Context b;

    public /* synthetic */ l4(Intent intent, Context context) {
        this.a = intent;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ac.a(this.a, this.b);
    }
}
