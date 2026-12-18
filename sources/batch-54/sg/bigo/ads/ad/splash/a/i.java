package sg.bigo.ads.ad.splash.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;
import sg.bigo.ads.ad.interstitial.v;
import sg.bigo.ads.ad.interstitial.w;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.common.view.Indicator;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.common.view.ViewFlow;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class i extends sg.bigo.ads.ad.interstitial.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set<sg.bigo.ads.ad.interstitial.multi_img.view.d> f54j = new HashSet();
    public ViewFlow c;
    public Indicator d;
    public RoundedFrameLayout e;
    public sg.bigo.ads.ad.interstitial.multi_img.a f;
    public sg.bigo.ads.ad.interstitial.multi_img.view.b g;

    @NonNull
    public final sg.bigo.ads.ad.interstitial.multi_img.b h;

    @NonNull
    public final w i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final sg.bigo.ads.ad.b.c f55l;

    @NonNull
    public final ViewGroup m;
    public sg.bigo.ads.ad.interstitial.multi_img.view.c o;
    public sg.bigo.ads.ad.interstitial.multi_img.view.c p;
    public final sg.bigo.ads.ad.b.a.InterfaceC0024a k = new sg.bigo.ads.ad.b.a.InterfaceC0024a() { // from class: sg.bigo.ads.ad.splash.a.i.1
        @Override // sg.bigo.ads.ad.b.a.InterfaceC0024a
        public final boolean a() {
            if (i.this.c != null) {
                return i.this.c.h;
            }
            return false;
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public v f56q = new v() { // from class: sg.bigo.ads.ad.splash.a.i.3
        public final void a() {
            Bitmap bitmap = b.j;
            boolean zAQ = ((sg.bigo.ads.core.a.a) i.this.f55l.f()).aQ();
            if (bitmap != null) {
                if (zAQ) {
                    synchronized (i.f54j) {
                        i.f54j.remove(i.this.g);
                    }
                }
                i.this.g.a(bitmap);
            }
        }
    };

    @NonNull
    public final sg.bigo.ads.ad.interstitial.d n = new sg.bigo.ads.ad.interstitial.d();

    /* JADX INFO: renamed from: sg.bigo.ads.ad.splash.a.i$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[sg.bigo.ads.ad.interstitial.multi_img.d.values().length];
            a = iArr;
            try {
                iArr[sg.bigo.ads.ad.interstitial.multi_img.d.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.splash.a.i$4, reason: invalid class name */
    public class AnonymousClass4 implements sg.bigo.ads.ad.interstitial.multi_img.view.d.a {
        public AnonymousClass4() {
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
        public final void a() {
            i.this.f.a(i.this.c.a(i.this.g.f48j));
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
        public final void b() {
            i.this.g.r = null;
            a();
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.splash.a.i$5, reason: invalid class name */
    public class AnonymousClass5 implements ValueCallback<Bitmap> {
        public final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.view.a a;

        public AnonymousClass5(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar) {
            this.a = aVar;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.a.a(bitmap2);
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.splash.a.i$9, reason: invalid class name */
    public class AnonymousClass9 implements ViewFlow.d {
        public AnonymousClass9() {
        }

        public final void a() {
            i.this.f55l.a(8, 29);
        }
    }

    public i(@NonNull sg.bigo.ads.ad.b.c cVar, @NonNull ViewGroup viewGroup, @NonNull w wVar, @NonNull sg.bigo.ads.ad.interstitial.multi_img.b bVar) {
        this.f55l = cVar;
        this.m = viewGroup;
        this.h = bVar;
        this.i = wVar;
    }

    public static /* synthetic */ void a(i iVar, final long j4, long j5, final long j6) {
        if (j4 > 0) {
            ViewFlow viewFlow = iVar.c;
            if (!viewFlow.g && !viewFlow.e()) {
                iVar.c.setScrollEnabled(false);
                int iA = sg.bigo.ads.common.utils.e.a(iVar.m.getContext(), 40);
                final int scrollX = iVar.c.getScrollX();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iA, 0);
                valueAnimatorOfInt.setDuration(2 * j6);
                valueAnimatorOfInt.setStartDelay(j5);
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: sg.bigo.ads.ad.splash.a.i.6
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        i.a(i.this, j4 - 1, 300L, j6);
                    }
                });
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sg.bigo.ads.ad.splash.a.i.7
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if (animatedValue instanceof Integer) {
                            i.this.c.scrollTo(scrollX + ((Integer) animatedValue).intValue(), i.this.c.getScrollY());
                        }
                    }
                });
                valueAnimatorOfInt.start();
                return;
            }
        }
        iVar.c.setScrollEnabled(true);
    }

    public final sg.bigo.ads.ad.interstitial.multi_img.view.a a(Context context, sg.bigo.ads.ad.interstitial.multi_img.c cVar, int i, String str, boolean z) {
        final sg.bigo.ads.ad.interstitial.multi_img.view.a aVar = new sg.bigo.ads.ad.interstitial.multi_img.view.a(context, this.h, cVar, d(), i, str, z, null);
        aVar.s = true;
        ViewFlow.b bVar = new ViewFlow.b();
        bVar.a = -1;
        bVar.b = -1;
        bVar.c = false;
        bVar.d = cVar.d;
        this.c.addView(aVar.f48j, bVar);
        if (this.f != null) {
            aVar.r = new sg.bigo.ads.ad.interstitial.multi_img.view.d.a() { // from class: sg.bigo.ads.ad.splash.a.i.10
                @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
                public final void a() {
                    i.this.f.a(i.this.c.a(aVar.f48j));
                }

                @Override // sg.bigo.ads.ad.interstitial.multi_img.view.d.a
                public final void b() {
                    aVar.r = null;
                    a();
                }
            };
        }
        return aVar;
    }

    public final int d() {
        m mVar = this.h.a;
        if (mVar == null) {
            return 1;
        }
        return sg.bigo.ads.ad.interstitial.multi_img.e.a(mVar.a("video_play_page.mediaview_colour"));
    }

    public final boolean e() {
        return this.h.b == sg.bigo.ads.ad.interstitial.multi_img.d.a;
    }

    public final void f() {
        if (e()) {
        }
        int iA = this.h.a.a("video_play_page.multi_guide");
        switch (iA) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                a(iA, new Runnable() { // from class: sg.bigo.ads.ad.splash.a.i.8
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.this.c.post(new Runnable() { // from class: sg.bigo.ads.ad.splash.a.i.8.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (i.this.c.g) {
                                    return;
                                }
                                i.a(i.this, 3L, 0L, 300L);
                            }
                        });
                    }
                });
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                this.c.setFlipInterval((iA - 5) * 1000);
                this.c.c();
                break;
        }
    }
}
