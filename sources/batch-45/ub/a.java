package ub;

import com.ironsource.fm;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoader;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ fm a;

    public /* synthetic */ a(fm fmVar) {
        this.a = fmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterstitialAdLoader.b(this.a);
    }
}
