package sg.bigo.ads.ad.interstitial.c;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.multi_img.view.IconListView;
import sg.bigo.ads.common.view.RoundedImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class l extends k {
    private TextView v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f45w;
    private IconListView x;

    public l(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, cVar2);
    }

    public final void a(int i) {
        super.a(i);
        sg.bigo.ads.ad.interstitial.b.a.a(((k) this).u);
        ViewGroup viewGroup = ((a) this).k;
        if (viewGroup != null) {
            TextView textView = (TextView) viewGroup.findViewById(R.id.inter_company);
            this.v = textView;
            if (textView != null) {
                textView.setTextColor(i);
            }
        }
    }

    public final void a(int i, boolean z, boolean z2) {
        sg.bigo.ads.ad.b.a.a(((k) this).s, 5);
        sg.bigo.ads.ad.b.a.a(((k) this).t, 5);
        if (z) {
            sg.bigo.ads.ad.b.a.a(((a) this).j, ((k) this).s, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
            sg.bigo.ads.ad.b.a.a(((a) this).j, ((k) this).t, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            ViewGroup viewGroup = ((a) this).j;
            RoundedImageView roundedImageView = ((k) this).s;
            sg.bigo.ads.core.adview.h hVar = sg.bigo.ads.ad.interstitial.q.F;
            sg.bigo.ads.ad.b.a.a(viewGroup, roundedImageView, 4, hVar, 0);
            sg.bigo.ads.ad.b.a.a(((a) this).j, ((k) this).t, 4, hVar, 0);
        }
        sg.bigo.ads.ad.b.a.a(((a) this).k, 9);
        ViewGroup viewGroup2 = ((a) this).j;
        if (z2) {
            sg.bigo.ads.ad.b.a.a(viewGroup2, ((a) this).k, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(viewGroup2, ((a) this).k, 4, sg.bigo.ads.ad.interstitial.q.F, 0);
        }
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.u) this).g;
        boolean z4 = true;
        if (mVar != null && mVar.a("endpage.ad_component_clickable_switch") != 1) {
            z4 = false;
        }
        View view = ((k) this).o;
        if (view != null) {
            sg.bigo.ads.ad.b.a.a(view, 18);
            ViewGroup viewGroup3 = ((a) this).j;
            if (z4) {
                sg.bigo.ads.ad.b.a.a(viewGroup3, ((k) this).o, 8, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
            } else {
                sg.bigo.ads.ad.b.a.a(viewGroup3, ((k) this).o, 8, sg.bigo.ads.ad.interstitial.q.F, 0);
            }
        }
        IconListView iconListView = this.x;
        if (iconListView != null) {
            List items = iconListView.getItems();
            for (int i3 = 0; items != null && i3 < items.size(); i3++) {
                IconListView.a aVar = (IconListView.a) items.get(i3);
                sg.bigo.ads.ad.b.a.a(aVar.d, 26);
                sg.bigo.ads.ad.b.a.a(((a) this).j, aVar.d, 8, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
                sg.bigo.ads.ad.b.a.a(aVar.g, 26);
                sg.bigo.ads.ad.b.a.a(((a) this).j, aVar.g, 8, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
            }
        }
    }

    public final void a(sg.bigo.ads.ad.interstitial.q qVar, @NonNull Rect rect) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams.addRule(3, ((k) this).r.getId());
        layoutParams.addRule(2, 0);
        this.x.requestLayout();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ((k) this).u.getLayoutParams();
        layoutParams2.addRule(12, 0);
        layoutParams2.addRule(3, (sg.bigo.ads.common.utils.k.a(this.x.getItems()) ? ((k) this).r : this.x).getId());
        ((k) this).u.requestLayout();
        sg.bigo.ads.common.p pVarB = b(qVar);
        int iA = sg.bigo.ads.common.utils.e.a(((k) this).r.getContext(), 16);
        int iWidth = rect.width();
        int iHeight = rect.height();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) ((k) this).r.getLayoutParams();
        layoutParams3.addRule(2, 0);
        int i = sg.bigo.ads.common.p.b(pVarB.b, pVarB.c, iWidth).c;
        if (i <= iHeight) {
            layoutParams3.height = i;
        } else {
            int i3 = iA * 2;
            layoutParams3.height = sg.bigo.ads.common.p.a(pVarB.b, pVarB.c, iWidth - i3, iHeight - i3).c + i3;
            ((ViewGroup.MarginLayoutParams) ((k) this).s.getLayoutParams()).setMargins(iA, iA, iA, iA);
            ((k) this).s.requestLayout();
        }
        ((k) this).r.requestLayout();
    }

    public final void d(sg.bigo.ads.ad.interstitial.q qVar) {
        IconListView iconListView;
        int i;
        super.d(qVar);
        ViewGroup viewGroup = ((a) this).k;
        if (viewGroup == null) {
            return;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.inter_description);
        this.f45w = textView;
        sg.bigo.ads.ad.interstitial.b bVar = sg.bigo.ads.ad.interstitial.b.a;
        bVar.a(null, textView);
        IconListView iconListView2 = (IconListView) ((a) this).k.findViewById(R.id.inter_download_msg);
        this.x = iconListView2;
        iconListView2.a(((a) this).i);
        if (sg.bigo.ads.common.utils.k.a(this.x.getItems())) {
            iconListView = this.x;
            i = 8;
        } else {
            iconListView = this.x;
            i = 0;
        }
        iconListView.setVisibility(i);
        int iA = sg.bigo.ads.common.utils.e.a(((a) this).k.getContext(), 16);
        View view = ((k) this).o;
        if (view != null) {
            float f = iA;
            view.setBackground(sg.bigo.ads.common.utils.d.a(f, f, f, f, null, -1));
            bVar.b(((k) this).o);
        }
        a(qVar, ((k) this).t);
    }

    public final int h() {
        return R.layout.bigo_ad_activity_interstitial_rich_video_end_19;
    }

    @NonNull
    public final sg.bigo.ads.ad.interstitial.b l() {
        return sg.bigo.ads.ad.interstitial.b.a;
    }
}
