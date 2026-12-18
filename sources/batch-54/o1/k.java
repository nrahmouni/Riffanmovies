package o1;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public /* synthetic */ k(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.f(this.a, this.b);
    }
}
