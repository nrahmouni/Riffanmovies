package e;

import com.yk.e.adview.WorldNativeView;
import com.yk.e.callBack.MainWdNativeAdCallback;

/* JADX INFO: compiled from: MainWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class v implements WorldNativeView.ILil {
    public final /* synthetic */ s a;

    public v(s sVar) {
        this.a = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        MainWdNativeAdCallback mainWdNativeAdCallback = this.a.K;
        if (mainWdNativeAdCallback != null) {
            mainWdNativeAdCallback.onAdClick();
        }
    }

    public final void c() {
        s sVar = this.a;
        sVar.K.onAdShow(aj.l.f(null, ((j.d) sVar).e));
        this.a.w(new Runnable() { // from class: e.u
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
    }
}
