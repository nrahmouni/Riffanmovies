package f;

import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.subad.NativeView;

/* JADX INFO: compiled from: MainBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g implements NativeView.IL1Iii {
    public final /* synthetic */ e a;

    public g(e eVar) {
        this.a = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        MainBannerCallBack mainBannerCallBack = this.a.C;
        if (mainBannerCallBack != null) {
            mainBannerCallBack.onAdClick();
        }
    }

    public final void IL1Iii() {
        e eVar = this.a;
        eVar.C.onAdShow(aj.l.f(null, ((j.d) eVar).e));
        this.a.w(new Runnable() { // from class: f.f
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
    }
}
