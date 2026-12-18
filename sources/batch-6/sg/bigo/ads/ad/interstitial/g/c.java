package sg.bigo.ads.ad.interstitial.g;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.q;
import sg.bigo.ads.ad.interstitial.u;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.common.p;
import sg.bigo.ads.common.utils.e;
import sg.bigo.ads.common.view.RoundedImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c extends a {
    public View s;
    public TextView t;
    public View u;
    public RoundedImageView v;

    public c(@NonNull sg.bigo.ads.ad.b.c cVar, @NonNull m mVar, @NonNull p pVar) {
        super(cVar, mVar, pVar);
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public void a(int i, boolean z, boolean z2) {
        super.a(i, z, z2);
        sg.bigo.ads.ad.b.a.a(this.v, 5);
        RoundedImageView roundedImageView = this.v;
        if (roundedImageView != null) {
            if (z) {
                sg.bigo.ads.ad.b.a.a(this.j, roundedImageView, 10, ((u) this).f, i);
            } else {
                sg.bigo.ads.ad.b.a.a(this.j, roundedImageView, 10, q.F, 0);
            }
        }
    }

    public void a(@NonNull q qVar, @NonNull Rect rect) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams.addRule(12, 0);
        layoutParams.addRule(3, this.u.getId());
        this.n.requestLayout();
        p pVarB = b(qVar);
        int iA = e.a(this.u.getContext(), 16);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i = iA * 2;
        int i2 = iWidth - i;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.u.getLayoutParams();
        layoutParams2.addRule(2, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.m.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.v.getLayoutParams();
        p pVarA = p.a(pVarB.b, pVarB.c, iWidth, iHeight - i);
        p pVarA2 = p.a(pVarB.b, pVarB.c, i2, iHeight);
        if (pVarA.a(pVarA2)) {
            layoutParams2.width = pVarA.b;
            layoutParams2.height = pVarA.c + i;
            marginLayoutParams.topMargin = iA;
            marginLayoutParams.bottomMargin = iA;
            marginLayoutParams2.leftMargin = iA;
            marginLayoutParams2.rightMargin = iA;
        } else {
            layoutParams2.width = pVarA2.b + i;
            layoutParams2.height = pVarA2.c;
            marginLayoutParams.leftMargin = iA;
            marginLayoutParams.rightMargin = iA;
            marginLayoutParams2.topMargin = iA;
            marginLayoutParams2.bottomMargin = iA;
        }
        this.m.requestLayout();
        this.v.requestLayout();
        this.u.requestLayout();
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public void d(@NonNull final q qVar) {
        ViewGroup viewGroup = this.k;
        if (viewGroup == null) {
            return;
        }
        this.s = viewGroup.findViewById(R.id.inter_click_guide_container);
        this.u = this.k.findViewById(R.id.inter_click_guide_image_layout);
        this.v = (RoundedImageView) this.k.findViewById(R.id.inter_click_guide_image_background);
        this.v.setCornerRadius(e.a(this.k.getContext(), 8));
        this.v.setBackgroundColor(654311423);
        sg.bigo.ads.common.utils.u.a(this.u, new sg.bigo.ads.common.utils.u.a() { // from class: sg.bigo.ads.ad.interstitial.g.c.1
            public final void a(@NonNull Rect rect) {
                c.this.a(qVar, rect);
            }
        });
        l().a(this.t, null);
    }

    public final boolean d() {
        sg.bigo.ads.core.a.a aVar;
        sg.bigo.ads.ad.b.c cVar = ((u) this).f;
        if (cVar == null || (aVar = (sg.bigo.ads.core.a.a) cVar.f()) == null) {
            return true;
        }
        return aVar.aQ();
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final void e(@NonNull q qVar) {
        super.e(qVar);
        RoundedImageView roundedImageView = this.m;
        if (roundedImageView != null) {
            roundedImageView.setCornerRadius(e.a(roundedImageView.getContext(), 8));
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public void f(@NonNull q qVar) {
        super.f(qVar);
        l().a(this.n);
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final boolean g() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public int h() {
        return R.layout.bigo_ad_view_click_guide_2;
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final void k() {
        super.k();
        l().a(this.f8l);
    }

    @NonNull
    public sg.bigo.ads.ad.interstitial.b l() {
        return sg.bigo.ads.ad.interstitial.b.d;
    }
}
