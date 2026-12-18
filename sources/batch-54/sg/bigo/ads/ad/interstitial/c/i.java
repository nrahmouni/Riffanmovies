package sg.bigo.ads.ad.interstitial.c;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.common.view.RoundedImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class i extends g {
    private View t;
    private RoundedImageView u;

    public i(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, cVar2);
    }

    public final void a(double d) {
    }

    public final void a(int i, boolean z, boolean z2) {
        sg.bigo.ads.ad.b.a.a(this.u, 5);
        if (z) {
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.u, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.u, 4, sg.bigo.ads.ad.interstitial.q.F, 0);
        }
        sg.bigo.ads.ad.b.a.a(this.t, 9);
        ViewGroup viewGroup = ((a) this).j;
        if (z2) {
            sg.bigo.ads.ad.b.a.a(viewGroup, this.t, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(viewGroup, this.t, 4, sg.bigo.ads.ad.interstitial.q.F, 0);
        }
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.u) this).g;
        boolean z3 = true;
        if (mVar != null && mVar.a("endpage.ad_component_clickable_switch") != 1) {
            z3 = false;
        }
        View view = ((g) this).o;
        if (view != null) {
            sg.bigo.ads.ad.b.a.a(view, 18);
            if (z3) {
                sg.bigo.ads.ad.b.a.a(((a) this).j, ((g) this).o, 8, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
            } else {
                sg.bigo.ads.ad.b.a.a(((a) this).j, ((g) this).o, 8, sg.bigo.ads.ad.interstitial.q.F, 0);
            }
        }
    }

    public final void a(final Runnable runnable) {
        b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.i.2
            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                i.this.m();
            }
        });
    }

    public final void d(final sg.bigo.ads.ad.interstitial.q qVar) {
        super.d(qVar);
        ViewGroup viewGroup = ((a) this).k;
        if (viewGroup == null) {
            return;
        }
        this.t = viewGroup.findViewById(R.id.inter_end_page_image_layout);
        this.u = (RoundedImageView) ((a) this).k.findViewById(R.id.inter_end_page_image);
        sg.bigo.ads.common.utils.u.a(this.t, new sg.bigo.ads.common.utils.u.a() { // from class: sg.bigo.ads.ad.interstitial.c.i.1
            public final void a(@NonNull Rect rect) {
                float fA;
                int i;
                int i2;
                sg.bigo.ads.common.p pVarB = i.this.b(qVar);
                int i3 = -1;
                if (pVarB.a(rect.width(), rect.height())) {
                    i2 = 0;
                    fA = 0.0f;
                    i = -1;
                } else {
                    int iA = sg.bigo.ads.common.utils.e.a(i.this.u.getContext(), 20);
                    int i4 = iA * 2;
                    sg.bigo.ads.common.p pVarA = sg.bigo.ads.common.p.a(pVarB.b, pVarB.c, rect.width() - i4, rect.height() - i4);
                    i3 = pVarA.b;
                    int i5 = pVarA.c;
                    fA = sg.bigo.ads.common.utils.e.a(i.this.u.getContext(), 8);
                    i = i5;
                    i2 = iA;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i.this.u.getLayoutParams();
                marginLayoutParams.setMargins(i2, i2, i2, i2);
                marginLayoutParams.width = i3;
                marginLayoutParams.height = i;
                i.this.u.requestLayout();
                i.this.u.setCornerRadius(fA);
            }
        });
        TextView textView = ((a) this).l;
        if (textView != null) {
            sg.bigo.ads.ad.interstitial.d.a(textView, -1);
        }
    }

    public final boolean d() {
        sg.bigo.ads.core.a.a aVar;
        sg.bigo.ads.ad.b.c cVar = ((sg.bigo.ads.ad.interstitial.u) this).f;
        if (cVar == null || (aVar = (sg.bigo.ads.core.a.a) cVar.f()) == null) {
            return true;
        }
        return aVar.aQ();
    }

    public final int h() {
        return R.layout.bigo_ad_activity_interstitial_rich_video_end_16_17;
    }

    public final void l() {
        View view = ((g) this).o;
        if (view != null) {
            view.setBackgroundColor(-1);
        }
    }
}
