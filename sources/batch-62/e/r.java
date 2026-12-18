package e;

import android.app.Activity;
import com.inmobi.ads.InMobiNative;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: InmobiWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class r implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ k b;

    /* JADX INFO: compiled from: InmobiWorldNative.java */
    public class a implements IComCallback {
        public a() {
        }

        public final void onFailed(int i2, String str) {
            r.this.b.B(str);
        }

        public final void onSuccess() {
            r rVar = r.this;
            InMobiNative inMobiNative = new InMobiNative(rVar.a, k.X(rVar.b), new k.a(r.this.b, 0));
            inMobiNative.load();
            k.Z(r.this.b).add(inMobiNative);
        }
    }

    public r(k kVar, Activity activity) {
        this.b = kVar;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a;
        k kVar = this.b;
        ILil.IL1Iii(activity, kVar.Q, kVar.P, new a());
    }
}
