package bn;

import android.app.Activity;
import com.inmobi.ads.InMobiNative;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: InmobiPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ h b;

    /* JADX INFO: compiled from: InmobiPauseInterstitial.java */
    public class a implements IComCallback {
        public a() {
        }

        public final void onFailed(int i, String str) {
            m.this.b.B(str);
        }

        public final void onSuccess() {
            m mVar = m.this;
            InMobiNative inMobiNative = new InMobiNative(mVar.a, mVar.b.M, new h.b(m.this.b, 0));
            inMobiNative.load();
            m.this.b.G.add(inMobiNative);
        }
    }

    public m(h hVar, Activity activity) {
        this.b = hVar;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a;
        h hVar = this.b;
        ILil.IL1Iii(activity, hVar.L, hVar.K, new a());
    }
}
