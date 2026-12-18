package r1;

import android.os.Bundle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ a(String str, Bundle bundle) {
        this.a = str;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.a(this.a, this.b);
    }
}
