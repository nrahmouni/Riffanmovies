package zi;

import com.yk.e.callBack.MainThirdBannerCallBack;
import com.yk.e.subad.NativeView;

/* JADX INFO: compiled from: MainThirdBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d implements NativeView.IL1Iii {
    public final /* synthetic */ h a;

    public d(h hVar) {
        this.a = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        MainThirdBannerCallBack mainThirdBannerCallBack = this.a.D;
        if (mainThirdBannerCallBack != null) {
            mainThirdBannerCallBack.onAdClick();
        }
    }

    public final void IL1Iii() {
        h hVar = this.a;
        hVar.D.onAdShow(aj.l.f(null, ((j.d) hVar).e));
        this.a.w(new Runnable() { // from class: zi.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
    }
}
