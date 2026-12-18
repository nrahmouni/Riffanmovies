package d;

import com.yk.e.adview.PauseInterstitialView;

/* JADX INFO: compiled from: PauseInterstitialView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PauseInterstitialView b;

    public g(PauseInterstitialView pauseInterstitialView, int i) {
        this.b = pauseInterstitialView;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.l丨Li1LL.setText(String.valueOf(this.a - 1));
        PauseInterstitialView.IL1Iii(this.b, this.a - 1);
    }
}
