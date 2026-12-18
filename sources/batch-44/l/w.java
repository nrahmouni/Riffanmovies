package l;

import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.subad.NativeView;

/* JADX INFO: compiled from: MainNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class w implements NativeView.IL1Iii {
    public final /* synthetic */ t a;

    public w(t tVar) {
        this.a = tVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        MainNativeAdCallBack mainNativeAdCallBack = this.a.A;
        if (mainNativeAdCallBack != null) {
            mainNativeAdCallBack.onAdClick();
        }
    }

    public final void IL1Iii() {
        t tVar = this.a;
        tVar.A.onAdShow(aj.l.f(null, ((j.d) tVar).e));
        this.a.w(new Runnable() { // from class: l.v
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
    }
}
