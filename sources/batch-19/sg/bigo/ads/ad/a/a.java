package sg.bigo.ads.ad.a;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.ad.b.a.c;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.IconAds;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.a.h;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.b;
import sg.bigo.ads.api.b.e;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.d;
import sg.bigo.ads.common.utils.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a extends e<IconAds, sg.bigo.ads.core.a.a> implements IconAds {
    public final c[] a;
    private long c;
    private final d d;
    private final AtomicBoolean e;
    private final AtomicBoolean f;
    private final AtomicBoolean g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f63j;
    private int k;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.a.a$a, reason: collision with other inner class name */
    public static class C0020a implements AdInteractionListener {
        public final c a;
        public final d b;

        public C0020a(c cVar, d dVar) {
            this.a = cVar;
            this.b = dVar;
        }

        public final void onAdClicked() {
            d dVar = this.b;
            if (dVar != null) {
                dVar.b(this.a);
            }
        }

        public final void onAdClosed() {
            d dVar = this.b;
            if (dVar != null) {
                dVar.d(this.a);
            }
        }

        public final void onAdError(@NonNull AdError adError) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(this.a, adError);
            }
        }

        public final void onAdImpression() {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(this.a);
            }
        }

        public final void onAdOpened() {
            d dVar = this.b;
            if (dVar != null) {
                dVar.c(this.a);
            }
        }
    }

    public a(b bVar, g... gVarArr) {
        super(bVar);
        this.d = new d() { // from class: sg.bigo.ads.ad.a.a.1
            public final void a(@NonNull NativeAd nativeAd) {
                a.a(a.this, nativeAd);
                if (a.this.f63j != null) {
                    a.this.f63j.a(nativeAd);
                }
            }

            public final void a(@NonNull NativeAd nativeAd, @NonNull AdError adError) {
                if (a.this.f63j != null) {
                    a.this.f63j.a(nativeAd, adError);
                }
            }

            public final void b(@NonNull NativeAd nativeAd) {
                if (a.this.f63j != null) {
                    a.this.f63j.b(nativeAd);
                }
            }

            public final void c(@NonNull NativeAd nativeAd) {
                if (a.this.f63j != null) {
                    a.this.f63j.c(nativeAd);
                }
            }

            public final void d(@NonNull NativeAd nativeAd) {
                if (a.this.f63j != null) {
                    a.this.f63j.d(nativeAd);
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        for (g gVar : gVarArr) {
            sg.bigo.ads.ad.b.c cVarA = sg.bigo.ads.ad.b.a.a(gVar);
            if (cVarA instanceof c) {
                arrayList.add((c) cVarA);
            }
        }
        c[] cVarArr = new c[arrayList.size()];
        k.a(arrayList, cVarArr);
        this.a = cVarArr;
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.k = 1;
    }

    private void a(String str) {
        sg.bigo.ads.core.b.b.a().a(str, sg.bigo.ads.core.b.a.a(str, ((sg.bigo.ads.api.b.a) this).Q.h(), ((sg.bigo.ads.api.b.a) this).Q, null, null, null, null, this));
    }

    public static /* synthetic */ void a(a aVar, NativeAd nativeAd) {
        if (aVar.h.compareAndSet(false, true)) {
            aVar.c = SystemClock.elapsedRealtime();
            aVar.a("impression");
            if (nativeAd instanceof c) {
                c cVar = (c) nativeAd;
                sg.bigo.ads.core.d.b.a(((sg.bigo.ads.ad.c) cVar).b.e, aVar, (String) cVar.b("show_proportion", ""), cVar.i(), ((Integer) cVar.b("render_style", 0)).intValue(), cVar.u(), ((Long) cVar.b("attach_render_cost", -1L)).longValue(), SystemClock.elapsedRealtime() - ((sg.bigo.ads.ad.c) cVar).k, -1, -1, -1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public sg.bigo.ads.core.a.a f() {
        for (c cVar : this.a) {
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) cVar.f();
            if (aVar != null) {
                return aVar;
            }
        }
        return null;
    }

    public final void a(int i, int i2, String str) {
        if (this.g.compareAndSet(false, true)) {
            for (c cVar : this.a) {
                if (cVar != null) {
                    cVar.a(i, i2, str);
                }
            }
            sg.bigo.ads.core.d.b.a(this, i, i2, str);
        }
    }

    public final void a(String str, String str2, int i) {
        if (this.i.compareAndSet(false, true)) {
            sg.bigo.ads.core.d.b.a(this, str, str2, i);
        }
    }

    public final void a(@NonNull final sg.bigo.ads.api.b.d.a<IconAds> aVar) {
        final HashSet hashSet = new HashSet(Arrays.asList(this.a));
        final HashSet hashSet2 = new HashSet();
        final sg.bigo.ads.api.b.d.a<IconAds> aVar2 = new sg.bigo.ads.api.b.d.a<IconAds>() { // from class: sg.bigo.ads.ad.a.a.2
            private void a() {
                if (k.a(hashSet)) {
                    if (k.a(hashSet2)) {
                        aVar.a(a.this, AnalyticsListener.EVENT_VIDEO_DISABLED, 1500, "all icon ads are invalid.");
                    } else {
                        aVar.a(a.this);
                    }
                }
            }

            public final /* bridge */ /* synthetic */ void a(Ad ad) {
                a();
            }

            public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                a();
            }

            public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                a();
            }
        };
        for (c cVar : this.a) {
            cVar.a(this);
            cVar.b("filled");
            cVar.b("impression");
            cVar.c("06002008");
            cVar.c("06002010");
            cVar.c("06002029");
            cVar.setAdInteractionListener(new C0020a(cVar, this.d));
            cVar.a(new sg.bigo.ads.api.b.d.a<NativeAd>() { // from class: sg.bigo.ads.ad.a.a.3
                public final /* synthetic */ void a(Ad ad) {
                    NativeAd nativeAd = (NativeAd) ad;
                    hashSet.remove(nativeAd);
                    hashSet2.add(nativeAd);
                    aVar2.a(a.this);
                }

                public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    hashSet.remove((NativeAd) ad);
                    aVar2.a(a.this, i, i2, str);
                }

                public final /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                    NativeAd nativeAd = (NativeAd) ad;
                    hashSet.remove(nativeAd);
                    hashSet2.add(nativeAd);
                    aVar2.a(a.this, z, i, i2, str, z2);
                }
            });
        }
    }

    public final sg.bigo.ads.api.core.c[] a() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : this.a) {
            arrayList.add(cVar.f());
        }
        sg.bigo.ads.api.core.c[] cVarArr = new sg.bigo.ads.api.core.c[arrayList.size()];
        k.a(arrayList, cVarArr);
        return cVarArr;
    }

    public final void b() {
        if (this.e.compareAndSet(false, true)) {
            Object obj = ((sg.bigo.ads.api.b.a) this).Q;
            if (obj instanceof sg.bigo.ads.api.b.c) {
                this.k = ((sg.bigo.ads.api.b.c) obj).l();
            }
            boolean zBooleanValue = false;
            for (c cVar : this.a) {
                if (cVar != null) {
                    cVar.b();
                    zBooleanValue |= ((Boolean) cVar.b("is_cache", Boolean.FALSE)).booleanValue();
                }
            }
            sg.bigo.ads.core.d.b.a(this, zBooleanValue);
        }
    }

    public final void c() {
        if (this.f.compareAndSet(false, true)) {
            for (c cVar : this.a) {
                if (cVar != null) {
                    cVar.c();
                }
            }
            a("filled");
        }
    }

    public final String d() {
        return "";
    }

    public final void destroy() {
        for (c cVar : this.a) {
            cVar.destroy();
        }
        sg.bigo.ads.core.d.b.a(f(), SystemClock.elapsedRealtime() - this.c);
    }

    public final long e() {
        h hVar = i.a;
        if (hVar != null) {
            return hVar.i();
        }
        return 0L;
    }

    public final double g() {
        double dG = 0.0d;
        for (c cVar : this.a) {
            dG += cVar.g();
        }
        return dG;
    }

    @Nullable
    public final AdBid getBid() {
        return null;
    }

    @Nullable
    public final String getCreativeId() {
        return "";
    }

    @Nullable
    public final String getExtraInfo(String str) {
        sg.bigo.ads.core.a.a aVarF = f();
        return aVarF != null ? aVarF.b(str) : "";
    }

    public final NativeAd[] getNativeAds() {
        c[] cVarArr = this.a;
        return (NativeAd[]) Arrays.copyOf(cVarArr, cVarArr.length);
    }

    public final int h() {
        return this.k;
    }

    public final int i() {
        return this.a.length;
    }

    public final boolean isExpired() {
        for (c cVar : this.a) {
            if (!cVar.isExpired()) {
                return false;
            }
        }
        return true;
    }

    public final int j() {
        int i = 0;
        for (c cVar : this.a) {
            if (!cVar.x) {
                i++;
            }
        }
        return i;
    }

    @Deprecated
    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
    }

    public final void setAdInteractionListener(d dVar) {
        this.f63j = dVar;
    }
}
