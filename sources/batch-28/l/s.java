package l;

import android.app.Activity;
import com.inmobi.ads.InMobiNative;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: InmobiNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class s implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ l b;

    /* JADX INFO: compiled from: InmobiNative.java */
    public class a implements IComCallback {
        public a() {
        }

        public final void onFailed(int i, String str) {
            s.this.b.B(str);
        }

        public final void onSuccess() {
            s sVar = s.this;
            InMobiNative inMobiNative = new InMobiNative(sVar.a, l.M(sVar.b), new l.b(s.this.b, 0));
            inMobiNative.load();
            l.N(s.this.b).add(inMobiNative);
        }
    }

    public s(l lVar, Activity activity) {
        this.b = lVar;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a;
        l lVar = this.b;
        ILil.IL1Iii(activity, lVar.I, lVar.H, new a());
    }
}
