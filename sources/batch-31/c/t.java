package c;

import android.app.Activity;
import com.inmobi.ads.InMobiInterstitial;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: InmobiRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class t implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ h b;

    /* JADX INFO: compiled from: InmobiRewardVideo.java */
    public class a implements IComCallback {
        public a() {
        }

        public final void onFailed(int i, String str) {
            t.this.b.B(str);
        }

        public final void onSuccess() {
            h hVar = t.this.b;
            t tVar = t.this;
            h.P(hVar, new InMobiInterstitial(tVar.a, h.R(tVar.b), h.N(t.this.b)));
            h.O(t.this.b).load();
        }
    }

    public t(h hVar, Activity activity) {
        this.b = hVar;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a;
        h hVar = this.b;
        ILil.IL1Iii(activity, hVar.E, hVar.D, new a());
    }
}
