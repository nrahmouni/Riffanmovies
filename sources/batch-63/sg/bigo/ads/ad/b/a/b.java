package sg.bigo.ads.ad.b.a;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.f.a.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends sg.bigo.ads.ad.b.d {
    private boolean W;
    private boolean X;
    private a w;
    private sg.bigo.ads.api.b.d.a<NativeAd> x;
    private boolean y;

    public b(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.y = false;
        this.W = false;
        this.X = false;
        this.w = new a(gVar);
    }

    public static /* synthetic */ void a(b bVar) {
        bVar.y = true;
        if (!bVar.X || bVar.W || ((sg.bigo.ads.ad.c) bVar).h) {
            return;
        }
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.b.a.b.2
            @Override // java.lang.Runnable
            public final void run() {
                if (((sg.bigo.ads.ad.b.c) b.this).E != null) {
                    b.d(b.this);
                    b.this.w.a(((sg.bigo.ads.ad.b.c) b.this).E);
                }
            }
        });
    }

    public static /* synthetic */ void b(b bVar) {
        bVar.W = true;
        if (!bVar.X || ((sg.bigo.ads.ad.c) bVar).h) {
            return;
        }
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.b.a.b.3
            @Override // java.lang.Runnable
            public final void run() {
                b.d(b.this);
                if (((sg.bigo.ads.ad.b.d) b.this).J == null || ((sg.bigo.ads.ad.b.c) b.this).E == null) {
                    return;
                }
                b bVar2 = b.this;
                b.super.a(((sg.bigo.ads.ad.b.c) bVar2).E);
            }
        });
    }

    public static /* synthetic */ void d(b bVar) {
        MediaView mediaView = ((sg.bigo.ads.ad.b.c) bVar).E;
        if (mediaView != null) {
            View viewFindViewWithTag = mediaView.findViewWithTag("blur_image_view");
            ((sg.bigo.ads.ad.b.c) bVar).E.removeAllViews();
            if (viewFindViewWithTag != null) {
                u.a(viewFindViewWithTag, ((sg.bigo.ads.ad.b.c) bVar).E, null, 0);
            }
        }
    }

    @NonNull
    public final k E() {
        return new k(0, 1);
    }

    public final void a() {
        super.a();
        this.w.a();
    }

    public final void a(@NonNull ViewGroup viewGroup, MediaView mediaView, @Nullable View view, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list, int i, @Nullable View... viewArr) {
        super.a(viewGroup, mediaView, view, adOptionsView, list, i, viewArr);
        this.X = true;
        mediaView.setMediaAreaClickable(true);
        mediaView.b().a(false);
        u.a(((sg.bigo.ads.ad.c) this).c, ((sg.bigo.ads.ad.b.c) this).B);
    }

    public final void a(@Nullable final MediaView mediaView) {
        if (mediaView == null) {
            return;
        }
        if (this.W && ((sg.bigo.ads.ad.b.d) this).J != null) {
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.b.a.b.4
                @Override // java.lang.Runnable
                public final void run() {
                    mediaView.removeAllViews();
                    b.super.a(mediaView);
                }
            });
        } else if (this.y) {
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.b.a.b.5
                @Override // java.lang.Runnable
                public final void run() {
                    mediaView.removeAllViews();
                    b.this.w.a(mediaView);
                }
            });
        }
    }

    public final void a(@NonNull final sg.bigo.ads.api.b.d.a<NativeAd> aVar, int i) {
        sg.bigo.ads.api.b.d.a<NativeAd> aVar2 = new sg.bigo.ads.api.b.d.a<NativeAd>() { // from class: sg.bigo.ads.ad.b.a.b.1
            public final /* synthetic */ void a(Ad ad) {
                NativeAd nativeAd = (NativeAd) ad;
                aVar.a(nativeAd);
                if (nativeAd instanceof a) {
                    b.a(b.this);
                } else if (nativeAd instanceof b) {
                    b.b(b.this);
                }
            }

            public final /* bridge */ /* synthetic */ void a(Ad ad, int i2, int i3, String str) {
                aVar.a((NativeAd) ad, i2, i3, str);
            }

            public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i2, int i3, String str, boolean z2) {
            }
        };
        this.x = aVar2;
        super.a(aVar2, i);
    }

    public final void h() {
        if (((sg.bigo.ads.ad.b.c) this).z > 0) {
            a("attach_render_cost", Long.valueOf(SystemClock.elapsedRealtime() - ((sg.bigo.ads.ad.b.c) this).z));
        }
        super.h();
    }

    public final String i() {
        View view = ((sg.bigo.ads.ad.c) this).c;
        if (view == null) {
            return kf.b.ANONYMOUS_REGION_ID;
        }
        return view.getWidth() > ((sg.bigo.ads.ad.c) this).c.getHeight() * 2 ? "320x50" : "300x250";
    }

    public final void y() {
        this.w.a(this.x, 0);
        sg.bigo.ads.ad.b.c.b bVar = ((sg.bigo.ads.ad.b.c) this).A;
        if (bVar != null) {
            bVar.a();
        }
    }
}
