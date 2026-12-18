package sg.bigo.ads.ad.interstitial.a;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import sg.bigo.ads.ad.banner.g;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.core.f.a.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b implements sg.bigo.ads.ad.interstitial.a.b.b {
    public final boolean a;
    public Runnable c;
    public InterfaceC0016b d;

    @NonNull
    public final sg.bigo.ads.ad.interstitial.a.a.b f;
    public boolean b = false;
    public final sg.bigo.ads.ad.interstitial.a.b.a.a e = new sg.bigo.ads.ad.interstitial.a.b.a.a();

    public final class a implements sg.bigo.ads.ad.interstitial.a.b.b.a {
        private a() {
        }

        public /* synthetic */ a(b bVar, byte b) {
            this();
        }

        public final void a() {
            Runnable runnable = b.this.c;
            if (runnable != null) {
                runnable.run();
            }
        }

        public final void a(@NonNull c cVar) {
            b.this.e.a(cVar, 6, 0L);
        }

        public final void a(@NonNull c cVar, long j) {
            b.this.e.a(cVar, 0, j);
        }

        public final void b() {
            InterfaceC0016b interfaceC0016b = b.this.d;
            if (interfaceC0016b != null) {
                interfaceC0016b.a();
            }
        }

        public final void b(@NonNull c cVar, long j) {
            b.this.e.a(cVar, 2, j);
        }

        public final void c(@NonNull c cVar, long j) {
            b.this.e.a(cVar, 1, j);
        }

        public final boolean c() {
            return false;
        }

        public final void d(@NonNull c cVar, long j) {
            b.this.e.a(cVar, 5, j);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0016b {
        void a();
    }

    public b(@NonNull Ad ad, @NonNull l lVar, @NonNull c cVar, @Nullable sg.bigo.ads.core.player.c cVar2, @Nullable p pVar) {
        sg.bigo.ads.core.f.a.a aVar;
        byte b = 0;
        sg.bigo.ads.core.f.a.a.a aVarBm = ad instanceof sg.bigo.ads.core.a.a ? ((sg.bigo.ads.core.a.a) ad).bm() : null;
        if ((aVarBm == null || !aVarBm.a()) && pVar != null) {
            Iterator it = pVar.A.iterator();
            while (it.hasNext() && ((aVar = (sg.bigo.ads.core.f.a.a) it.next()) == null || (aVarBm = aVar.a()) == null || !aVarBm.a())) {
            }
        }
        sg.bigo.ads.core.f.a.a.a aVar2 = aVarBm;
        boolean zS = lVar.s();
        boolean zAc = cVar.ac();
        boolean z = aVar2 != null && aVar2.a();
        int iX = cVar.x();
        boolean z3 = (zS || cVar.ar()) && zAc && z && (iX == 3 || iX == 4 || iX == 12 || iX == 20);
        this.a = z3;
        this.f = z3 ? new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, cVar2, pVar, aVar2, new a(this, b)) : new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, null, null, null, null);
        sg.bigo.ads.common.t.a.a(0, 3, "PlayableAdCompanion", "The ad with slot: " + lVar.l() + ", pid: " + lVar.n() + " is playable: " + z3);
    }

    public b(@NonNull Ad ad, @NonNull l lVar, @NonNull sg.bigo.ads.core.f.a.a.a aVar, @NonNull c cVar, @Nullable sg.bigo.ads.core.player.c cVar2, @Nullable p pVar) {
        byte b = 0;
        boolean z = cVar.x() == 3 || cVar.x() == 4 || cVar.x() == 20;
        this.a = z;
        if (z) {
            this.f = new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, cVar2, pVar, aVar, new a(this, b));
        } else {
            this.f = new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, null, null, null, null);
        }
        sg.bigo.ads.common.t.a.a(0, 3, "PlayableAdCompanion", "The ad with slot: " + lVar.l() + ", pid: " + lVar.n() + " is playable: " + z);
    }

    @Nullable
    public final View a() {
        return this.f.i;
    }

    public final void a(int i) {
        if (i == 1) {
            this.b = true;
        }
        this.f.a(i);
    }

    public final void a(int i, int i2) {
        this.f.a(i, i2);
    }

    public final void a(Runnable runnable) {
        if (this.c == runnable) {
            this.c = null;
        }
    }

    public final void a(g gVar) {
        this.f.g = gVar;
    }

    public final boolean a(Context context) {
        if (this.a) {
            return this.f.a(context);
        }
        return false;
    }

    public final boolean b() {
        if (this.a) {
            return this.f.b();
        }
        return false;
    }

    public final void c() {
        this.f.c();
    }

    public final void d() {
        this.f.d();
    }

    public final void e() {
        this.f.e();
        this.d = null;
    }

    public final void f() {
        this.f.f();
    }
}
