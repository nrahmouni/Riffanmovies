package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.os.SystemClock;
import android.util.Pair;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import sg.bigo.ads.ad.b.b.AnonymousClass1;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.NativeAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class s extends k<sg.bigo.ads.core.a.a> {

    @Nullable
    public b A;

    @Nullable
    public l B;
    private final a C;
    private final Map<sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.interstitial.multi_img.b> D;
    private final Map<sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.interstitial.multi_img.b> E;

    @NonNull
    public sg.bigo.ads.ad.b.c x;

    @Nullable
    public sg.bigo.ads.ad.interstitial.a.b y;

    @Nullable
    public sg.bigo.ads.ad.interstitial.a.a z;

    public class a implements AdInteractionListener {

        @Nullable
        public AdInteractionListener a;

        public a() {
        }

        public final void onAdClicked() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClicked();
            }
            k.b bVar = s.this.w;
            if (bVar != null) {
                bVar.C();
            }
            if (s.this.B != null) {
                s.this.B.k = SystemClock.elapsedRealtime();
            }
        }

        public final void onAdClosed() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClosed();
            }
        }

        public final void onAdError(@NonNull AdError adError) {
            k.b bVar;
            if (this.a != null) {
                if (adError.getCode() == 2002 && s.this.n()) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialNativeImpl", "don't call onAdError when video has impressed");
                } else {
                    this.a.onAdError(adError);
                }
            }
            if (adError.getCode() != 2002 || (bVar = s.this.w) == null) {
                return;
            }
            bVar.b(adError.getMessage());
        }

        public final void onAdImpression() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdImpression();
            }
            if (s.this.B != null) {
                s.this.B.f31l = SystemClock.elapsedRealtime();
            }
            sg.bigo.ads.ad.interstitial.multi_img.b bVarC = s.this.C();
            if (bVarC != null) {
                bVarC.b();
            }
            sg.bigo.ads.ad.interstitial.multi_img.b bVarD = s.this.D();
            if (bVarD != null) {
                bVarD.b();
            }
        }

        public final void onAdOpened() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdOpened();
            }
        }
    }

    public class b {
        public Map<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> a;

        public b() {
        }
    }

    public s(@NonNull sg.bigo.ads.api.core.g gVar) {
        sg.bigo.ads.api.core.c cVar;
        sg.bigo.ads.api.a.m mVarE;
        super(gVar);
        a aVar = new a();
        this.C = aVar;
        this.D = new HashMap();
        this.E = new HashMap();
        sg.bigo.ads.ad.b.c cVarA = null;
        if (gVar != null && (cVar = gVar.a) != null && (mVarE = cVar.e()) != null) {
            int iA = mVarE.a("video_play_page.ad_component_layout");
            boolean z = false;
            if ((33 == iA && !gVar.a.ar()) || (6 == iA && gVar.a.ar())) {
                z = true;
            }
            if (z) {
                int iW = gVar.a.w();
                if (iW == 1) {
                    cVarA = new sg.bigo.ads.ad.b.a.f(gVar);
                } else if (iW == 2) {
                    cVarA = new sg.bigo.ads.ad.b.a.g(gVar);
                }
            }
        }
        cVarA = cVarA == null ? sg.bigo.ads.ad.b.a.a(gVar) : cVarA;
        if (cVarA == null) {
            throw new IllegalArgumentException("Illegal adx type.");
        }
        this.x = cVarA;
        cVarA.a(true);
        if (this.x instanceof sg.bigo.ads.ad.b.b) {
            this.A = new b();
        }
        this.x.setAdInteractionListener(aVar);
        a(cVarA);
    }

    public static /* synthetic */ Pair a(s sVar, NativeAd nativeAd, sg.bigo.ads.api.a.l lVar, sg.bigo.ads.api.core.c cVar) {
        int i;
        boolean z = nativeAd instanceof sg.bigo.ads.ad.b.d;
        sg.bigo.ads.ad.interstitial.a.b bVar = new sg.bigo.ads.ad.interstitial.a.b(sVar, lVar, cVar, z ? ((sg.bigo.ads.ad.b.d) nativeAd).I : null, z ? ((sg.bigo.ads.ad.b.d) nativeAd).J : null);
        sg.bigo.ads.ad.interstitial.a.a aVar = new sg.bigo.ads.ad.interstitial.a.a(bVar.a, sVar, lVar, cVar, z ? ((sg.bigo.ads.ad.b.d) nativeAd).I : null, z ? ((sg.bigo.ads.ad.b.d) nativeAd).J : null);
        if (bVar.a) {
            i = 1;
        } else {
            i = aVar.a ? 2 : 0;
        }
        if (cVar.e() != null) {
            i = cVar.h() ? i : 0;
        }
        cVar.d(i);
        cVar.e((bVar.a || (aVar.b instanceof sg.bigo.ads.ad.interstitial.a.a.b)) ? 1 : 2);
        return new Pair(bVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(sg.bigo.ads.ad.b.c cVar, int i) {
        while (cVar != null && i <= 5) {
            if (!(cVar instanceof sg.bigo.ads.ad.b.b)) {
                sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) cVar.f();
                sg.bigo.ads.api.a.m mVarE = aVar.e();
                sg.bigo.ads.ad.interstitial.multi_img.b bVarB = sg.bigo.ads.ad.interstitial.multi_img.b.b(cVar, mVarE);
                if (bVarB != null) {
                    this.D.put(cVar, bVarB);
                }
                sg.bigo.ads.ad.interstitial.multi_img.b bVarA = sg.bigo.ads.ad.interstitial.multi_img.b.a(cVar, mVarE);
                if (bVarA != null) {
                    this.E.put(cVar, bVarA);
                }
                if (bVarB == null && bVarA == null) {
                    return;
                }
                if (bVarB != null && bVarB.g == 1) {
                    bVarB.b();
                    return;
                }
                if (bVarA != null && bVarA.g == 1) {
                    bVarA.b();
                    return;
                }
                if (bVarB != null && bVarB.g == 2) {
                    a(aVar, bVarB);
                    return;
                } else {
                    if (bVarA == null || bVarA.g != 2) {
                        return;
                    }
                    a(aVar, bVarA);
                    return;
                }
            }
            sg.bigo.ads.ad.b.b bVar = (sg.bigo.ads.ad.b.b) cVar;
            i++;
            a(bVar.w, i);
            cVar = bVar.x;
        }
    }

    private void a(sg.bigo.ads.core.a.a aVar, final sg.bigo.ads.ad.interstitial.multi_img.b bVar) {
        if (aVar.aQ()) {
            sg.bigo.ads.core.player.b.a().a(aVar.aO(), new ValueCallback<Boolean>() { // from class: sg.bigo.ads.ad.interstitial.s.2
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Boolean bool) {
                    if (!bool.booleanValue()) {
                        bVar.b();
                    }
                }
            });
            return;
        }
        if (sg.bigo.ads.common.p.h.a.a.a(aVar.aS())) {
            return;
        }
        bVar.b();
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public Class<? extends sg.bigo.ads.controller.e.b<?>> A() {
        if (G()) {
            return sg.bigo.ads.ad.interstitial.h.a.class;
        }
        if (y()) {
            return F() ? sg.bigo.ads.ad.interstitial.i.a.class : y.class;
        }
        return x.class;
    }

    @Nullable
    public final sg.bigo.ads.ad.interstitial.multi_img.b C() {
        sg.bigo.ads.ad.b.c cVar = this.x;
        if (cVar instanceof sg.bigo.ads.ad.b.b) {
            return null;
        }
        sg.bigo.ads.ad.interstitial.multi_img.b bVarB = this.D.get(cVar);
        if (bVarB == null) {
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) this.x.f();
            if (aVar != null) {
                bVarB = sg.bigo.ads.ad.interstitial.multi_img.b.b(this.x, aVar.e());
            }
            if (bVarB != null) {
                this.D.put(this.x, bVarB);
            }
        }
        return bVarB;
    }

    @Nullable
    public final sg.bigo.ads.ad.interstitial.multi_img.b D() {
        sg.bigo.ads.ad.b.c cVar = this.x;
        if (cVar instanceof sg.bigo.ads.ad.b.b) {
            return null;
        }
        sg.bigo.ads.ad.interstitial.multi_img.b bVarA = this.E.get(cVar);
        if (bVarA == null) {
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) this.x.f();
            if (aVar != null) {
                bVarA = sg.bigo.ads.ad.interstitial.multi_img.b.a(this.x, aVar.e());
            }
            if (bVarA != null) {
                this.E.put(this.x, bVarA);
            }
        }
        return bVarA;
    }

    @NonNull
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final sg.bigo.ads.core.a.a f() {
        return (sg.bigo.ads.core.a.a) this.x.f();
    }

    public final boolean F() {
        return ((sg.bigo.ads.core.a.a) this.x.f()).aR();
    }

    public boolean G() {
        sg.bigo.ads.ad.b.c cVar = this.x;
        return (cVar instanceof sg.bigo.ads.ad.b.a.f) || (cVar instanceof sg.bigo.ads.ad.b.a.g);
    }

    public final void a(int i) {
        super.a(i);
        sg.bigo.ads.ad.b.c cVar = this.x;
        if (cVar != null) {
            cVar.a(i);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final void a(int i, int i2) {
        super.a(i, i2);
        l lVar = this.B;
        if (lVar != null) {
            lVar.s = true;
            lVar.m = SystemClock.elapsedRealtime();
        }
    }

    public final void a(boolean z, boolean z3) {
        super.a(z, z3);
        sg.bigo.ads.ad.b.c cVar = this.x;
        if (cVar != null) {
            cVar.a(z, z3);
        }
    }

    @NonNull
    public final <ValueType> ValueType b(String str, ValueType valuetype) {
        return (ValueType) this.x.b(str, valuetype);
    }

    public final void b(int i) {
        super.b(i);
        sg.bigo.ads.ad.b.c cVar = this.x;
        if (cVar != null) {
            cVar.b(i);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final void b(@NonNull Activity activity) {
        super.b(activity);
        sg.bigo.ads.ad.b.c cVar = this.x;
        if (cVar != null) {
            cVar.b(activity);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public void b(@NonNull final sg.bigo.ads.api.b.d.a<InterstitialAd> aVar) {
        sg.bigo.ads.ad.b.c cVar = this.x;
        sg.bigo.ads.api.a.m mVarE = f().e();
        boolean z = true;
        if (!(mVarE != null && (mVarE.a("video_play_page.cta_color") == 3 || mVarE.a("video_play_page.background_colour") == 3 || mVarE.a("video_play_page.mediaview_colour") == 3 || mVarE.a("video_play_page.ad_component_colour") == 3))) {
            sg.bigo.ads.api.a.m mVarE2 = f().e();
            if (!(mVarE2 != null && mVarE2.a("mid_page.cta_color") == 3)) {
                sg.bigo.ads.api.a.m mVarE3 = f().e();
                if (!(mVarE3 != null && (mVarE3.a("endpage.cta_color") == 3 || mVarE3.a("endpage.background_colour") == 3 || mVarE3.a("endpage.mediaview_colour") == 3))) {
                    sg.bigo.ads.api.a.m mVarE4 = f().e();
                    if (!(mVarE4 != null && (mVarE4.a("layer.cta_color") == 3 || mVarE4.a("layer.mediaview_colour") == 3))) {
                        sg.bigo.ads.api.a.m mVarE5 = f().e();
                        if (!(mVarE5 != null && (mVarE5.a("video_play_page.is_widget") == 1 || mVarE5.a("endpage.is_widget") == 1))) {
                            z = false;
                        }
                    }
                }
            }
        }
        cVar.b(z);
        this.x.a(new sg.bigo.ads.api.b.d.a<NativeAd>() { // from class: sg.bigo.ads.ad.interstitial.s.1
            private void a(int i, int i2, String str) {
                s sVar = s.this;
                if (((sg.bigo.ads.ad.c) sVar).e || ((sg.bigo.ads.ad.c) sVar).f) {
                    return;
                }
                aVar.a(sVar, i, i2, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(NativeAd nativeAd) {
                Set<Map.Entry<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>>> setEntrySet;
                Map.Entry<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> next;
                sg.bigo.ads.api.core.g gVar = ((sg.bigo.ads.ad.c) s.this).b;
                if (s.this.A != null) {
                    b bVar = s.this.A;
                    sg.bigo.ads.ad.b.c cVar2 = s.this.x;
                    sg.bigo.ads.api.a.l lVar = gVar.b;
                    HashMap map = new HashMap();
                    bVar.a = map;
                    boolean z3 = false;
                    if (cVar2 instanceof sg.bigo.ads.ad.b.b) {
                        sg.bigo.ads.ad.b.b bVar2 = (sg.bigo.ads.ad.b.b) cVar2;
                        sg.bigo.ads.ad.b.d dVar = bVar2.w;
                        sg.bigo.ads.ad.b.d dVar2 = bVar2.x;
                        if (dVar != null) {
                            map.put(cVar2, s.a(s.this, dVar, lVar, dVar.f()));
                            z3 = true;
                        }
                        if (dVar2 != null) {
                            bVar.a.put(cVar2, s.a(s.this, dVar2, lVar, dVar2.f()));
                            z3 = true;
                        }
                    }
                    if (z3) {
                        b bVar3 = s.this.A;
                        Map<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> map2 = bVar3.a;
                        Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a> value = null;
                        if (map2 != null && !map2.isEmpty() && (setEntrySet = bVar3.a.entrySet()) != null && !setEntrySet.isEmpty() && (next = setEntrySet.iterator().next()) != null) {
                            value = next.getValue();
                        }
                        if (value != null) {
                            s.this.y = (sg.bigo.ads.ad.interstitial.a.b) value.first;
                            s.this.z = (sg.bigo.ads.ad.interstitial.a.a) value.second;
                        }
                    }
                }
                if (s.this.y == null || s.this.z == null) {
                    Pair pairA = s.a(s.this, nativeAd, gVar.b, gVar.a);
                    s.this.y = (sg.bigo.ads.ad.interstitial.a.b) pairA.first;
                    s.this.z = (sg.bigo.ads.ad.interstitial.a.a) pairA.second;
                }
                s sVar = s.this;
                if (((sg.bigo.ads.ad.c) sVar).e || ((sg.bigo.ads.ad.c) sVar).f) {
                    return;
                }
                sVar.a(sVar.x, 0);
                aVar.a(s.this);
            }

            public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                a(i, i2, str);
            }

            public final /* synthetic */ void a(Ad ad, boolean z3, int i, int i2, String str, boolean z4) {
                sg.bigo.ads.ad.b.b.a aVar2;
                NativeAd nativeAd = (NativeAd) ad;
                s sVar = s.this;
                if (((sg.bigo.ads.ad.c) sVar).e || ((sg.bigo.ads.ad.c) sVar).f || !(nativeAd instanceof sg.bigo.ads.ad.b.d)) {
                    return;
                }
                boolean z5 = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.b.d) nativeAd).f()).bg() != null || z3;
                if (!(s.this.x instanceof sg.bigo.ads.ad.b.b)) {
                    if (z5) {
                        a(nativeAd);
                        return;
                    } else {
                        if (z4) {
                            a(i, i2, str);
                            return;
                        }
                        return;
                    }
                }
                sg.bigo.ads.ad.b.b bVar = (sg.bigo.ads.ad.b.b) s.this.x;
                if (z5) {
                    sg.bigo.ads.common.n.d.a(1, bVar.new AnonymousClass1(nativeAd));
                } else {
                    if (!z4 || (aVar2 = bVar.y) == null) {
                        return;
                    }
                    aVar2.a(i, i2, str);
                }
            }
        }, 0);
    }

    public final sg.bigo.ads.api.core.p c_() {
        sg.bigo.ads.ad.b.c cVar = this.x;
        return cVar != null ? cVar.c_() : ((sg.bigo.ads.api.b.a) this).V;
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public void destroyInMainThread() {
        super.destroyInMainThread();
        this.x.destroy();
        this.A = null;
    }

    @Nullable
    public String getCreativeId() {
        sg.bigo.ads.ad.b.c cVar = this.x;
        return cVar != null ? cVar.getCreativeId() : "";
    }

    public final boolean n() {
        sg.bigo.ads.ad.b.c cVar = this.x;
        return (cVar != null && cVar.n()) || super.n();
    }

    public final void s() {
        this.x.s();
    }

    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        this.C.a = adInteractionListener;
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final boolean y() {
        return ((sg.bigo.ads.core.a.a) this.x.f()).aQ();
    }
}
