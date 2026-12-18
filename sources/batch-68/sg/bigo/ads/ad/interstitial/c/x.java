package sg.bigo.ads.ad.interstitial.c;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class x extends w {
    public x(@NonNull sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.a.m mVar) {
        super(cVar, mVar);
    }

    public final void d(ViewGroup viewGroup) {
        View viewFindViewById;
        super.d(viewGroup);
        if (!((w) this).k || viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.inter_btn_cta)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }
}
