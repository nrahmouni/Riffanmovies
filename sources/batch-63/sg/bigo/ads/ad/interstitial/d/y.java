package sg.bigo.ads.ad.interstitial.d;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class y extends w {
    public y(@NonNull sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.a.m mVar) {
        super(cVar, mVar);
    }

    public final sg.bigo.ads.common.utils.n e(final ViewGroup viewGroup) {
        final View viewFindViewById = viewGroup != null ? viewGroup.findViewById(R.id.inter_ad_info) : null;
        if (viewFindViewById == null) {
            return null;
        }
        sg.bigo.ads.api.a.m mVar = ((w) this).k;
        return new sg.bigo.ads.common.utils.n(mVar != null ? ((long) mVar.a("video_play_page.ad_component_show_time")) * 1000 : 0L) { // from class: sg.bigo.ads.ad.interstitial.d.y.1
            public final void a() {
                viewFindViewById.setVisibility(0);
                sg.bigo.ads.ad.interstitial.c.a(viewFindViewById, new sg.bigo.ads.common.utils.b.c());
                y.this.f(viewGroup);
            }

            public final void a(long j2) {
            }
        };
    }
}
