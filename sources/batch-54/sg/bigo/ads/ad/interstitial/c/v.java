package sg.bigo.ads.ad.interstitial.c;

import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.List;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.multi_img.view.IconListView;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class v extends b {
    private ImageView A;
    private TextView B;
    private TextView C;
    private TextView D;
    private IconListView E;
    private RoundedFrameLayout F;
    private Button G;
    private boolean H;
    private RoundedFrameLayout w;
    private LinearLayout x;
    private LinearLayout y;
    private RoundedFrameLayout z;

    public v(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @NonNull sg.bigo.ads.ad.interstitial.multi_img.b bVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, bVar, cVar2);
        this.H = false;
    }

    public static /* synthetic */ boolean b(v vVar) {
        vVar.H = true;
        return true;
    }

    public final void a(int i, boolean z, boolean z2) {
        super.a(i, z, z2);
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.u) this).g;
        boolean z3 = true;
        if (mVar != null && mVar.a("endpage.ad_component_clickable_switch") != 1) {
            z3 = false;
        }
        if (z3) {
            sg.bigo.ads.ad.b.a.a(this.w, 18);
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.w, 8, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.w, 8, sg.bigo.ads.ad.interstitial.q.F, 0);
        }
        IconListView iconListView = this.E;
        if (iconListView != null) {
            List items = iconListView.getItems();
            for (int i2 = 0; items != null && i2 < items.size(); i2++) {
                IconListView.a aVar = (IconListView.a) items.get(i2);
                sg.bigo.ads.ad.b.a.a(aVar.d, 26);
                sg.bigo.ads.ad.b.a.a(((a) this).j, aVar.d, 8, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
                sg.bigo.ads.ad.b.a.a(aVar.g, 26);
                sg.bigo.ads.ad.b.a.a(((a) this).j, aVar.g, 8, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
            }
        }
    }

    public final void a(@NonNull sg.bigo.ads.ad.interstitial.q qVar, int i) {
        super.a(qVar, i);
        final int iA = sg.bigo.ads.common.utils.e.a(((a) this).k.getContext(), 16);
        final int iA2 = sg.bigo.ads.common.utils.e.a(((a) this).j.getContext(), 40);
        final int iA3 = sg.bigo.ads.common.utils.e.a(((a) this).k.getContext(), 72);
        final Pair pairE = e(qVar);
        if (((a) this).i != null) {
            final boolean[] zArr = {false, false};
            ((a) this).k.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.v.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (sg.bigo.ads.ad.c.a(((sg.bigo.ads.ad.interstitial.u) v.this).f)) {
                        return;
                    }
                    v.b(v.this);
                    TransitionSet transitionSet = new TransitionSet();
                    transitionSet.addTransition(new ChangeBounds());
                    transitionSet.addListener((Transition.TransitionListener) new sg.bigo.ads.common.h() { // from class: sg.bigo.ads.ad.interstitial.c.v.1.1
                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionEnd(Transition transition) {
                            v.this.n();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            zArr[0] = true;
                            RoundedFrameLayout roundedFrameLayout = v.this.F;
                            AnonymousClass1 anonymousClass2 = AnonymousClass1.this;
                            boolean[] zArr2 = zArr;
                            sg.bigo.ads.ad.interstitial.multi_img.e.a(roundedFrameLayout, zArr2[0], zArr2[1], ((Boolean) pairE.second).booleanValue());
                        }

                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionStart(final Transition transition) {
                            v.this.m();
                            sg.bigo.ads.common.w.b.a(v.this.x, -1, new sg.bigo.ads.common.w.b.a() { // from class: sg.bigo.ads.ad.interstitial.c.v.1.1.1
                                public final long a() {
                                    return transition.getDuration();
                                }
                            });
                            RoundedFrameLayout roundedFrameLayout = v.this.F;
                            Button button = v.this.G;
                            int iIntValue = ((Integer) pairE.first).intValue();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            sg.bigo.ads.ad.interstitial.multi_img.e.a(roundedFrameLayout, button, iIntValue, zArr, ((Boolean) pairE.second).booleanValue(), transition.getDuration());
                        }
                    });
                    TransitionManager.beginDelayedTransition(((a) v.this).k, transitionSet);
                    v.this.w.setCornerRadius(iA);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.this.y.getLayoutParams();
                    int i2 = iA;
                    marginLayoutParams.setMargins(i2, i2, i2, 0);
                    v.this.y.setLayoutParams(marginLayoutParams);
                    v.this.z.setCornerRadius(iA);
                    ViewGroup.LayoutParams layoutParams = v.this.A.getLayoutParams();
                    int i3 = iA3;
                    layoutParams.width = i3;
                    layoutParams.height = i3;
                    v.this.A.setLayoutParams(layoutParams);
                    v.this.C.setVisibility(0);
                    v.this.C.setTextColor(((Integer) pairE.first).intValue());
                    v.this.D.setTextSize(2, 12.0f);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) v.this.D.getLayoutParams();
                    marginLayoutParams2.topMargin = sg.bigo.ads.common.utils.e.a(((a) v.this).j.getContext(), 4);
                    v.this.D.setLayoutParams(marginLayoutParams2);
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) v.this.E.getLayoutParams();
                    marginLayoutParams3.topMargin = iA;
                    v.this.E.setLayoutParams(marginLayoutParams3);
                    if (sg.bigo.ads.common.utils.k.a((Collection) v.this.E.getItems())) {
                        v.this.E.setVisibility(8);
                    } else {
                        v.this.E.setVisibility(0);
                    }
                    v.this.y.removeView(v.this.F);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, iA2);
                    int i4 = iA;
                    layoutParams2.setMargins(i4, i4, i4, i4);
                    v.this.x.addView(v.this.F, layoutParams2);
                    v vVar = v.this;
                    ((b) vVar).o.a(vVar.B);
                    v vVar2 = v.this;
                    ((b) vVar2).o.a(vVar2.D);
                    v.this.B.setTextColor(sg.bigo.ads.ad.interstitial.d.b);
                    v.this.D.setTextColor(sg.bigo.ads.ad.interstitial.d.b);
                }
            }, ((long) Math.max(1, i)) * 1000);
        } else {
            if (this.F == null || !((Boolean) pairE.second).booleanValue()) {
                return;
            }
            sg.bigo.ads.ad.interstitial.c.e(this.F);
        }
    }

    public final void b(double d) {
        super.b(d);
        if (this.H) {
            return;
        }
        if (d <= 3.0d) {
            Button button = this.G;
            if (button != null) {
                button.setBackgroundColor(857743652);
                return;
            }
            return;
        }
        Button button2 = this.G;
        if (button2 != null) {
            button2.setBackgroundColor(872415231);
        }
    }

    public final void g(sg.bigo.ads.ad.interstitial.q qVar) {
        super.g(qVar);
        if (l()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((b) this).r.getLayoutParams();
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.height = sg.bigo.ads.common.utils.e.a(((a) this).k.getContext(), 24);
            ((b) this).r.setLayoutParams(marginLayoutParams);
            ((b) this).r.setVisibility(4);
        }
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) ((a) this).k.findViewById(R.id.inter_media_ad_card_layout);
        this.w = roundedFrameLayout;
        this.x = (LinearLayout) roundedFrameLayout.findViewById(R.id.inter_media_ad_card_container);
        this.y = (LinearLayout) this.w.findViewById(R.id.inter_media_ad_card_top_layout);
        this.z = (RoundedFrameLayout) this.w.findViewById(R.id.inter_rounded_icon_layout);
        this.A = (ImageView) this.w.findViewById(R.id.inter_icon);
        this.B = (TextView) this.w.findViewById(R.id.inter_title);
        this.C = (TextView) this.w.findViewById(R.id.inter_company);
        this.D = (TextView) this.w.findViewById(R.id.inter_description);
        this.F = (RoundedFrameLayout) this.w.findViewById(R.id.inter_btn_cta_layout);
        this.G = (Button) this.w.findViewById(R.id.inter_btn_cta);
        RoundedFrameLayout roundedFrameLayout2 = this.w;
        roundedFrameLayout2.a(roundedFrameLayout2.getCornerRadiusTopLeft(), this.F.getCornerRadiusTopRight(), this.w.getCornerRadiusBottomLeft(), this.F.getCornerRadiusBottomRight());
        IconListView iconListView = (IconListView) this.w.findViewById(R.id.inter_download_msg);
        this.E = iconListView;
        iconListView.a(((a) this).i);
        this.E.setVisibility(8);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ((a) this).l.getLayoutParams();
        marginLayoutParams2.topMargin = sg.bigo.ads.common.utils.e.a(((a) this).l.getContext(), 0);
        ((a) this).l.setLayoutParams(marginLayoutParams2);
        ((b) this).o.b(this.B);
        ((b) this).o.b(this.D);
        ((b) this).o.b(((a) this).l);
    }

    public final int h() {
        return R.layout.bigo_ad_activity_interstitial_rich_video_end_9;
    }
}
