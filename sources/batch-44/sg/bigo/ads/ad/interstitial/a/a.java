package sg.bigo.ads.ad.interstitial.a;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import sg.bigo.ads.ad.banner.g;
import sg.bigo.ads.ad.interstitial.a.b.c;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.core.f.a.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a implements sg.bigo.ads.ad.interstitial.a.b.b, c {
    public boolean a;

    @Nullable
    public sg.bigo.ads.ad.interstitial.a.b.a b;
    public final sg.bigo.ads.ad.interstitial.a.b.a.C0023a c = new sg.bigo.ads.ad.interstitial.a.b.a.C0023a();

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.a.a$a, reason: collision with other inner class name */
    public final class C0022a implements sg.bigo.ads.ad.interstitial.a.b.b.a {
        private C0022a() {
        }

        public /* synthetic */ C0022a(a aVar, byte b) {
            this();
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a() {
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar) {
            a.this.c.a(cVar, 6, 0L);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.c.a(cVar, 0, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void b() {
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void b(@NonNull sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.c.a(cVar, 2, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void c(@NonNull sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.c.a(cVar, 1, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final boolean c() {
            return true;
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void d(@NonNull sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.c.a(cVar, 5, j2);
        }
    }

    public final class b implements c.b {
        private b() {
        }

        public /* synthetic */ b(a aVar, byte b) {
            this();
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar) {
            a.this.c.a(cVar, 6, 0L);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.c.a(cVar, 5, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar, long j2, @Nullable String str, int i, @Nullable String str2) {
            a.this.c.a(cVar, 3, j2, str, i, str2, null);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar, long j2, @Nullable String str, int i, @Nullable String str2, @Nullable String str3) {
            a.this.c.a(cVar, 4, j2, str, i, str2, str3);
        }
    }

    public a(boolean z, @NonNull Ad ad, @NonNull l lVar, @NonNull sg.bigo.ads.api.core.c cVar, @Nullable sg.bigo.ads.core.player.c cVar2, @Nullable p pVar) {
        sg.bigo.ads.core.f.a.a.a aVarA;
        sg.bigo.ads.core.f.a.a aVar;
        String str;
        byte b2 = 0;
        if (!cVar.ar() && !lVar.t()) {
            str = "render companion disable due to slot switch off";
        } else if (z) {
            str = "render companion disable due to playable";
        } else if (cVar.x() == 3 || cVar.x() == 4 || cVar.x() == 12 || cVar.x() == 20) {
            sg.bigo.ads.core.f.a.a.a aVarA2 = null;
            if (ad instanceof sg.bigo.ads.core.a.a) {
                sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) ad;
                sg.bigo.ads.core.f.a.a.a aVarBm = aVar2.bm();
                aVarA2 = aVar2.bl();
                aVarA = aVarBm;
            } else {
                aVarA = null;
            }
            if ((aVarA2 == null || !aVarA2.a()) && ((aVarA == null || !aVarA.a()) && pVar != null)) {
                Iterator it = pVar.A.iterator();
                while (it.hasNext() && ((aVar = (sg.bigo.ads.core.f.a.a) it.next()) == null || (((aVarA2 = sg.bigo.ads.core.f.a.a.a(aVar.b)) == null || !aVarA2.a()) && ((aVarA = aVar.a()) == null || !aVarA.a())))) {
                }
            }
            sg.bigo.ads.core.f.a.a.a aVar3 = aVarA;
            if (aVarA2 != null && aVarA2.a()) {
                sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", "render companion init with image.");
                this.b = new sg.bigo.ads.ad.interstitial.a.a.c(ad, cVar, cVar2, pVar, new b(this, b2));
            }
            if (this.b == null && aVar3 != null && aVar3.a()) {
                sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", "render companion init with html.");
                this.b = new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, cVar2, pVar, aVar3, new C0022a(this, b2));
            }
            this.a = this.b != null;
            str = "The ad with slot: " + lVar.l() + ", pid: " + lVar.n() + " isRenderable: " + this.a;
        } else {
            str = "render companion disable due to invalid type";
        }
        sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", str);
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    @Nullable
    public final View a() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.a && (aVar = this.b) != null) {
            return aVar.a();
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void a(int i) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.a && (aVar = this.b) != null) {
            aVar.a(i);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void a(int i, int i2) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.a && (aVar = this.b) != null) {
            aVar.a(i, i2);
        }
    }

    public final void a(g gVar) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar instanceof sg.bigo.ads.ad.interstitial.a.a.b) {
            ((sg.bigo.ads.ad.interstitial.a.a.b) aVar).g = gVar;
        }
    }

    public final void a(c.a aVar) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar2 = this.b;
        if (aVar2 instanceof sg.bigo.ads.ad.interstitial.a.a.c) {
            ((sg.bigo.ads.ad.interstitial.a.a.c) aVar2).f = aVar;
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean a(Context context) {
        sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", "tyr to start preload end page resource.");
        if (!this.a) {
            sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", "end page resource is unavailable.");
            return false;
        }
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            return aVar.a(context);
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean b() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.a && (aVar = this.b) != null) {
            return aVar.b();
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void c() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void d() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void e() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void f() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            aVar.f();
        }
    }
}
