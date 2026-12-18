package sg.bigo.ads.ad.interstitial.c;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.api.AdTag;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a extends sg.bigo.ads.ad.interstitial.u {
    public final int h;
    public final sg.bigo.ads.ad.interstitial.f i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewGroup f53j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewGroup f54k;

    @Nullable
    public TextView l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final sg.bigo.ads.ad.interstitial.e.c f55m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ValueCallback<Double> f56n;

    public a(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, mVar);
        this.f56n = new ValueCallback<Double>() { // from class: sg.bigo.ads.ad.interstitial.c.a.1
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Double d) {
                Double d2 = d;
                if (d2 != null) {
                    a.this.a(d2.doubleValue());
                }
            }
        };
        this.h = i;
        sg.bigo.ads.api.core.c cVarF = cVar.f();
        this.i = new sg.bigo.ads.ad.interstitial.f(mVar.a("endpage.gp_element"), 0, cVarF != null ? cVarF.n() : kf.b.ANONYMOUS_REGION_ID);
        this.f55m = cVar2;
    }

    public static int a(@Nullable sg.bigo.ads.api.a.m mVar) {
        return sg.bigo.ads.ad.interstitial.d.a.a(mVar, "endpage.webview_layout");
    }

    @Nullable
    public static a a(@NonNull sg.bigo.ads.ad.b.c cVar, @Nullable sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.multi_img.b bVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2, boolean z) {
        if (mVar == null || z) {
            return null;
        }
        int iA = mVar.a("endpage.ad_component_layout");
        switch (iA) {
            case AdTag.DESCRIPTION /* 6 */:
                if (bVar == null) {
                    return null;
                }
                return new s(cVar, iA, mVar, bVar, cVar2);
            case AdTag.CALL_TO_ACTION /* 7 */:
                if (bVar == null) {
                    return null;
                }
                return new t(cVar, iA, mVar, bVar, cVar2);
            case 8:
                if (bVar == null) {
                    return null;
                }
                return new u(cVar, iA, mVar, bVar, cVar2);
            case 9:
                if (bVar == null) {
                    return null;
                }
                return new v(cVar, iA, mVar, bVar, cVar2);
            case 10:
                if (bVar == null) {
                    return null;
                }
                return new c(cVar, iA, mVar, bVar, cVar2);
            case AdTag.NATIVE_AD_VIEW /* 11 */:
                if (bVar == null) {
                    return null;
                }
                return new d(cVar, iA, mVar, bVar, cVar2);
            case AdTag.CLICK_GUIDE /* 12 */:
                if (bVar == null) {
                    return null;
                }
                return new e(cVar, iA, mVar, bVar, cVar2);
            case AdTag.PLAYABLE /* 13 */:
                if (bVar == null) {
                    return null;
                }
                return new f(cVar, iA, mVar, bVar, cVar2);
            case AdTag.SLIDE /* 14 */:
                return new g(cVar, iA, mVar, cVar2);
            case 15:
                return new h(cVar, iA, mVar, cVar2);
            case 16:
                return new i(cVar, iA, mVar, cVar2);
            case AdTag.LAYER_CTA_ICON /* 17 */:
                return new j(cVar, iA, mVar, cVar2);
            case AdTag.AD_COMPONENT_BLANK_AREA /* 18 */:
                return new k(cVar, iA, mVar, cVar2);
            case AdTag.PLAYABLE_BLANK_AREA /* 19 */:
                return new l(cVar, iA, mVar, cVar2);
            case AdTag.COMPANION_BLANK_AREA /* 20 */:
                return new m(cVar, iA, mVar, cVar2);
            case 21:
                return new n(cVar, iA, mVar, cVar2);
            case AdTag.AUTO_CLICK /* 22 */:
                return new o(cVar, iA, mVar, cVar2);
            case AdTag.DOUBLE_CHECK_CLICK_DIALOG /* 23 */:
                return new p(cVar, iA, mVar, cVar2);
            case AdTag.UP_AREA /* 24 */:
                return new q(cVar, iA, mVar, cVar2);
            case AdTag.BELOW_AREA /* 25 */:
                return new r(cVar, iA, mVar, cVar2);
            default:
                return null;
        }
    }

    public static boolean a(a aVar, sg.bigo.ads.api.a.m mVar) {
        if (aVar != null && aVar.d()) {
            return true;
        }
        if (mVar == null) {
            return false;
        }
        int iA = mVar.a("endpage.ad_component_layout");
        return iA == 3 || iA == 4;
    }

    public static int b(@Nullable sg.bigo.ads.api.a.m mVar) {
        return sg.bigo.ads.ad.interstitial.d.a.b(mVar, "endpage.webview_force_time");
    }

    public final View a(@NonNull sg.bigo.ads.ad.interstitial.q qVar, @NonNull ViewGroup viewGroup, int i) {
        if (viewGroup == null) {
            return this.f53j;
        }
        this.f53j = viewGroup;
        if (this.f54k == null) {
            ViewGroup viewGroup2 = (ViewGroup) sg.bigo.ads.common.utils.a.a(viewGroup.getContext(), h(), null, false);
            this.f54k = viewGroup2;
            this.f53j.addView(viewGroup2, new ViewGroup.LayoutParams(-1, -1));
        }
        this.l = (TextView) this.f54k.findViewById(R.id.inter_warning);
        d(qVar);
        a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.a.2
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                sg.bigo.ads.ad.interstitial.e.c cVar = aVar.f55m;
                if (cVar != null) {
                    cVar.a(aVar.f54k);
                }
            }
        });
        a(qVar, 1);
        ViewGroup viewGroup3 = this.f53j;
        ViewGroup viewGroup4 = this.f54k;
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.u) this).g;
        a(qVar, viewGroup3, viewGroup4, null, i, 4, mVar == null ? 0 : mVar.a("endpage.click_type"), new View[]{this.f54k});
        i();
        sg.bigo.ads.api.a.m mVar2 = ((sg.bigo.ads.ad.interstitial.u) this).g;
        int iA = mVar2 != null ? mVar2.a("endpage.click_type") : 0;
        sg.bigo.ads.api.a.m mVar3 = ((sg.bigo.ads.ad.interstitial.u) this).g;
        boolean z = mVar3 == null || mVar3.a("endpage.media_view_clickable_switch") == 1;
        sg.bigo.ads.api.a.m mVar4 = ((sg.bigo.ads.ad.interstitial.u) this).g;
        a(iA, z, mVar4 == null || mVar4.a("endpage.other_space_clickable_switch") == 1);
        sg.bigo.ads.ad.interstitial.u.a(qVar).e().a(this.f56n);
        return this.f54k;
    }

    public abstract void a(double d);

    public abstract void a(int i, boolean z, boolean z2);

    public void a(Runnable runnable) {
        sg.bigo.ads.ad.interstitial.c.a(this.f54k, this.f53j, runnable);
    }

    public void a(@NonNull sg.bigo.ads.ad.interstitial.q qVar, int i) {
    }

    public abstract void d(sg.bigo.ads.ad.interstitial.q qVar);

    public final int e() {
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.u) this).g;
        return sg.bigo.ads.ad.interstitial.multi_img.e.a(mVar != null ? mVar.a("endpage.mediaview_colour") : 3);
    }

    @NonNull
    public final Pair<Integer, Boolean> e(@NonNull sg.bigo.ads.ad.interstitial.q qVar) {
        return Pair.create(Integer.valueOf(f(qVar)), Boolean.valueOf(j()));
    }

    public final int f(@NonNull sg.bigo.ads.ad.interstitial.q qVar) {
        int i;
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.u) this).g;
        if (mVar == null) {
            return -16736769;
        }
        int iA = mVar.a("endpage.cta_color");
        return (iA == 3 && d() && (i = sg.bigo.ads.ad.interstitial.u.a(qVar).i) != 0) ? i : sg.bigo.ads.ad.interstitial.r.a(((sg.bigo.ads.ad.interstitial.u) this).f, iA, null);
    }

    public boolean g() {
        return false;
    }

    @LayoutRes
    public abstract int h();

    public void i() {
        String strI = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) this).f.f()).i();
        TextView textView = (TextView) this.f54k.findViewById(R.id.inter_advertiser);
        TextView textView2 = (TextView) this.f54k.findViewById(R.id.inter_ad_label);
        if (TextUtils.isEmpty(strI)) {
            textView.setVisibility(8);
        } else if (textView2 != null) {
            textView.setText(strI);
            textView.setPadding(sg.bigo.ads.common.utils.e.a(this.f54k.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView.getContext(), 1), sg.bigo.ads.common.utils.e.a(textView.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView.getContext(), 1));
            textView2.setText(R.string.bigo_ad_tag);
        }
    }

    public final boolean j() {
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.u) this).g;
        return mVar != null && mVar.c("endpage.is_cta_show_animation");
    }

    public final int k() {
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.u) this).g;
        return sg.bigo.ads.ad.interstitial.multi_img.e.a(mVar != null ? mVar.a("endpage.background_colour") : 1);
    }
}
