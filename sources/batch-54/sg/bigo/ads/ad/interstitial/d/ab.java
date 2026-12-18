package sg.bigo.ads.ad.interstitial.d;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ab extends w {
    public ab(@NonNull sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.a.m mVar) {
        super(cVar, mVar);
    }

    public final void a(AdCountDownButton adCountDownButton, ViewGroup viewGroup, sg.bigo.ads.ad.d.f.a aVar) {
        if (viewGroup == null) {
            return;
        }
        if (((sg.bigo.ads.ad.d.f) this).o == null) {
            ((sg.bigo.ads.ad.d.f) this).o = new sg.bigo.ads.ad.d.d();
        }
        ((sg.bigo.ads.ad.d.f) this).o.a();
        ((sg.bigo.ads.ad.d.f) this).o.a(viewGroup, m(), aVar);
    }
}
