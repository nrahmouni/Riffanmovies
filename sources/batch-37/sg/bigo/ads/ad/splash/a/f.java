package sg.bigo.ads.ad.splash.a;

import android.animation.ObjectAnimator;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.r;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.common.p;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f extends b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f36l;
    public int m;

    public f(int i, @NonNull sg.bigo.ads.api.core.g gVar, @NonNull m mVar, @Nullable m mVar2, @NonNull sg.bigo.ads.ad.splash.b bVar) {
        super(gVar, mVar, mVar2, bVar);
        this.f36l = i;
    }

    public final void a(ViewGroup viewGroup, int i) {
        this.m = i;
    }

    public final void a(boolean z, @NonNull final ViewGroup viewGroup, int i) {
        super.a(z, viewGroup, i);
        if (z) {
            final RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) viewGroup.findViewById(R.id.bigo_ad_splash_media_container);
            final ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.bigo_ad_splash_btn_cta_container_round);
            MediaView mediaView = (MediaView) viewGroup.findViewById(R.id.bigo_ad_splash_media);
            if (viewGroup2 == null || roundedFrameLayout == null) {
                return;
            }
            final int iA = sg.bigo.ads.common.utils.e.a(viewGroup2.getContext(), 20);
            final int iA2 = sg.bigo.ads.common.utils.e.a(viewGroup2.getContext(), 12);
            final int iA3 = sg.bigo.ads.common.utils.e.a(viewGroup2.getContext(), 38);
            final int iA4 = sg.bigo.ads.common.utils.e.a(viewGroup2.getContext(), 190);
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
            marginLayoutParams.width = 0;
            marginLayoutParams.height = 0;
            viewGroup2.setLayoutParams(marginLayoutParams);
            final int iC = sg.bigo.ads.common.utils.e.c(viewGroup2.getContext());
            final int i2 = viewGroup2.getContext().getResources().getDisplayMetrics().widthPixels;
            final int i3 = (iC - iA3) - iA;
            int i4 = i2 - (iA * 2);
            final p pVarA = r.a(((b) this).h.w);
            final p pVarA2 = p.a(pVarA.b, pVarA.c, i4, i3);
            final ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) roundedFrameLayout.getLayoutParams();
            marginLayoutParams2.width = pVarA2.b;
            marginLayoutParams2.height = pVarA2.c;
            roundedFrameLayout.setLayoutParams(marginLayoutParams2);
            roundedFrameLayout.setCornerRadius(iA2);
            u.c(mediaView, -1, -1);
            int i5 = 0;
            sg.bigo.ads.common.t.a.a(0, 3, "SplashCTA", "videoW:" + pVarA.b + "..videoH:" + pVarA.c + "..oriW:" + pVarA2.b + "..oriH:" + pVarA2.c + "..rawW:" + i4 + "..rawH:" + i3 + "..targeW:..scW:" + i2 + "..scH:" + iC);
            m mVar = ((b) this).c;
            int iA5 = mVar == null ? 0 : mVar.a("video_play_page.ad_component_show_time");
            int i6 = 1;
            if (iA5 == 0) {
                i6 = i5;
            } else if (iA5 != 1) {
                if (iA5 != 2) {
                    if (iA5 == 3) {
                        i5 = 5;
                    }
                    i6 = i5;
                } else {
                    i6 = 3;
                }
            }
            viewGroup2.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.splash.a.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (((sg.bigo.ads.ad.c) ((b) f.this).h).h) {
                        return;
                    }
                    TransitionSet transitionSet = new TransitionSet();
                    transitionSet.addTransition(new ChangeBounds());
                    transitionSet.addTransition(new Fade());
                    transitionSet.addListener((Transition.TransitionListener) new sg.bigo.ads.common.h() { // from class: sg.bigo.ads.ad.splash.a.f.1.1
                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionStart(Transition transition) {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup2, "alpha", 0.0f, 1.0f);
                            objectAnimatorOfFloat.setDuration(500L);
                            objectAnimatorOfFloat.start();
                        }
                    });
                    TransitionManager.beginDelayedTransition(viewGroup, transitionSet);
                    int iA6 = iA4;
                    if (5 == f.this.f36l) {
                        iA6 = sg.bigo.ads.common.utils.e.a(viewGroup2.getContext(), 80);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = marginLayoutParams;
                    marginLayoutParams3.width = i2 - iA;
                    marginLayoutParams3.height = iA6;
                    viewGroup2.setLayoutParams(marginLayoutParams3);
                    int i7 = i3 - iA6;
                    p pVar = pVarA2;
                    int i8 = pVar.c;
                    if (i8 > i7) {
                        int i9 = (int) (((i7 * 1.0f) * pVar.b) / i8);
                        p pVar2 = pVarA;
                        p pVarA3 = p.a(pVar2.b, pVar2.c, i9, i7);
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) roundedFrameLayout.getLayoutParams();
                        marginLayoutParams4.width = pVarA3.b;
                        marginLayoutParams4.height = pVarA3.c;
                        roundedFrameLayout.setLayoutParams(marginLayoutParams4);
                        roundedFrameLayout.setCornerRadius(iA2);
                    }
                    int i10 = iC;
                    int i11 = iA3;
                    int i12 = (i10 - i11) / 2;
                    marginLayoutParams2.bottomMargin = Math.abs(((((i10 - i11) - iA6) - iA) / 2) - i12);
                    roundedFrameLayout.setLayoutParams(marginLayoutParams2);
                    ViewGroup viewGroup3 = viewGroup2;
                    if (f.this.m == 0) {
                        viewGroup3 = (ViewGroup) viewGroup.findViewById(R.id.bigo_ad_splash_btn_cta_container);
                    }
                    sg.bigo.ads.ad.splash.a.a(viewGroup3, f.this.m);
                }
            }, i6 * AdError.ERROR_CODE_UNINITIALIZED);
        }
    }

    public final int e() {
        return 5 == this.f36l ? R.layout.bigo_ad_splash_style_5_card_widget : R.layout.bigo_ad_splash_style_4_cta_widget;
    }
}
