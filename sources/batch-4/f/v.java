package f;

import android.app.Activity;
import com.inmobi.ads.InMobiNative;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: InmobiBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ k b;

    /* JADX INFO: compiled from: InmobiBanner.java */
    public class a implements IComCallback {
        public a() {
        }

        public final void onFailed(int i, String str) {
            v.this.b.B(str);
        }

        public final void onSuccess() {
            v vVar = v.this;
            InMobiNative inMobiNative = new InMobiNative(vVar.a, k.O(vVar.b), new k.a(v.this.b, 0));
            inMobiNative.load();
            k.P(v.this.b).add(inMobiNative);
        }
    }

    public v(k kVar, Activity activity) {
        this.b = kVar;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a;
        k kVar = this.b;
        ILil.IL1Iii(activity, kVar.I, kVar.H, new a());
    }
}
