package yc;

import android.app.Activity;
import com.inmobi.ads.InMobiInterstitial;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: InmobiInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class v implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ h b;

    /* JADX INFO: compiled from: InmobiInterstitial.java */
    public class a implements IComCallback {
        public a() {
        }

        public final void onFailed(int i, String str) {
            v.this.b.B(str);
        }

        public final void onSuccess() {
            h hVar = v.this.b;
            v vVar = v.this;
            h.Q(hVar, new InMobiInterstitial(vVar.a, h.S(vVar.b), h.O(v.this.b)));
            h.P(v.this.b).load();
        }
    }

    public v(h hVar, Activity activity) {
        this.b = hVar;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a;
        h hVar = this.b;
        ILil.IL1Iii(activity, hVar.F, hVar.E, new a());
    }
}
