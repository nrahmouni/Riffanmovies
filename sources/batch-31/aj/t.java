package aj;

import android.app.Activity;

/* JADX INFO: compiled from: ComUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class t implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l.a f28c;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        for (int i = 0; i < 1; i++) {
            int iE = l.e(this.b);
            if (iE != -1) {
                this.a.runOnUiThread(new n(this.f28c, iE));
                return;
            } else {
                if (i == 0) {
                    this.a.runOnUiThread(new n(this.f28c, iE));
                }
            }
        }
    }

    public t(Activity activity, String str, e eVar) {
        this.a = activity;
        this.b = str;
        this.f28c = eVar;
    }
}
