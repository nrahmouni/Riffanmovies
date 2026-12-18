package sg.bigo.ads.ad.interstitial.g;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.List;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.multi_img.view.IconListView;
import sg.bigo.ads.ad.interstitial.q;
import sg.bigo.ads.ad.interstitial.u;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.common.p;
import sg.bigo.ads.common.utils.e;
import sg.bigo.ads.common.utils.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends c {
    private TextView w;
    private TextView x;
    private IconListView y;

    public d(@NonNull sg.bigo.ads.ad.b.c cVar, @NonNull m mVar, p pVar) {
        super(cVar, mVar, pVar);
    }

    @Override // sg.bigo.ads.ad.interstitial.g.c, sg.bigo.ads.ad.interstitial.g.a
    public final void a(int i, boolean z, boolean z2) {
        super.a(i, z, z2);
        m mVar = ((u) this).g;
        boolean z3 = true;
        if (mVar != null && mVar.a("layer.ad_component_clickable_switch") != 1) {
            z3 = false;
        }
        View view = this.s;
        if (view != null) {
            sg.bigo.ads.ad.b.a.a(view, 18);
            ViewGroup viewGroup = this.j;
            if (z3) {
                sg.bigo.ads.ad.b.a.a(viewGroup, this.s, 8, ((u) this).f, i);
            } else {
                sg.bigo.ads.ad.b.a.a(viewGroup, this.s, 8, q.F, 0);
            }
        }
        IconListView iconListView = this.y;
        if (iconListView != null) {
            List<IconListView.a> items = iconListView.getItems();
            for (int i2 = 0; items != null && i2 < items.size(); i2++) {
                IconListView.a aVar = items.get(i2);
                sg.bigo.ads.ad.b.a.a(aVar.d, 26);
                sg.bigo.ads.ad.b.a.a(this.j, aVar.d, 8, ((u) this).f, i);
                sg.bigo.ads.ad.b.a.a(aVar.g, 26);
                sg.bigo.ads.ad.b.a.a(this.j, aVar.g, 8, ((u) this).f, i);
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.g.c
    public final void a(@NonNull q qVar, @NonNull Rect rect) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.y.getLayoutParams();
        layoutParams.addRule(3, this.u.getId());
        layoutParams.addRule(2, 0);
        this.y.requestLayout();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams2.addRule(12, 0);
        layoutParams2.addRule(3, (k.a(this.y.getItems()) ? this.u : this.y).getId());
        this.n.requestLayout();
        p pVarB = b(qVar);
        int iA = e.a(this.u.getContext(), 16);
        int iWidth = rect.width();
        int iHeight = rect.height();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.u.getLayoutParams();
        layoutParams3.addRule(2, 0);
        int i = p.b(pVarB.b, pVarB.c, iWidth).c;
        if (i <= iHeight) {
            layoutParams3.height = i;
        } else {
            int i2 = iA * 2;
            layoutParams3.height = p.a(pVarB.b, pVarB.c, iWidth - i2, iHeight - i2).c + i2;
            ((ViewGroup.MarginLayoutParams) this.m.getLayoutParams()).setMargins(iA, iA, iA, iA);
            this.m.requestLayout();
        }
        this.u.requestLayout();
    }

    @Override // sg.bigo.ads.ad.interstitial.g.c, sg.bigo.ads.ad.interstitial.g.a
    public final void d(@NonNull q qVar) {
        IconListView iconListView;
        int i;
        super.d(qVar);
        ViewGroup viewGroup = this.k;
        if (viewGroup == null) {
            return;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.inter_description);
        this.x = textView;
        sg.bigo.ads.ad.interstitial.b bVar = sg.bigo.ads.ad.interstitial.b.a;
        bVar.a(null, textView);
        IconListView iconListView2 = (IconListView) this.k.findViewById(R.id.inter_download_msg);
        this.y = iconListView2;
        iconListView2.a(this.i);
        if (k.a(this.y.getItems())) {
            iconListView = this.y;
            i = 8;
        } else {
            iconListView = this.y;
            i = 0;
        }
        iconListView.setVisibility(i);
        int iA = e.a(this.k.getContext(), 16);
        View view = this.s;
        if (view != null) {
            float f = iA;
            view.setBackground(sg.bigo.ads.common.utils.d.a(f, f, f, f, null, -1));
            bVar.b(this.s);
        }
        a(qVar, this.v);
    }

    @Override // sg.bigo.ads.ad.interstitial.g.c, sg.bigo.ads.ad.interstitial.g.a
    public final void f(@NonNull q qVar) {
        super.f(qVar);
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            TextView textView = (TextView) viewGroup.findViewById(R.id.inter_company);
            this.w = textView;
            if (textView != null) {
                textView.setTextColor(g(qVar));
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.g.c, sg.bigo.ads.ad.interstitial.g.a
    public final int h() {
        return R.layout.bigo_ad_view_click_guide_3;
    }

    @Override // sg.bigo.ads.ad.interstitial.g.c
    @NonNull
    public final sg.bigo.ads.ad.interstitial.b l() {
        return sg.bigo.ads.ad.interstitial.b.a;
    }
}
