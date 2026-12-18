package aj;

import android.os.Handler;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: GoogleADIDHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class q implements Runnable {
    public final /* synthetic */ Handler a;
    public final /* synthetic */ b.InterfaceC0001b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f24c;

    public q(b bVar, Handler handler, m mVar) {
        this.f24c = bVar;
        this.a = handler;
        this.b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.removeCallbacks(this);
        AdLog.d("getGoogleADID time out");
        b.b(this.f24c, false, "", this.b);
    }
}
