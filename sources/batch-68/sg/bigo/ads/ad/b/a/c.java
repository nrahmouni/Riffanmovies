package sg.bigo.ads.ad.b.a;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import sg.bigo.ads.api.AdIconView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class c extends sg.bigo.ads.ad.b.c implements sg.bigo.ads.common.p.g {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f43w;
    public boolean x;

    public c(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.f43w = false;
        this.x = false;
    }

    public final void a(int i, @NonNull String str, String str2) {
        sg.bigo.ads.common.t.a.a(0, 3, "IconAds", "icon download fail, error=" + i + ", errorMsg=" + str);
        this.x = true;
    }

    public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
        sg.bigo.ads.common.t.a.a(0, 3, "IconAds", "icon download success, url = " + fVar.e);
        this.f43w = true;
    }

    public final void a(@NonNull sg.bigo.ads.api.b.d.a<NativeAd> aVar, int i) {
        aVar.a(this);
    }

    public final boolean a(@NonNull ViewGroup viewGroup, View view, int i) {
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        if (view != null && aVar != null) {
            view.setTag(1);
            if (sg.bigo.ads.ad.b.c.a(viewGroup, view)) {
                o.a aVarAu = aVar.au();
                if (aVarAu != null) {
                    String strC = aVarAu.c();
                    if (i.a.n().a(9) && URLUtil.isHttpUrl(strC)) {
                        sg.bigo.ads.core.d.b.a(aVar, 3000, 10220, "Invalid http url: ".concat(String.valueOf(strC)));
                    } else if (view instanceof ImageView) {
                        sg.bigo.ads.common.p.b bVar = new sg.bigo.ads.common.p.b((ImageView) view, (byte) 0);
                        bVar.a(this);
                        bVar.a(sg.bigo.ads.common.u.a.e.i(), aVarAu.c(), aVar.al());
                    } else if (view instanceof AdIconView) {
                        ((AdIconView) view).a(sg.bigo.ads.common.u.a.e.i(), aVarAu.c(), aVar.al(), this);
                    }
                }
                sg.bigo.ads.ad.b.a.a(viewGroup, view, i, this, ((sg.bigo.ads.ad.b.c) this).H);
                return true;
            }
        }
        return false;
    }
}
