package sg.bigo.ads.ad.splash.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.List;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.a.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g implements c {
    public sg.bigo.ads.ad.interstitial.a.b b;
    public sg.bigo.ads.ad.interstitial.a.a c;
    public int g;

    @NonNull
    private final sg.bigo.ads.ad.splash.b h;
    public int a = c.a.a;
    public boolean d = false;
    public int e = 1;
    public boolean f = false;

    public static class a implements sg.bigo.ads.ad.banner.g {
        private final int a = 13;
        private int b = 6;
        private final sg.bigo.ads.ad.splash.b c;

        public a(@NonNull sg.bigo.ads.ad.splash.b bVar) {
            this.c = bVar;
        }

        public final void a() {
            this.c.d(this.b);
        }

        public final void a(String str) {
        }

        public final void a(sg.bigo.ads.common.i iVar, sg.bigo.ads.api.core.e eVar) {
            this.c.w.a(iVar, this.a, this.b, eVar);
        }

        public final void b() {
        }
    }

    public g(@NonNull final sg.bigo.ads.ad.splash.b bVar, @NonNull l lVar, @NonNull sg.bigo.ads.api.core.c cVar) {
        int i = 0;
        int i2 = 1;
        this.g = 0;
        this.h = bVar;
        sg.bigo.ads.ad.b.c cVar2 = bVar.w;
        boolean z = cVar2 instanceof sg.bigo.ads.ad.b.d;
        sg.bigo.ads.ad.interstitial.a.b bVar2 = new sg.bigo.ads.ad.interstitial.a.b(cVar2, lVar, cVar, z ? ((sg.bigo.ads.ad.b.d) cVar2).I : null, z ? ((sg.bigo.ads.ad.b.d) cVar2).J : null);
        this.b = bVar2;
        sg.bigo.ads.ad.interstitial.a.a aVar = new sg.bigo.ads.ad.interstitial.a.a(bVar2.a, cVar2, lVar, cVar, z ? ((sg.bigo.ads.ad.b.d) cVar2).I : null, z ? ((sg.bigo.ads.ad.b.d) cVar2).J : null);
        this.c = aVar;
        if (this.b.a) {
            i = 1;
        } else if (aVar.a) {
            i = 2;
        }
        this.g = i;
        cVar.d(i);
        if (!this.b.a && !(this.c.b instanceof sg.bigo.ads.ad.interstitial.a.a.b)) {
            i2 = 2;
        }
        cVar.e(i2);
        sg.bigo.ads.ad.interstitial.a.b bVar3 = this.b;
        if (bVar3 != null) {
            bVar3.a(new a(bVar));
            this.b.a(bVar.b.f);
        }
        sg.bigo.ads.ad.interstitial.a.a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.a(new a(bVar));
            this.c.a(new sg.bigo.ads.ad.interstitial.a.b.c.a() { // from class: sg.bigo.ads.ad.splash.a.g.1
                public final void a(sg.bigo.ads.common.i iVar, sg.bigo.ads.api.core.e eVar) {
                    bVar.w.a(iVar, 15, 9, eVar);
                }
            });
            this.c.a(bVar.b.f);
        }
    }

    private boolean f() {
        sg.bigo.ads.ad.interstitial.a.b bVar = this.b;
        if (bVar == null || !bVar.a || !bVar.b()) {
            return false;
        }
        sg.bigo.ads.ad.interstitial.a.b bVar2 = this.b;
        return (bVar2.b || bVar2.f.i == null) ? false : true;
    }

    private boolean g() {
        sg.bigo.ads.ad.interstitial.a.a aVar = this.c;
        return aVar != null && aVar.a && aVar.b() && this.c.a() != null;
    }

    public final void a() {
    }

    public final void a(Runnable runnable) {
        sg.bigo.ads.ad.interstitial.a.b bVar = this.b;
        if (bVar != null) {
            bVar.a(runnable);
        }
    }

    public final void a(boolean z) {
        if (z) {
            if (this.f) {
                sg.bigo.ads.ad.interstitial.a.b bVar = this.b;
                if (bVar != null) {
                    bVar.f.c();
                    return;
                }
                return;
            }
            sg.bigo.ads.ad.interstitial.a.a aVar = this.c;
            if (aVar != null) {
                aVar.c();
                return;
            }
            return;
        }
        if (this.f) {
            sg.bigo.ads.ad.interstitial.a.b bVar2 = this.b;
            if (bVar2 != null) {
                bVar2.f.d();
                return;
            }
            return;
        }
        sg.bigo.ads.ad.interstitial.a.a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.d();
        }
    }

    public final void a(boolean z, @NonNull ViewGroup viewGroup, int i) {
        this.a = z ? c.a.b : c.a.c;
        if (z) {
            if (this.e == 2) {
                viewGroup.removeViewAt(1);
            }
            int i2 = 5;
            if (f()) {
                View view = this.b.f.i;
                viewGroup.addView(view, 1, new FrameLayout.LayoutParams(-1, -1));
                if (view != null) {
                    view.setTag(19);
                }
                this.b.a(1);
                this.d = true;
                this.f = true;
            } else {
                View viewA = this.c.a();
                viewGroup.addView(viewA, 1, new FrameLayout.LayoutParams(-1, -1));
                if (viewA != null) {
                    viewA.setTag(20);
                }
                this.c.a(1);
                this.d = true;
                i2 = 7;
            }
            int i3 = this.e == 2 ? 9 : 8;
            sg.bigo.ads.core.d.b.a(this.h.w.f(), i2, i);
            this.h.w.a(viewGroup, (MediaView) null, (ImageView) null, (AdOptionsView) null, (List<View>) null, i3, null);
        }
    }

    public final void b() {
    }

    public final void c() {
        this.a = c.a.d;
        sg.bigo.ads.ad.interstitial.a.b bVar = this.b;
        if (bVar != null) {
            bVar.e();
            this.b = null;
        }
        sg.bigo.ads.ad.interstitial.a.a aVar = this.c;
        if (aVar != null) {
            aVar.e();
            this.c = null;
        }
    }

    @NonNull
    public final int d() {
        return this.a;
    }

    public final boolean e() {
        return f() || g();
    }
}
