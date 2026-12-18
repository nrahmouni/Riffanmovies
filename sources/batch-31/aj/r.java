package aj;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.yk.e.util.AdLog;
import java.io.IOException;

/* JADX INFO: compiled from: GoogleADIDHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class r implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ b.InterfaceC0001b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Handler f25c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f26d;
    public final /* synthetic */ b e;

    public r(b bVar, Context context, m mVar, Handler handler, q qVar) {
        this.e = bVar;
        this.a = context;
        this.b = mVar;
        this.f25c = handler;
        this.f26d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                try {
                    try {
                        try {
                            b.b(this.e, true, AdvertisingIdClient.getAdvertisingIdInfo(this.a).getId(), this.b);
                        } catch (Exception e) {
                            AdLog.e(e.getMessage(), e);
                            b.b(this.e, false, "", this.b);
                        }
                    } catch (IllegalStateException e2) {
                        AdLog.e(e2.getMessage(), e2);
                        b.b(this.e, false, "", this.b);
                    }
                } catch (GooglePlayServicesRepairableException e3) {
                    AdLog.e(e3.getMessage(), e3);
                    b.b(this.e, false, "", this.b);
                }
            } catch (GooglePlayServicesNotAvailableException e4) {
                AdLog.e(e4.getMessage(), e4);
                b.b(this.e, false, "", this.b);
            } catch (IOException e5) {
                AdLog.e(e5.getMessage(), e5);
                b.b(this.e, false, "", this.b);
            }
        } finally {
            this.f25c.removeCallbacks(this.f26d);
        }
    }
}
