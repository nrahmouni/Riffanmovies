package sg.bigo.ads.ad.b;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.a.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b extends d {

    @Nullable
    public d w;

    @Nullable
    public d x;

    @Nullable
    public a y;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.b.b$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ NativeAd a;

        public AnonymousClass1(NativeAd nativeAd) {
            this.a = nativeAd;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b.this.y != null) {
                b.this.y.a(this.a);
            }
        }
    }

    public abstract class a {

        @NonNull
        public final sg.bigo.ads.api.b.d.a<NativeAd> a;

        @NonNull
        public final sg.bigo.ads.api.b.d.a<NativeAd> b;

        @NonNull
        public final sg.bigo.ads.api.b.d.a<NativeAd> c;

        @NonNull
        public final List<d> d = new ArrayList();

        @NonNull
        public final String[] e = {"", ""};

        @NonNull
        private final List<sg.bigo.ads.common.p.g> k = new ArrayList();
        public int f = 0;
        public int g = 0;
        public boolean h = false;
        public boolean i = false;

        public a(@NonNull final sg.bigo.ads.api.b.d.a<NativeAd> aVar) {
            this.c = aVar;
            this.a = new sg.bigo.ads.api.b.d.a<NativeAd>() { // from class: sg.bigo.ads.ad.b.b.a.1
                public final /* synthetic */ void a(Ad ad) {
                    final NativeAd nativeAd = (NativeAd) ad;
                    sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.b.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.a(nativeAd);
                        }
                    });
                }

                public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    a.this.a(i, i2, str);
                }

                public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z3) {
                    aVar.a((NativeAd) ad, z, i, i2, str, z3);
                }
            };
            this.b = new sg.bigo.ads.api.b.d.a<NativeAd>() { // from class: sg.bigo.ads.ad.b.b.a.2
                public final /* synthetic */ void a(Ad ad) {
                    final NativeAd nativeAd = (NativeAd) ad;
                    sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.b.a.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.a(nativeAd);
                        }
                    });
                }

                public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    a.this.a(i, i2, str);
                }

                public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z3) {
                    aVar.a((NativeAd) ad, z, i, i2, str, z3);
                }
            };
        }

        private void a(@NonNull final d dVar) {
            final String strAS;
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) dVar.f();
            if (aVar != null) {
                strAS = aVar.aS();
                if (TextUtils.isEmpty(strAS) || !URLUtil.isNetworkUrl(strAS)) {
                    strAS = aVar.ay();
                }
            } else {
                strAS = null;
            }
            if (TextUtils.isEmpty(strAS) || !URLUtil.isNetworkUrl(strAS)) {
                return;
            }
            sg.bigo.ads.common.p.g gVar = new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.b.b.a.3
                public final void a(int i, @NonNull String str, String str2) {
                }

                public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                    if (dVar == b.this.w) {
                        a.this.e[0] = strAS;
                    } else if (dVar == b.this.x) {
                        a.this.e[1] = strAS;
                    }
                }
            };
            this.k.add(gVar);
            sg.bigo.ads.common.p.e.a(((sg.bigo.ads.ad.c) b.this).b.e, strAS, aVar.al(), gVar);
        }

        public final sg.bigo.ads.api.b.d.a<NativeAd> a() {
            return this.a;
        }

        public final void a(final int i, final int i2, final String str) {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.b.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) b.this.f();
                    if (aVar != null) {
                        String str2 = str;
                        if (str2 == null) {
                            str2 = "";
                        }
                        aVar.c(str2);
                    }
                    a aVar2 = a.this;
                    int i3 = aVar2.g + 1;
                    aVar2.g = i3;
                    if (aVar2.h || aVar2.i) {
                        return;
                    }
                    int i4 = aVar2.f;
                    if (i3 + i4 == 2) {
                        sg.bigo.ads.api.b.d.a<NativeAd> aVar3 = aVar2.c;
                        b bVar = b.this;
                        if (i4 > 0) {
                            aVar3.a(bVar);
                            a.this.h = true;
                        } else {
                            aVar3.a(bVar, i, i2, str);
                            a.this.i = true;
                        }
                    }
                }
            });
        }

        public final void a(NativeAd nativeAd) {
            if ((nativeAd instanceof d) && !this.d.contains(nativeAd)) {
                d dVar = (d) nativeAd;
                if (nativeAd == b.this.w) {
                    this.d.add(0, dVar);
                } else {
                    this.d.add(dVar);
                }
                a(dVar);
            }
            c();
        }

        public final sg.bigo.ads.api.b.d.a<NativeAd> b() {
            return this.b;
        }

        public abstract void c();
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.b.b$b, reason: collision with other inner class name */
    public class C0014b extends a {
        public C0014b(sg.bigo.ads.api.b.d.a<NativeAd> aVar) {
            super(aVar);
        }

        @Override // sg.bigo.ads.ad.b.b.a
        public final void c() {
            int i = this.f + 1;
            this.f = i;
            if (this.h || this.i || i + this.g != 2) {
                return;
            }
            this.c.a(b.this);
            this.h = true;
        }
    }

    public class c extends a {
        public c(sg.bigo.ads.api.b.d.a<NativeAd> aVar) {
            super(aVar);
        }

        @Override // sg.bigo.ads.ad.b.b.a
        public final void c() {
            this.f++;
            if (this.h || this.i) {
                return;
            }
            this.c.a(b.this);
            this.h = true;
        }
    }

    public b(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        sg.bigo.ads.api.core.c cVarF = f();
        List listAm = cVarF.am();
        this.w = new d(gVar.a(cVarF));
        if (listAm == null || listAm.size() <= 0) {
            return;
        }
        this.x = new d(gVar.a((sg.bigo.ads.api.core.c) listAm.get(0)));
    }

    public final void a(int i) {
        super.a(i);
        d dVar = this.w;
        if (dVar != null) {
            dVar.a(i);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.a(i);
        }
    }

    public final void a(sg.bigo.ads.api.b.a aVar) {
        super.a(aVar);
        d dVar = this.w;
        if (dVar != null) {
            dVar.a(aVar);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.a(aVar);
        }
    }

    public final void a(@NonNull sg.bigo.ads.api.b.d.a<NativeAd> aVar, int i) {
        m mVarE;
        if (aVar == null) {
            return;
        }
        d dVar = this.w;
        d dVar2 = this.x;
        int iA = 0;
        int i2 = dVar == null ? 0 : 1;
        if (dVar2 != null) {
            i2++;
        }
        if (i2 == 0) {
            aVar.a(this, 1023, 10205, "Double video empty ads.");
            return;
        }
        if (i2 == 1) {
            if (dVar == null) {
                dVar = dVar2;
            }
            dVar.a(aVar, i);
            return;
        }
        sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) f();
        if (aVar2 != null && (mVarE = aVar2.e()) != null) {
            iA = mVarE.a("multi_ads.ad_fill_tactic");
        }
        a c0014b = iA == 2 ? new C0014b(aVar) : new c(aVar);
        dVar.a(c0014b.a(), i);
        dVar2.a(c0014b.b(), i);
        this.y = c0014b;
    }

    public final void a(boolean z) {
        super.a(z);
        d dVar = this.w;
        if (dVar != null) {
            dVar.a(z);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.a(z);
        }
    }

    public final void a(boolean z, boolean z3) {
        super.a(z, z3);
        d dVar = this.w;
        if (dVar != null) {
            dVar.a(z, z3);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.a(z, z3);
        }
    }

    public final void b(int i) {
        super.b(i);
        d dVar = this.w;
        if (dVar != null) {
            dVar.b(i);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.b(i);
        }
    }

    public final void b(Activity activity) {
        super.b(activity);
        d dVar = this.w;
        if (dVar != null) {
            dVar.b(activity);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.b(activity);
        }
    }

    public final void b(boolean z) {
        super.b(z);
        d dVar = this.w;
        if (dVar != null) {
            dVar.b(z);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.b(z);
        }
    }

    public final void c(int i) {
        super.c(i);
        d dVar = this.w;
        if (dVar != null) {
            dVar.c(i);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.c(i);
        }
    }

    public final void destroyInMainThread() {
        super.destroyInMainThread();
        d dVar = this.w;
        if (dVar != null) {
            dVar.destroy();
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.destroy();
        }
        if (((sg.bigo.ads.ad.c) this).p) {
            return;
        }
        ((sg.bigo.ads.ad.c) this).p = true;
        sg.bigo.ads.core.d.b.a(f(), SystemClock.elapsedRealtime() - ((sg.bigo.ads.ad.c) this).j);
    }

    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        d dVar = this.w;
        if (dVar != null) {
            dVar.setAdInteractionListener(adInteractionListener);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.setAdInteractionListener(adInteractionListener);
        }
    }

    @Nullable
    public final List<d> x() {
        a aVar = this.y;
        if (aVar != null) {
            return aVar.d;
        }
        return null;
    }
}
