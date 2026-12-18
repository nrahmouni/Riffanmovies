package sg.bigo.ads.ad.b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.bigosg.adsession.media.InteractionType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import sg.bigo.ads.api.AdIconView;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.NativeAdView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.p;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.core.adview.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c extends e<NativeAd, sg.bigo.ads.core.a.a> implements NativeAd, h {
    public b A;
    public final View.OnAttachStateChangeListener B;

    @Nullable
    public sg.bigo.ads.core.c.b C;
    public ViewGroup D;
    public MediaView E;
    public sg.bigo.ads.common.p.g F;
    public a G;
    public int H;
    private WeakReference<Activity> I;
    private boolean J;
    private long w;
    private int x;
    private final Map<Integer, Integer> y;
    public long z;

    public interface a {
        void a();
    }

    public interface b {
        void a();

        void b();
    }

    public c(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.z = -1L;
        this.w = -1L;
        this.B = new View.OnAttachStateChangeListener() { // from class: sg.bigo.ads.ad.b.c.1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                c.this.z = SystemClock.elapsedRealtime();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                c.this.w = SystemClock.elapsedRealtime();
                view.removeOnAttachStateChangeListener(this);
            }
        };
        this.F = null;
        this.G = null;
        this.H = 0;
        this.y = new HashMap();
        this.J = false;
    }

    private boolean a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            a(2001, "NativeAdView cannot be null.");
            return false;
        }
        if (isExpired()) {
            b(2000, 1, "The ad is expired.");
            return false;
        }
        if (!this.h) {
            return true;
        }
        b(2000, 1, "The ad is destroyed.");
        return false;
    }

    public static boolean a(ViewGroup viewGroup, View view) {
        Object tag = view.getTag();
        return (tag == null || viewGroup.findViewWithTag(tag) == null) ? false : true;
    }

    public List<sg.bigo.ads.core.c.a> A() {
        return sg.bigo.ads.ad.b.a.a(((sg.bigo.ads.core.a.a) f()).G());
    }

    public boolean C() {
        return false;
    }

    public final void a(int i, int i2) {
        a((i) null, i, i2);
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
        i iVar = new i();
        iVar.b = new Point(i, i2);
        iVar.a = new Point(i3, i4);
        a(iVar, i5, i6);
    }

    @Override // sg.bigo.ads.ad.c
    public void a(Point point, int i, int i2, @NonNull sg.bigo.ads.api.core.e eVar) {
        super.a(point, i, i2, eVar);
        a aVar = this.G;
        if (aVar != null) {
            aVar.a();
        }
    }

    @CallSuper
    public void a(@NonNull ViewGroup viewGroup, MediaView mediaView, @Nullable View view, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list, int i, @Nullable View... viewArr) {
        this.D = viewGroup;
        viewGroup.setTag(11);
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        int i2 = a(viewGroup, view, i) ? 5 : 1;
        if (adOptionsView != null) {
            adOptionsView.setTag(4);
            if (a(viewGroup, adOptionsView)) {
                adOptionsView.a(aVar, aVar.l());
                i2 |= 8;
            }
        }
        if (mediaView != null) {
            mediaView.setTag(5);
            if (a(viewGroup, mediaView)) {
                a(mediaView);
                sg.bigo.ads.ad.b.a.a(viewGroup, mediaView, i, this, this.H);
                i2 |= 2;
                this.E = mediaView;
            }
        }
        for (View view2 : sg.bigo.ads.ad.b.a.b(list)) {
            if (view2 != null) {
                sg.bigo.ads.ad.b.a.a(viewGroup, view2, i, this, this.H);
            }
        }
        this.C = sg.bigo.ads.core.c.c.a.a().a(A(), C(), this.D, viewArr);
        a("render_style", Integer.valueOf(i2));
        t();
        this.c = viewGroup;
        w();
    }

    public void a(@NonNull ViewGroup viewGroup, MediaView mediaView, @Nullable ImageView imageView, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list, int i, @Nullable View... viewArr) {
        a(viewGroup, mediaView, (View) imageView, adOptionsView, list, i, viewArr);
    }

    public final void a(a aVar) {
        this.G = aVar;
    }

    public final void a(b bVar) {
        this.A = bVar;
    }

    public void a(@Nullable MediaView mediaView) {
        if (mediaView == null) {
            return;
        }
        final sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        if (this.b.b.e() == 2) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.F = new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.b.c.4
                public final void a(int i, @NonNull String str, String str2) {
                    sg.bigo.ads.core.a.a aVar2 = aVar;
                    sg.bigo.ads.core.d.b.a(aVar2, aVar2.aS(), str, SystemClock.elapsedRealtime() - jElapsedRealtime, 0L, 1, str2, false);
                }

                public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                    sg.bigo.ads.core.a.a aVar2 = aVar;
                    sg.bigo.ads.core.d.b.a(aVar2, aVar2.aS(), fVar.a, SystemClock.elapsedRealtime() - jElapsedRealtime, fVar.c, 0, 1, fVar.b, false);
                }
            };
        }
        mediaView.a(aVar, this.F);
    }

    @Override // sg.bigo.ads.ad.c
    public final void a(@NonNull sg.bigo.ads.api.b.d.a<NativeAd> aVar) {
        super.a(aVar);
        a(aVar, this.b.b.e());
    }

    public void a(@NonNull final sg.bigo.ads.api.b.d.a<NativeAd> aVar, int i) {
        y();
        final sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) f();
        final String strAS = aVar2.aS();
        if (q.a(strAS)) {
            aVar.a(this, 1027, 1300, "Missing media image.");
            return;
        }
        if (sg.bigo.ads.api.a.i.a.n().a(9) && URLUtil.isHttpUrl(strAS)) {
            aVar.a(this, 1028, 1305, "Invalid http url");
            sg.bigo.ads.core.d.b.a(aVar2, strAS, "Invalid http url", 0L, 0L, 1, HttpUrl.FRAGMENT_ENCODE_SET, false);
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (i == 0) {
            sg.bigo.ads.common.p.e.a(this.b.e, strAS, aVar2.al(), new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.b.c.2
                public final void a(int i2, @NonNull String str, String str2) {
                    aVar2.d(str2);
                    aVar.a(c.this, 1029, i2, "Failed to download media image: ".concat(String.valueOf(str)));
                    sg.bigo.ads.core.d.b.a(aVar2, strAS, str, SystemClock.elapsedRealtime() - jElapsedRealtime, 0L, 1, str2, false);
                }

                public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                    aVar2.d(fVar.b);
                    n nVar = new n();
                    nVar.a = bitmap.getWidth();
                    nVar.b = bitmap.getHeight();
                    nVar.d = fVar.c;
                    aVar2.a(nVar);
                    c.this.a(bitmap, 2);
                    c.this.a("is_cache", Boolean.valueOf(fVar.a != 1));
                    aVar.a(c.this);
                    sg.bigo.ads.core.d.b.a(aVar2, strAS, fVar.a, SystemClock.elapsedRealtime() - jElapsedRealtime, fVar.c, 0, 1, fVar.b, false);
                }
            });
            return;
        }
        if (i == 1) {
            sg.bigo.ads.common.p.e.a(this.b.e, strAS, aVar2.al(), new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.b.c.3
                public final void a(int i2, @NonNull String str, String str2) {
                    aVar2.d(str2);
                    sg.bigo.ads.core.d.b.a(aVar2, strAS, str, SystemClock.elapsedRealtime() - jElapsedRealtime, 0L, 1, str2, false);
                }

                public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                    aVar2.d(fVar.b);
                    n nVar = new n();
                    nVar.a = bitmap.getWidth();
                    nVar.b = bitmap.getHeight();
                    nVar.d = fVar.c;
                    aVar2.a(nVar);
                    c.this.a(bitmap, 2);
                    sg.bigo.ads.core.d.b.a(aVar2, strAS, fVar.a, SystemClock.elapsedRealtime() - jElapsedRealtime, fVar.c, 0, 1, fVar.b, false);
                }
            });
        }
        aVar.a(this);
    }

    public final void a(i iVar, int i, int i2) {
        sg.bigo.ads.api.core.e eVarA;
        String str;
        String str2;
        Activity activity;
        String str3;
        if (v()) {
            str3 = "Styleable landing page is opened, ignore the click action.";
        } else {
            if (this.u) {
                sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
                Activity activityB = null;
                WeakReference<Activity> weakReference = this.I;
                if (weakReference != null && (activity = weakReference.get()) != null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "NativeStaticAdImpl", "Interstitial/Reward Video/Splash native ad get activity context from show(Activity activity).");
                    b(1);
                    activityB = activity;
                }
                if (activityB == null) {
                    sg.bigo.ads.api.a.h hVar = sg.bigo.ads.api.a.i.a;
                    if (this.J) {
                        if (hVar != null && hVar.n().a(16)) {
                            activityB = sg.bigo.ads.common.f.b.b();
                            if (activityB == null) {
                                str2 = "Interstitial/Reward Video/Splash native ad failed to get activity context.";
                                sg.bigo.ads.common.t.a.a(0, "NativeStaticAdImpl", str2);
                            } else {
                                str = "Interstitial/Reward Video/Splash native ad get activity context from current activity.";
                                sg.bigo.ads.common.t.a.a(0, 3, "NativeStaticAdImpl", str);
                                b(2);
                            }
                        }
                    } else if (hVar != null && hVar.n().a(17)) {
                        try {
                            Activity activityA = sg.bigo.ads.common.utils.c.a(this.D);
                            if (activityA != null) {
                                try {
                                    sg.bigo.ads.common.t.a.a(0, 3, "NativeStaticAdImpl", "Native ad get activity context from view.");
                                    b(3);
                                } catch (Exception unused) {
                                }
                                activityB = activityA;
                            }
                        } catch (Exception unused2) {
                        }
                        if (activityB == null) {
                            activityB = sg.bigo.ads.common.f.b.b();
                            if (activityB == null) {
                                str2 = "Native ad failed to get activity context.";
                                sg.bigo.ads.common.t.a.a(0, "NativeStaticAdImpl", str2);
                            } else {
                                str = "Native ad get activity context from current activity.";
                                sg.bigo.ads.common.t.a.a(0, 3, "NativeStaticAdImpl", str);
                                b(2);
                            }
                        }
                    }
                }
                Context context = activityB == null ? this.b.e : activityB;
                if (aVar.f().c() != 0) {
                    sg.bigo.ads.controller.landing.d.a(context, this);
                    eVarA = new sg.bigo.ads.api.core.e();
                    eVarA.g = 1;
                } else {
                    sg.bigo.ads.api.core.c.b bVarN = aVar.N();
                    eVarA = sg.bigo.ads.controller.landing.d.a(context, bVarN.b(), bVarN.a(), bVarN.g(), aVar.a(2), bVarN.c(), bVarN.d(), this, aVar.ar());
                    eVarA.g = 0;
                }
                a(iVar, i2, i, eVarA);
                sg.bigo.ads.core.c.b bVar = this.C;
                if (bVar != null) {
                    bVar.a(InteractionType.CLICK);
                    return;
                }
                return;
            }
            str3 = "ignore the click action.";
        }
        sg.bigo.ads.common.t.a.a(0, "NativeStaticAdImpl", str3);
    }

    public void a(boolean z) {
        this.J = z;
    }

    public boolean a(@NonNull ViewGroup viewGroup, View view, int i) {
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        if (view != null && aVar != null) {
            view.setTag(1);
            if (a(viewGroup, view)) {
                o.a aVarAu = aVar.au();
                if (aVarAu != null) {
                    String strC = aVarAu.c();
                    if (sg.bigo.ads.api.a.i.a.n().a(9) && URLUtil.isHttpUrl(strC)) {
                        sg.bigo.ads.core.d.b.a(aVar, 3000, 10220, "Invalid http url: ".concat(String.valueOf(strC)));
                    } else if (view instanceof ImageView) {
                        new sg.bigo.ads.common.p.b((ImageView) view, (byte) 0).a(null, aVarAu.c(), aVar.al());
                    } else if (view instanceof AdIconView) {
                        ((AdIconView) view).a(aVarAu.c(), aVar.al());
                    }
                }
                sg.bigo.ads.ad.b.a.a(viewGroup, view, i, this, this.H);
                return true;
            }
        }
        return false;
    }

    public void b(Activity activity) {
        this.I = new WeakReference<>(activity);
    }

    public final void d(int i) {
        ((sg.bigo.ads.core.a.a) f()).f(i);
    }

    @Override // sg.bigo.ads.ad.c
    public void destroyInMainThread() {
        super.destroyInMainThread();
        sg.bigo.ads.core.c.b bVar = this.C;
        if (bVar != null) {
            bVar.b();
        }
        this.c = null;
        this.D = null;
        MediaView mediaView = this.E;
        if (mediaView != null) {
            mediaView.c();
            this.E = null;
        }
        this.F = null;
        this.G = null;
    }

    public final void e(int i) {
        this.y.put(Integer.valueOf(this.x), Integer.valueOf(this.n));
        this.x = i;
        Integer num = this.y.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        this.n = num.intValue();
    }

    public String getAdvertiser() {
        return ((sg.bigo.ads.core.a.a) f()).i();
    }

    public String getCallToAction() {
        return ((sg.bigo.ads.core.a.a) f()).u();
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public String getCreativeId() {
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        return aVar != null ? aVar.z() : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    public NativeAd.CreativeType getCreativeType() {
        return NativeAd.CreativeType.IMAGE;
    }

    public String getDescription() {
        return ((sg.bigo.ads.core.a.a) f()).t();
    }

    public float getMediaContentAspectRatio() {
        p pVarA = sg.bigo.ads.ad.b.a.a(this);
        if (pVarA.a()) {
            return (pVarA.getWidth() * 1.0f) / pVarA.getHeight();
        }
        return 0.0f;
    }

    public sg.bigo.ads.api.core.c.d getPopPage() {
        return ((sg.bigo.ads.core.a.a) f()).q();
    }

    public String getTitle() {
        return ((sg.bigo.ads.core.a.a) f()).s();
    }

    @Nullable
    public VideoController getVideoController() {
        return null;
    }

    public String getWarning() {
        sg.bigo.ads.api.core.c.e eVarB = ((sg.bigo.ads.core.a.a) f()).B();
        return eVarB != null ? eVarB.c() : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    @Override // sg.bigo.ads.ad.c
    public void h() {
        super.h();
        sg.bigo.ads.core.c.b bVar = this.C;
        if (bVar != null) {
            bVar.a();
        }
    }

    public boolean hasIcon() {
        o.a aVarAu = ((sg.bigo.ads.core.a.a) f()).au();
        return (aVarAu == null || q.a(aVarAu.c())) ? false : true;
    }

    public void registerViewForInteraction(ViewGroup viewGroup, @Nullable MediaView mediaView, @Nullable ImageView imageView, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list) {
        if (a(viewGroup)) {
            a(viewGroup, mediaView, (View) imageView, adOptionsView, list, 1, null);
        }
    }

    public void registerViewForInteraction(NativeAdView nativeAdView, @Nullable MediaView mediaView, @Nullable AdIconView adIconView, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list) {
        if (a(nativeAdView)) {
            a(nativeAdView, mediaView, adIconView, adOptionsView, list, 1, null);
        }
    }

    public void y() {
        b bVar = this.A;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void z() {
        b bVar = this.A;
        if (bVar != null) {
            bVar.b();
        }
    }
}
