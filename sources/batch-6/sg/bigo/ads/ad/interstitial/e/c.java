package sg.bigo.ads.ad.interstitial.e;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.IconAds;
import sg.bigo.ads.api.IconAdsRequest;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.RealtimeBlurLinearLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {
    public final s a;
    public final sg.bigo.ads.ad.interstitial.e.a.a b;
    public final sg.bigo.ads.ad.interstitial.e.a.c c;
    public final sg.bigo.ads.ad.interstitial.g.a d;
    public IconAds e;
    public int f;
    public b h;
    public b i;
    public sg.bigo.ads.ad.interstitial.e.a j;
    public sg.bigo.ads.ad.interstitial.e.a k;
    public final a g = new a((byte) 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7l = false;
    public final sg.bigo.ads.api.d m = new sg.bigo.ads.api.d() { // from class: sg.bigo.ads.ad.interstitial.e.c.1
        public final void a(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad impression.");
        }

        public final void a(@NonNull NativeAd nativeAd, @NonNull AdError adError) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad error, code=" + adError.getCode() + ", message=" + adError.getMessage());
        }

        public final void b(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
        }

        public final void c(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
        }

        public final void d(@NonNull NativeAd nativeAd) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "ad click.");
        }
    };

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.e.c$2, reason: invalid class name */
    public class AnonymousClass2 implements AdLoadListener<IconAds> {
        public AnonymousClass2() {
        }

        public final /* synthetic */ void onAdLoaded(@NonNull Ad ad) {
            IconAds iconAds = (IconAds) ad;
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "load icon ads onAdLoaded");
            c cVar = c.this;
            if (cVar.a() || iconAds == null) {
                return;
            }
            cVar.e = iconAds;
            iconAds.setAdInteractionListener(cVar.m);
            c.b(cVar.k, cVar.i);
            c.b(cVar.j, cVar.h);
            if (iconAds instanceof sg.bigo.ads.ad.a.a) {
                for (sg.bigo.ads.ad.b.a.c cVar2 : ((sg.bigo.ads.ad.a.a) iconAds).a) {
                    sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) cVar2.f();
                    if (aVar != null) {
                        o.a aVarAu = aVar.au();
                        String strC = aVarAu != null ? aVarAu.c() : null;
                        if (URLUtil.isNetworkUrl(strC)) {
                            if (sg.bigo.ads.api.a.i.a.n().a(9) && URLUtil.isHttpUrl(strC)) {
                                sg.bigo.ads.core.d.b.a(aVar, 3000, 10220, "Invalid http url: ".concat(String.valueOf(strC)));
                            } else {
                                sg.bigo.ads.common.p.e.b(((sg.bigo.ads.ad.c) cVar2).b.e, sg.bigo.ads.common.u.a.e.i(), strC, aVar.al(), cVar2);
                            }
                        }
                    }
                }
            }
        }

        public final void onError(@NonNull AdError adError) {
            sg.bigo.ads.common.t.a.a(0, 3, "IconAdsMgr", "load icon ads error, code=" + adError.getCode() + ", message=" + adError.getMessage());
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.e.c$4, reason: invalid class name */
    public class AnonymousClass4 extends b {
        public final /* synthetic */ ViewGroup a;
        private boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ViewGroup viewGroup, sg.bigo.ads.ad.interstitial.e.a.b bVar, ViewGroup viewGroup2) {
            super(viewGroup, bVar, (byte) 0);
            this.a = viewGroup2;
            this.e = false;
        }

        @Override // sg.bigo.ads.ad.interstitial.e.c.b
        public final void a(sg.bigo.ads.ad.interstitial.e.a aVar) {
            sg.bigo.ads.ad.interstitial.g.a aVar2;
            RealtimeBlurLinearLayout realtimeBlurLinearLayout;
            super.a(aVar);
            if (!this.e || (aVar2 = c.this.d) == null || (realtimeBlurLinearLayout = aVar.a) == null) {
                return;
            }
            aVar2.a(realtimeBlurLinearLayout);
        }

        @Override // sg.bigo.ads.ad.interstitial.e.c.b
        public final boolean a() {
            c cVar = c.this;
            if (cVar.e == null || cVar.f7l) {
                return false;
            }
            if (!cVar.a()) {
                List listA = c.a(c.this.e);
                if (!k.a(listA) && u.c(this.c) && u.d(this.c)) {
                    c.a(c.this, 2);
                    c.this.k = sg.bigo.ads.ad.interstitial.e.a.a(this.c.getContext(), this.d, listA);
                    final RealtimeBlurLinearLayout realtimeBlurLinearLayout = c.this.k.a;
                    int iC = this.d.c();
                    if (iC == 5 || iC == 6) {
                        View viewFindViewById = this.a.findViewById(R.id.inter_icons_bottom_anchor);
                        final View viewFindViewById2 = this.a.findViewById(R.id.inter_icons_center_anchor);
                        if (viewFindViewById != null) {
                            ViewParent parent = viewFindViewById.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).addView(realtimeBlurLinearLayout, viewFindViewById.getLayoutParams());
                            }
                        }
                        if (viewFindViewById2 != null) {
                            final int i = -234881024;
                            final sg.bigo.ads.ad.interstitial.e.a aVar = c.this.k;
                            ViewParent parent2 = viewFindViewById2.getParent();
                            if (parent2 instanceof ViewGroup) {
                                final ViewGroup viewGroup = (ViewGroup) parent2;
                                viewGroup.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        u.b(realtimeBlurLinearLayout);
                                        viewGroup.addView(realtimeBlurLinearLayout, viewFindViewById2.getLayoutParams());
                                        final ValueAnimator valueAnimatorA = b.this.a(i);
                                        TransitionSet transitionSet = new TransitionSet();
                                        transitionSet.addTransition(new ChangeBounds());
                                        transitionSet.setDuration(300L);
                                        transitionSet.addListener((Transition.TransitionListener) new sg.bigo.ads.common.h() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.3.1
                                            @Override // android.transition.Transition.TransitionListener
                                            public final void onTransitionEnd(Transition transition) {
                                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                                b.this.a(aVar);
                                            }

                                            @Override // android.transition.Transition.TransitionListener
                                            public final void onTransitionStart(Transition transition) {
                                                ValueAnimator valueAnimator = valueAnimatorA;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                            }
                                        });
                                        TransitionManager.beginDelayedTransition(viewGroup, transitionSet);
                                    }
                                });
                            }
                        }
                    } else {
                        this.e = true;
                        a(this.a, realtimeBlurLinearLayout, -234881024, c.this.k);
                    }
                }
            }
            c.this.c();
            return true;
        }
    }

    public static class a implements IconAdsRequest.b {
        public int a;

        private a() {
            this.a = 1;
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        public final int a() {
            return this.a;
        }
    }

    public static abstract class b implements Runnable {
        private long a;
        private boolean b;

        @NonNull
        public final ViewGroup c;

        @NonNull
        public final sg.bigo.ads.ad.interstitial.e.a.b d;
        private boolean e;
        private boolean f;

        private b(@NonNull ViewGroup viewGroup, @NonNull sg.bigo.ads.ad.interstitial.e.a.b bVar) {
            this.c = viewGroup;
            this.d = bVar;
            this.a = 0L;
            this.b = false;
            this.e = false;
            this.f = false;
        }

        public /* synthetic */ b(ViewGroup viewGroup, sg.bigo.ads.ad.interstitial.e.a.b bVar, byte b) {
            this(viewGroup, bVar);
        }

        public final ValueAnimator a(@Nullable Integer num) {
            if (num == null) {
                return null;
            }
            return sg.bigo.ads.common.w.b.a(this.c, num.intValue(), new sg.bigo.ads.common.w.b.a() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.1
                public final /* synthetic */ long a = 300L;

                public final long a() {
                    return this.a;
                }
            });
        }

        public final void a(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable Integer num, final sg.bigo.ads.ad.interstitial.e.a aVar) {
            u.b(view);
            viewGroup.addView(view);
            sg.bigo.ads.common.e.a.a(view, 100.0f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).addRule(12);
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 80;
            }
            final ValueAnimator valueAnimatorA = a(num);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.1f, 1, 0.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setAnimationListener(new sg.bigo.ads.common.utils.b.c() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.2
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    b.this.a(aVar);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    ValueAnimator valueAnimator = valueAnimatorA;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            });
            view.startAnimation(translateAnimation);
        }

        public void a(final sg.bigo.ads.ad.interstitial.e.a aVar) {
            if (aVar != null && aVar.c > 0) {
                aVar.b.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.e.c.b.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.ad.interstitial.e.a aVar2 = aVar;
                        aVar2.b.setFlipInterval(aVar2.c);
                        aVar.b.c();
                    }
                });
            }
        }

        public abstract boolean a();

        public final void b() {
            this.b = true;
            this.e = false;
            this.c.removeCallbacks(this);
        }

        public final void c() {
            this.e = false;
            this.f = true;
            this.c.removeCallbacks(this);
        }

        public final boolean d() {
            if (this.b || this.e) {
                return false;
            }
            this.e = true;
            this.f = false;
            if (this.a == 0) {
                this.a = SystemClock.elapsedRealtime();
            }
            this.c.postDelayed(this, Math.max(this.d.g() - (SystemClock.elapsedRealtime() - this.a), 0L));
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.b && !this.f && a()) {
                this.b = true;
            }
            this.e = false;
        }
    }

    public c(@NonNull s sVar, @NonNull m mVar, @Nullable sg.bigo.ads.ad.interstitial.g.a aVar) {
        this.a = sVar;
        this.b = new sg.bigo.ads.ad.interstitial.e.a.a(mVar);
        this.c = new sg.bigo.ads.ad.interstitial.e.a.c(mVar, aVar == null || aVar.g());
        this.d = aVar;
    }

    public static /* synthetic */ List a(IconAds iconAds) {
        if (!(iconAds instanceof sg.bigo.ads.ad.a.a)) {
            if (iconAds != null) {
                return Arrays.asList(iconAds.getNativeAds());
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (sg.bigo.ads.ad.b.a.c cVar : ((sg.bigo.ads.ad.a.a) iconAds).a) {
            if (!cVar.isExpired() && !((sg.bigo.ads.ad.c) cVar).h) {
                if (cVar.w) {
                    arrayList.add(cVar);
                } else if (!cVar.x) {
                    arrayList2.add(cVar);
                }
            }
        }
        arrayList.addAll(arrayList2);
        sg.bigo.ads.ad.b.a.c[] cVarArr = new sg.bigo.ads.ad.b.a.c[arrayList.size()];
        k.a(arrayList, cVarArr);
        return Arrays.asList(cVarArr);
    }

    public static void a(sg.bigo.ads.ad.interstitial.e.a aVar, b bVar) {
        if (aVar != null) {
            aVar.b.d();
        } else if (bVar != null) {
            bVar.c();
        }
    }

    public static /* synthetic */ void a(c cVar, int i) {
        Ad ad = cVar.e;
        if (ad instanceof sg.bigo.ads.api.b.e) {
            ((sg.bigo.ads.api.b.e) ad).b = i;
        }
    }

    public static void b(sg.bigo.ads.ad.interstitial.e.a aVar, b bVar) {
        if (aVar == null) {
            if (bVar != null) {
                bVar.d();
            }
        } else {
            int i = aVar.c;
            if (i > 0) {
                aVar.b.setFlipInterval(i);
                aVar.b.c();
            }
        }
    }

    private void d() {
        b();
        sg.bigo.ads.ad.interstitial.e.a aVar = this.j;
        if (aVar != null) {
            aVar.b.d();
            u.b(this.j.a);
        }
        this.j = null;
    }

    public final void a(ViewGroup viewGroup) {
        if (viewGroup == null || sg.bigo.ads.ad.interstitial.e.a.b.a(this.b) || !a(1)) {
            return;
        }
        d();
        b bVar = new b(viewGroup, this.b) { // from class: sg.bigo.ads.ad.interstitial.e.c.3
            {
                byte b2 = 0;
            }

            @Override // sg.bigo.ads.ad.interstitial.e.c.b
            public final boolean a() {
                c cVar = c.this;
                if (cVar.e == null || cVar.f7l) {
                    return false;
                }
                if (!cVar.a()) {
                    List listA = c.a(c.this.e);
                    if (!k.a(listA) && u.c(this.c) && u.d(this.c)) {
                        c.a(c.this, 1);
                        c.this.j = sg.bigo.ads.ad.interstitial.e.a.a(this.c.getContext(), this.d, listA);
                        ViewGroup viewGroup2 = this.c;
                        sg.bigo.ads.ad.interstitial.e.a aVar = c.this.j;
                        a(viewGroup2, aVar.a, null, aVar);
                    }
                }
                c.this.b();
                return true;
            }
        };
        this.h = bVar;
        bVar.d();
    }

    public final boolean a() {
        s sVar = this.a;
        return ((sg.bigo.ads.ad.c) sVar).h || ((sg.bigo.ads.ad.c) sVar.x).h;
    }

    public final boolean a(int i) {
        return (this.f & i) == i;
    }

    public final void b() {
        b bVar = this.h;
        if (bVar != null) {
            bVar.b();
        }
        this.h = null;
    }

    public final void c() {
        b bVar = this.i;
        if (bVar != null) {
            bVar.b();
        }
        this.i = null;
    }
}
