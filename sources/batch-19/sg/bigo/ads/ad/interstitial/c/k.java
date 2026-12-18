package sg.bigo.ads.ad.interstitial.c;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.common.view.RoundedImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class k extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f71o;
    public RoundedImageView p;
    public TextView q;
    public View r;
    public RoundedImageView s;
    public RoundedImageView t;
    public Button u;

    public k(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, cVar2);
    }

    public final void a(double d) {
        if (d <= 3.0d) {
            TextView textView = ((a) this).l;
            if (textView != null) {
                textView.setTextColor(sg.bigo.ads.common.w.b.a(sg.bigo.ads.ad.interstitial.d.b, 0.6f));
                return;
            }
            return;
        }
        TextView textView2 = ((a) this).l;
        if (textView2 != null) {
            textView2.setTextColor(sg.bigo.ads.common.w.b.a(sg.bigo.ads.ad.interstitial.d.a, 0.6f));
        }
    }

    public void a(int i) {
        Button button = (Button) ((a) this).k.findViewById(R.id.inter_btn_cta);
        this.u = button;
        if (button != null) {
            float fA = sg.bigo.ads.common.utils.e.a(((a) this).k.getContext(), 8);
            this.u.setBackground(sg.bigo.ads.common.utils.d.a(fA, fA, fA, fA, null, i));
            sg.bigo.ads.ad.interstitial.d.a(this.u, sg.bigo.ads.common.w.b.a(i));
            l().a(this.u);
        }
    }

    public void a(int i, boolean z, boolean z2) {
        sg.bigo.ads.ad.b.a.a(this.s, 5);
        sg.bigo.ads.ad.b.a.a(this.t, 5);
        if (z) {
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.s, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.t, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            ViewGroup viewGroup = ((a) this).j;
            RoundedImageView roundedImageView = this.s;
            sg.bigo.ads.core.adview.h hVar = sg.bigo.ads.ad.interstitial.q.F;
            sg.bigo.ads.ad.b.a.a(viewGroup, roundedImageView, 4, hVar, 0);
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.t, 4, hVar, 0);
        }
        sg.bigo.ads.ad.b.a.a(((a) this).k, 9);
        if (z2) {
            sg.bigo.ads.ad.b.a.a(((a) this).j, ((a) this).k, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(((a) this).j, ((a) this).k, 4, sg.bigo.ads.ad.interstitial.q.F, 0);
        }
    }

    public final void a(final Runnable runnable) {
        super.a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.k.2
            @Override // java.lang.Runnable
            public final void run() {
                k.this.m();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    public void a(sg.bigo.ads.ad.interstitial.q qVar, @NonNull Rect rect) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.u.getLayoutParams();
        layoutParams.addRule(12, 0);
        layoutParams.addRule(3, this.r.getId());
        this.u.requestLayout();
        sg.bigo.ads.common.p pVarB = b(qVar);
        int iA = sg.bigo.ads.common.utils.e.a(this.r.getContext(), 16);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i = iA * 2;
        int i2 = iWidth - i;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.r.getLayoutParams();
        layoutParams2.addRule(2, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.s.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
        sg.bigo.ads.common.p pVarA = sg.bigo.ads.common.p.a(pVarB.b, pVarB.c, iWidth, iHeight - i);
        sg.bigo.ads.common.p pVarA2 = sg.bigo.ads.common.p.a(pVarB.b, pVarB.c, i2, iHeight);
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
        this.r.requestLayout();
        this.s.requestLayout();
        this.t.requestLayout();
    }

    public void d(final sg.bigo.ads.ad.interstitial.q qVar) {
        ViewGroup viewGroup = ((a) this).k;
        if (viewGroup == null) {
            return;
        }
        this.f71o = viewGroup.findViewById(R.id.inter_end_page);
        this.p = (RoundedImageView) ((a) this).k.findViewById(R.id.inter_icon);
        this.q = (TextView) ((a) this).k.findViewById(R.id.inter_title);
        l().a(this.p);
        l().a(this.q, null);
        this.r = ((a) this).k.findViewById(R.id.inter_end_page_image_layout);
        this.s = (RoundedImageView) ((a) this).k.findViewById(R.id.inter_end_page_image);
        this.t = (RoundedImageView) ((a) this).k.findViewById(R.id.inter_end_page_image_background);
        float fA = sg.bigo.ads.common.utils.e.a(this.s.getContext(), 8);
        this.s.setCornerRadius(fA);
        this.t.setCornerRadius(fA);
        this.t.setBackgroundColor(654311423);
        sg.bigo.ads.common.utils.u.a(this.r, new sg.bigo.ads.common.utils.u.a() { // from class: sg.bigo.ads.ad.interstitial.c.k.1
            public final void a(@NonNull Rect rect) {
                k.this.a(qVar, rect);
            }
        });
        a(f(qVar));
    }

    public final boolean d() {
        sg.bigo.ads.core.a.a aVar;
        sg.bigo.ads.ad.b.c cVar = ((sg.bigo.ads.ad.interstitial.u) this).f;
        if (cVar == null || (aVar = (sg.bigo.ads.core.a.a) cVar.f()) == null) {
            return true;
        }
        return aVar.aQ();
    }

    public final boolean f() {
        return true;
    }

    public int h() {
        return R.layout.bigo_ad_activity_interstitial_rich_video_end_18;
    }

    public final void i() {
        String strI = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) this).f.f()).i();
        TextView textView = (TextView) ((a) this).k.findViewById(R.id.inter_advertiser);
        if (TextUtils.isEmpty(strI)) {
            textView.setVisibility(8);
        } else {
            textView.setText(strI);
        }
    }

    @NonNull
    public sg.bigo.ads.ad.interstitial.b l() {
        return sg.bigo.ads.ad.interstitial.b.d;
    }

    public final void m() {
        if (this.u == null || !j()) {
            return;
        }
        sg.bigo.ads.ad.interstitial.c.e(this.u);
    }
}
