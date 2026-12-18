package da;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Toast;
import chuangyuan.ycj.videolibrary.widget.VideoPlayerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.ui.mine.share.ExtensionShareActivity;
import com.pp.hls;
import com.safedk.android.utils.Logger;
import com.wangxiong.sdk.view.RewardVideoLoader;
import io.bidmachine.media3.exoplayer.Renderer;

/* JADX INFO: compiled from: PopUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a0 {

    /* JADX INFO: compiled from: PopUtil.java */
    public class a implements fa.i {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ boolean[] b;
        public final /* synthetic */ boolean[] c;
        public final /* synthetic */ sa.d d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Handler f18e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ fa.h f19f;
        public final /* synthetic */ boolean g;
        public final /* synthetic */ AdInfoDetailEntry h;
        public final /* synthetic */ int i;
        public final /* synthetic */ int j;
        public final /* synthetic */ int[] k;
        public final /* synthetic */ Activity l;

        /* JADX INFO: renamed from: da.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PopUtil.java */
        public class RunnableC0000a implements Runnable {
            public RunnableC0000a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                nj.a.a().b(new j9.e(a.this.g, false));
                a aVar = a.this;
                if (aVar.k[0] == 1) {
                    aVar.l.setRequestedOrientation(0);
                    a.this.l.getWindow().getDecorView().setSystemUiVisibility(0);
                }
            }
        }

        public a(boolean[] zArr, boolean[] zArr2, boolean[] zArr3, sa.d dVar, Handler handler, fa.h hVar, boolean z, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, int[] iArr, Activity activity) {
            this.a = zArr;
            this.b = zArr2;
            this.c = zArr3;
            this.d = dVar;
            this.f18e = handler;
            this.f19f = hVar;
            this.g = z;
            this.h = adInfoDetailEntry;
            this.i = i;
            this.j = i2;
            this.k = iArr;
            this.l = activity;
        }

        public void a() {
            if (this.g) {
                da.c.c(3, this.h.getAd_type(), this.h.getAd_source_id(), 13, this.h.getAd_id(), 1, this.i, this.j);
            } else {
                da.c.c(3, this.h.getAd_type(), this.h.getAd_source_id(), 4, this.h.getAd_id(), 1, this.i, this.j);
            }
        }

        public void b() {
            Log.e("wangyi", "激励视频广告关闭");
            l0.L0(l0.F() + 1);
            nj.a.a().b(new j9.e(this.g, true));
            nj.a.a().b(new j9.c());
            l0.y0(1);
            l0.c1(0L);
            if (this.k[0] == 1) {
                this.l.setRequestedOrientation(0);
                this.l.getWindow().getDecorView().setSystemUiVisibility(0);
            }
            if (this.g) {
                AdNumShowDao.getInstance().updatePlayCenterTdNum(AdNumShowDao.getInstance().getNum(52) + 1);
                da.c.c(5, this.h.getAd_type(), this.h.getAd_source_id(), 13, this.h.getAd_id(), 1, this.i, this.j);
            } else {
                AdNumShowDao.getInstance().updatePlayTdNum(AdNumShowDao.getInstance().getNum(8) + 1);
                da.c.c(5, this.h.getAd_type(), this.h.getAd_source_id(), 4, this.h.getAd_id(), 1, this.i, this.j);
            }
            fa.h hVar = this.f19f;
            if (hVar != null) {
                hVar.a();
            }
        }

        public void c() {
            this.a[0] = true;
            if (this.b[0] && !this.c[0]) {
                AnimationDrawable animationDrawable = this.d.d;
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                this.d.dismiss();
                this.f18e.removeCallbacksAndMessages(null);
                fa.h hVar = this.f19f;
                if (hVar != null) {
                    hVar.b.showAd();
                }
            }
            if (this.g) {
                da.c.c(4, this.h.getAd_type(), this.h.getAd_source_id(), 13, this.h.getAd_id(), 1, this.i, this.j);
            } else {
                da.c.c(4, this.h.getAd_type(), this.h.getAd_source_id(), 4, this.h.getAd_id(), 1, this.i, this.j);
            }
            Log.e("wangyi", "激励视频广告收到数据");
        }

        public void onAdShow() {
            if (this.g) {
                da.c.c(2, this.h.getAd_type(), this.h.getAd_source_id(), 13, this.h.getAd_id(), 1, this.i, this.j);
            } else {
                da.c.c(2, this.h.getAd_type(), this.h.getAd_source_id(), 4, this.h.getAd_id(), 1, this.i, this.j);
            }
            Log.e("wangyi", "激励视频广告展示");
        }

        public void onError(String str, String str2) {
            if (this.b[0]) {
                this.d.d.stop();
                this.d.dismiss();
            }
            this.f18e.removeCallbacksAndMessages(null);
            fa.h hVar = this.f19f;
            if (hVar != null) {
                hVar.a();
            }
            this.l.runOnUiThread(new RunnableC0000a());
            if (this.g) {
                da.c.c(1, this.h.getAd_type(), this.h.getAd_source_id(), 13, this.h.getAd_id(), 0, this.i, this.j);
            } else {
                da.c.c(1, this.h.getAd_type(), this.h.getAd_source_id(), 4, this.h.getAd_id(), 0, this.i, this.j);
            }
            da.c.b("adposition:4 Ad_source_id:" + this.h.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class b implements sa.c.d {
        public final /* synthetic */ ea.c a;
        public final /* synthetic */ AdInfoDetailEntry b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean[] f20e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ sa.c f21f;
        public final /* synthetic */ Handler g;
        public final /* synthetic */ boolean[] h;
        public final /* synthetic */ boolean[] i;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                bVar.h[0] = true;
                bVar.i[0] = true;
                int ad_type = bVar.b.getAd_type();
                int ad_source_id = b.this.b.getAd_source_id();
                int ad_id = b.this.b.getAd_id();
                b bVar2 = b.this;
                da.c.c(6, ad_type, ad_source_id, 5, ad_id, 1, bVar2.c, bVar2.d);
                if (l0.C() == 1) {
                    l0.I0(0);
                    Toast.makeText(ak.r.a(), ak.r.a().getResources().getString(R.string.str_download_ad_result, l0.e() + ""), 0).show();
                    l0.H0(l0.B() + l0.e());
                } else {
                    l0.I0(l0.C() + 1);
                }
                sa.c cVar = b.this.f21f;
                if (cVar != null && cVar.isShowing()) {
                    AnimationDrawable animationDrawable = b.this.f21f.i;
                    if (animationDrawable != null) {
                        animationDrawable.stop();
                    }
                    b.this.f21f.dismiss();
                }
                ea.c cVar2 = b.this.a;
                if (cVar2 != null) {
                    cVar2.a();
                }
                Handler handler = b.this.g;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            }
        }

        public b(ea.c cVar, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, boolean[] zArr, sa.c cVar2, Handler handler, boolean[] zArr2, boolean[] zArr3) {
            this.a = cVar;
            this.b = adInfoDetailEntry;
            this.c = i;
            this.d = i2;
            this.f20e = zArr;
            this.f21f = cVar2;
            this.g = handler;
            this.h = zArr2;
            this.i = zArr3;
        }

        public void a(boolean z, RelativeLayout relativeLayout, LinearLayout linearLayout, Context context) {
            ea.c cVar = this.a;
            if (cVar != null) {
                cVar.c();
                da.c.c(7, this.b.getAd_type(), this.b.getAd_source_id(), 5, this.b.getAd_id(), 1, this.c, this.d);
            }
            this.f20e[0] = true;
            linearLayout.setVisibility(0);
            relativeLayout.setVisibility(8);
            AnimationDrawable animationDrawable = this.f21f.i;
            if (animationDrawable != null) {
                animationDrawable.start();
            }
            this.g.postDelayed(new a(), Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class c implements ea.a {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ boolean[] b;
        public final /* synthetic */ boolean[] c;
        public final /* synthetic */ sa.d d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Handler f22e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ea.c f23f;
        public final /* synthetic */ AdInfoDetailEntry g;
        public final /* synthetic */ int h;
        public final /* synthetic */ int i;

        public void a() {
        }

        public c(boolean[] zArr, boolean[] zArr2, boolean[] zArr3, sa.d dVar, Handler handler, ea.c cVar, AdInfoDetailEntry adInfoDetailEntry, int i, int i2) {
            this.a = zArr;
            this.b = zArr2;
            this.c = zArr3;
            this.d = dVar;
            this.f22e = handler;
            this.f23f = cVar;
            this.g = adInfoDetailEntry;
            this.h = i;
            this.i = i2;
        }

        public void b() {
            Log.e("wangyi", "激励视频广告关闭");
            AdNumShowDao.getInstance().updateUpdateTdNum(AdNumShowDao.getInstance().getNum(85) + 1);
            ea.c cVar = this.f23f;
            if (cVar != null) {
                cVar.a();
            }
            da.c.k(this.h);
            da.c.c(5, this.g.getAd_type(), this.g.getAd_source_id(), 10, this.g.getAd_id(), 1, this.h, this.i);
        }

        public void c() {
            this.a[0] = true;
            if (this.b[0] && !this.c[0]) {
                AnimationDrawable animationDrawable = this.d.d;
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                this.d.dismiss();
                this.f22e.removeCallbacksAndMessages(null);
                ea.c cVar = this.f23f;
                if (cVar != null) {
                    cVar.c();
                }
            }
            da.c.c(4, this.g.getAd_type(), this.g.getAd_source_id(), 10, this.g.getAd_id(), 1, this.h, this.i);
            Log.e("wangyi", "激励视频广告收到数据");
        }

        public void onAdShow() {
            sa.d dVar = this.d;
            if (dVar != null && dVar.isShowing()) {
                this.d.d.stop();
                this.d.dismiss();
            }
            this.f22e.removeCallbacksAndMessages(null);
            da.c.c(2, this.g.getAd_type(), this.g.getAd_source_id(), 10, this.g.getAd_id(), 1, this.h, this.i);
            Log.e("wangyi", "激励视频广告展示");
        }

        public void onError(String str, String str2) {
            if (this.b[0]) {
                this.d.d.stop();
                this.d.dismiss();
            }
            ea.c cVar = this.f23f;
            if (cVar != null) {
                cVar.a();
            }
            da.c.c(1, this.g.getAd_type(), this.g.getAd_source_id(), 10, this.g.getAd_id(), 0, this.h, this.i);
            da.c.b("adposition:10 Ad_source_id:" + this.g.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class d implements View.OnClickListener {
        public final /* synthetic */ PopupWindow a;
        public final /* synthetic */ boolean[] b;
        public final /* synthetic */ ea.c c;
        public final /* synthetic */ boolean[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean[] f24e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ sa.d f25f;
        public final /* synthetic */ Handler g;
        public final /* synthetic */ AdInfoDetailEntry h;
        public final /* synthetic */ int i;
        public final /* synthetic */ int j;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                sa.d dVar;
                d dVar2 = d.this;
                dVar2.f24e[0] = true;
                if (!dVar2.b[0]) {
                    if (dVar2.d[0] && (dVar = dVar2.f25f) != null && dVar.isShowing()) {
                        d.this.f25f.d.stop();
                        d.this.f25f.dismiss();
                    }
                    ea.c cVar = d.this.c;
                    if (cVar != null) {
                        cVar.a();
                    }
                    d.this.g.removeCallbacksAndMessages(null);
                    int ad_type = d.this.h.getAd_type();
                    int ad_source_id = d.this.h.getAd_source_id();
                    int ad_id = d.this.h.getAd_id();
                    d dVar3 = d.this;
                    da.c.c(6, ad_type, ad_source_id, 10, ad_id, 1, dVar3.i, dVar3.j);
                }
                sa.d dVar4 = d.this.f25f;
                if (dVar4 == null || !dVar4.isShowing()) {
                    return;
                }
                d.this.f25f.d.stop();
                d.this.f25f.dismiss();
            }
        }

        public d(PopupWindow popupWindow, boolean[] zArr, ea.c cVar, boolean[] zArr2, boolean[] zArr3, sa.d dVar, Handler handler, AdInfoDetailEntry adInfoDetailEntry, int i, int i2) {
            this.a = popupWindow;
            this.b = zArr;
            this.c = cVar;
            this.d = zArr2;
            this.f24e = zArr3;
            this.f25f = dVar;
            this.g = handler;
            this.h = adInfoDetailEntry;
            this.i = i;
            this.j = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ea.c cVar;
            PopupWindow popupWindow = this.a;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            if (this.b[0] && (cVar = this.c) != null) {
                cVar.c();
                return;
            }
            this.d[0] = true;
            this.f24e[0] = false;
            this.f25f.showAtLocation(view, 0, 0, 0);
            this.f25f.d.start();
            this.g.postDelayed(new a(), Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class e implements fa.i {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ boolean[] b;
        public final /* synthetic */ boolean[] c;
        public final /* synthetic */ Handler d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ta.a f26e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ fa.h f27f;
        public final /* synthetic */ AdInfoDetailEntry g;
        public final /* synthetic */ int h;
        public final /* synthetic */ int i;
        public final /* synthetic */ Activity j;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                nj.a.a().b(new j9.b());
            }
        }

        public e(boolean[] zArr, boolean[] zArr2, boolean[] zArr3, Handler handler, ta.a aVar, fa.h hVar, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, Activity activity) {
            this.a = zArr;
            this.b = zArr2;
            this.c = zArr3;
            this.d = handler;
            this.f26e = aVar;
            this.f27f = hVar;
            this.g = adInfoDetailEntry;
            this.h = i;
            this.i = i2;
            this.j = activity;
        }

        public void a() {
            da.c.c(3, this.g.getAd_type(), this.g.getAd_source_id(), 21, this.g.getAd_id(), 1, this.h, this.i);
        }

        public void c() {
            this.a[0] = true;
            if (this.b[0] && !this.c[0]) {
                this.d.removeCallbacksAndMessages(null);
                AnimationDrawable animationDrawable = this.f26e.i;
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                if (this.f26e.isShowing()) {
                    this.f27f.b.showAd();
                    this.f27f.b = null;
                    this.f26e.dismiss();
                }
            }
            da.c.c(4, this.g.getAd_type(), this.g.getAd_source_id(), 21, this.g.getAd_id(), 1, this.h, this.i);
        }

        public void onAdShow() {
            Log.i("wangyi", "onAdShow");
            da.c.c(2, this.g.getAd_type(), this.g.getAd_source_id(), 21, this.g.getAd_id(), 1, this.h, this.i);
        }

        public void onError(String str, String str2) {
            if (this.b[0]) {
                this.f26e.i.stop();
                this.f26e.dismiss();
            }
            fa.h hVar = this.f27f;
            if (hVar != null) {
                hVar.a();
            }
            this.j.runOnUiThread(new a());
            fa.h hVar2 = this.f27f;
            if (hVar2 != null) {
                hVar2.a();
            }
            da.c.c(1, this.g.getAd_type(), this.g.getAd_source_id(), 21, this.g.getAd_id(), 0, this.h, this.i);
            da.c.b("adposition:21 Ad_source_id:" + this.g.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }

        public void b() {
            nj.a.a().b(new j9.b());
            AdNumShowDao.getInstance().updateClingRewardWxNum(AdNumShowDao.getInstance().getNum(109) + 1);
            Log.i("wangyi", "激励视频广告关闭");
            fa.h hVar = this.f27f;
            if (hVar != null) {
                hVar.a();
            }
            da.c.c(5, this.g.getAd_type(), this.g.getAd_source_id(), 21, this.g.getAd_id(), 1, this.h, this.i);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class f implements ta.a.d {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ fa.h b;
        public final /* synthetic */ ta.a c;
        public final /* synthetic */ boolean[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Handler f28e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean[] f29f;
        public final /* synthetic */ boolean[] g;
        public final /* synthetic */ Activity h;
        public final /* synthetic */ AdInfoDetailEntry i;
        public final /* synthetic */ int j;
        public final /* synthetic */ int k;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {

            /* JADX INFO: renamed from: da.a0$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PopUtil.java */
            public class RunnableC0001a implements Runnable {
                public RunnableC0001a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    nj.a.a().b(new j9.b());
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                fVar.f29f[0] = true;
                fVar.g[0] = true;
                fVar.h.runOnUiThread(new RunnableC0001a());
                ta.a aVar = f.this.c;
                if (aVar != null && aVar.isShowing()) {
                    AnimationDrawable animationDrawable = f.this.c.i;
                    if (animationDrawable != null) {
                        animationDrawable.stop();
                    }
                    f.this.c.dismiss();
                }
                fa.h hVar = f.this.b;
                if (hVar != null) {
                    hVar.a();
                }
                Handler handler = f.this.f28e;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                int ad_type = f.this.i.getAd_type();
                int ad_source_id = f.this.i.getAd_source_id();
                int ad_id = f.this.i.getAd_id();
                f fVar2 = f.this;
                da.c.c(6, ad_type, ad_source_id, 21, ad_id, 1, fVar2.j, fVar2.k);
            }
        }

        public f(boolean[] zArr, fa.h hVar, ta.a aVar, boolean[] zArr2, Handler handler, boolean[] zArr3, boolean[] zArr4, Activity activity, AdInfoDetailEntry adInfoDetailEntry, int i, int i2) {
            this.a = zArr;
            this.b = hVar;
            this.c = aVar;
            this.d = zArr2;
            this.f28e = handler;
            this.f29f = zArr3;
            this.g = zArr4;
            this.h = activity;
            this.i = adInfoDetailEntry;
            this.j = i;
            this.k = i2;
        }

        public void a(boolean z, RelativeLayout relativeLayout, LinearLayout linearLayout, Context context) {
            if (this.a[0]) {
                if (this.b.b != null) {
                    this.c.dismiss();
                    this.b.b.showAd();
                    this.b.b = null;
                    return;
                }
                return;
            }
            this.d[0] = true;
            linearLayout.setVisibility(0);
            relativeLayout.setVisibility(8);
            AnimationDrawable animationDrawable = this.c.i;
            if (animationDrawable != null) {
                animationDrawable.start();
            }
            this.f28e.postDelayed(new a(), Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class g implements ea.a {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ boolean[] b;
        public final /* synthetic */ Handler c;
        public final /* synthetic */ ta.a d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ea.c f30e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ AdInfoDetailEntry f31f;
        public final /* synthetic */ int g;
        public final /* synthetic */ int h;
        public final /* synthetic */ Activity i;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                nj.a.a().b(new j9.b());
            }
        }

        public g(boolean[] zArr, boolean[] zArr2, Handler handler, ta.a aVar, ea.c cVar, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, Activity activity) {
            this.a = zArr;
            this.b = zArr2;
            this.c = handler;
            this.d = aVar;
            this.f30e = cVar;
            this.f31f = adInfoDetailEntry;
            this.g = i;
            this.h = i2;
            this.i = activity;
        }

        public void a() {
            da.c.c(3, this.f31f.getAd_type(), this.f31f.getAd_source_id(), 21, this.f31f.getAd_id(), 1, this.g, this.h);
        }

        public void c() {
            if (this.a[0] && !this.b[0]) {
                this.c.removeCallbacksAndMessages(null);
                AnimationDrawable animationDrawable = this.d.i;
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                if (this.d.isShowing()) {
                    ea.c cVar = this.f30e;
                    if (cVar != null) {
                        cVar.c();
                    } else {
                        Log.d("TAG", "The rewarded ad wasn't ready yet.");
                    }
                    this.d.dismiss();
                }
            }
            da.c.c(4, this.f31f.getAd_type(), this.f31f.getAd_source_id(), 21, this.f31f.getAd_id(), 1, this.g, this.h);
        }

        public void onAdShow() {
            Log.i("wangyi", "onAdShow");
            ta.a aVar = this.d;
            if (aVar != null && aVar.isShowing()) {
                this.d.i.stop();
                this.d.dismiss();
            }
            this.c.removeCallbacksAndMessages(null);
            da.c.c(2, this.f31f.getAd_type(), this.f31f.getAd_source_id(), 21, this.f31f.getAd_id(), 1, this.g, this.h);
        }

        public void onError(String str, String str2) {
            if (this.a[0]) {
                this.d.i.stop();
                this.d.dismiss();
            }
            ea.c cVar = this.f30e;
            if (cVar != null) {
                cVar.a();
            }
            this.i.runOnUiThread(new a());
            ea.c cVar2 = this.f30e;
            if (cVar2 != null) {
                cVar2.a();
            }
            da.c.c(1, this.f31f.getAd_type(), this.f31f.getAd_source_id(), 21, this.f31f.getAd_id(), 0, this.g, this.h);
            da.c.b("adposition:21 Ad_source_id:" + this.f31f.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }

        public void b() {
            nj.a.a().b(new j9.b());
            AdNumShowDao.getInstance().updateClingRewardOsetNum(AdNumShowDao.getInstance().getNum(110) + 1);
            Log.i("wangyi", "激励视频广告关闭");
            ea.c cVar = this.f30e;
            if (cVar != null) {
                cVar.a();
            }
            da.c.c(5, this.f31f.getAd_type(), this.f31f.getAd_source_id(), 21, this.f31f.getAd_id(), 1, this.g, this.h);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class h implements ta.a.d {
        public final /* synthetic */ ea.c a;
        public final /* synthetic */ AdInfoDetailEntry b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean[] f32e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ta.a f33f;
        public final /* synthetic */ Handler g;
        public final /* synthetic */ boolean[] h;
        public final /* synthetic */ boolean[] i;
        public final /* synthetic */ Activity j;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {

            /* JADX INFO: renamed from: da.a0$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PopUtil.java */
            public class RunnableC0002a implements Runnable {
                public RunnableC0002a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    nj.a.a().b(new j9.b());
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h hVar = h.this;
                hVar.h[0] = true;
                hVar.i[0] = true;
                int ad_type = hVar.b.getAd_type();
                int ad_source_id = h.this.b.getAd_source_id();
                int ad_id = h.this.b.getAd_id();
                h hVar2 = h.this;
                da.c.c(6, ad_type, ad_source_id, 21, ad_id, 1, hVar2.c, hVar2.d);
                h.this.j.runOnUiThread(new RunnableC0002a());
                ta.a aVar = h.this.f33f;
                if (aVar != null && aVar.isShowing()) {
                    AnimationDrawable animationDrawable = h.this.f33f.i;
                    if (animationDrawable != null) {
                        animationDrawable.stop();
                    }
                    h.this.f33f.dismiss();
                }
                ea.c cVar = h.this.a;
                if (cVar != null) {
                    cVar.a();
                }
                Handler handler = h.this.g;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            }
        }

        public h(ea.c cVar, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, boolean[] zArr, ta.a aVar, Handler handler, boolean[] zArr2, boolean[] zArr3, Activity activity) {
            this.a = cVar;
            this.b = adInfoDetailEntry;
            this.c = i;
            this.d = i2;
            this.f32e = zArr;
            this.f33f = aVar;
            this.g = handler;
            this.h = zArr2;
            this.i = zArr3;
            this.j = activity;
        }

        public void a(boolean z, RelativeLayout relativeLayout, LinearLayout linearLayout, Context context) {
            ea.c cVar = this.a;
            if (cVar != null) {
                cVar.c();
                da.c.c(7, this.b.getAd_type(), this.b.getAd_source_id(), 21, this.b.getAd_id(), 1, this.c, this.d);
            }
            this.f32e[0] = true;
            linearLayout.setVisibility(0);
            relativeLayout.setVisibility(8);
            AnimationDrawable animationDrawable = this.f33f.i;
            if (animationDrawable != null) {
                animationDrawable.start();
            }
            this.g.postDelayed(new a(), Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class i implements View.OnClickListener {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ int[] b;
        public final /* synthetic */ String c;
        public final /* synthetic */ AdInfoDetailEntry d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f34e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f35f;
        public final /* synthetic */ fa.h g;
        public final /* synthetic */ boolean[] h;
        public final /* synthetic */ boolean[] i;
        public final /* synthetic */ sa.d j;
        public final /* synthetic */ int k;
        public final /* synthetic */ Handler l;
        public final /* synthetic */ boolean[] m;
        public final /* synthetic */ boolean n;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                sa.d dVar;
                i iVar = i.this;
                iVar.i[0] = true;
                if (!iVar.m[0]) {
                    if (iVar.h[0] && (dVar = iVar.j) != null && dVar.isShowing()) {
                        i.this.j.d.stop();
                        i.this.j.dismiss();
                    }
                    fa.h hVar = i.this.g;
                    if (hVar != null) {
                        hVar.a();
                    }
                    i.this.l.removeCallbacksAndMessages(null);
                    nj.a.a().b(new j9.e(i.this.n, false));
                    i iVar2 = i.this;
                    if (iVar2.b[0] == 1) {
                        iVar2.a.setRequestedOrientation(0);
                        i.this.a.getWindow().getDecorView().setSystemUiVisibility(0);
                    }
                    i iVar3 = i.this;
                    if (iVar3.n) {
                        int ad_type = iVar3.d.getAd_type();
                        int ad_source_id = i.this.d.getAd_source_id();
                        int ad_id = i.this.d.getAd_id();
                        i iVar4 = i.this;
                        da.c.c(6, ad_type, ad_source_id, 13, ad_id, 1, iVar4.f34e, iVar4.f35f);
                    } else {
                        int ad_type2 = iVar3.d.getAd_type();
                        int ad_source_id2 = i.this.d.getAd_source_id();
                        int ad_id2 = i.this.d.getAd_id();
                        i iVar5 = i.this;
                        da.c.c(6, ad_type2, ad_source_id2, 4, ad_id2, 1, iVar5.f34e, iVar5.f35f);
                    }
                }
                sa.d dVar2 = i.this.j;
                if (dVar2 == null || !dVar2.isShowing()) {
                    return;
                }
                i.this.j.d.stop();
                i.this.j.dismiss();
            }
        }

        public i(Activity activity, int[] iArr, String str, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, fa.h hVar, boolean[] zArr, boolean[] zArr2, sa.d dVar, int i3, Handler handler, boolean[] zArr3, boolean z) {
            this.a = activity;
            this.b = iArr;
            this.c = str;
            this.d = adInfoDetailEntry;
            this.f34e = i;
            this.f35f = i2;
            this.g = hVar;
            this.h = zArr;
            this.i = zArr2;
            this.j = dVar;
            this.k = i3;
            this.l = handler;
            this.m = zArr3;
            this.n = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (s.e.k(this.a)) {
                this.b[0] = 1;
                this.a.setRequestedOrientation(1);
            }
            if (!ak.o.b(this.c)) {
                new hls().exec("preload_mp4", this.c, "0");
            }
            da.c.c(7, this.d.getAd_type(), this.d.getAd_source_id(), 4, this.d.getAd_id(), 0, this.f34e, this.f35f);
            RewardVideoLoader rewardVideoLoader = this.g.b;
            if (rewardVideoLoader != null) {
                rewardVideoLoader.loadAd();
            }
            this.h[0] = true;
            this.i[0] = false;
            this.j.showAtLocation(view, 0, 0, 0);
            this.j.d.start();
            AdNumShowDao.getInstance().updatePlayIndex(this.k);
            this.l.postDelayed(new a(), Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class j implements View.OnClickListener {
        public final /* synthetic */ Activity a;

        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public j(Activity activity) {
            this.a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.a, new Intent(this.a, (Class<?>) ExtensionShareActivity.class));
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class k implements ea.a {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ boolean[] b;
        public final /* synthetic */ sa.d c;
        public final /* synthetic */ Handler d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ea.c f36e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f37f;
        public final /* synthetic */ AdInfoDetailEntry g;
        public final /* synthetic */ int h;
        public final /* synthetic */ int i;

        public k(boolean[] zArr, boolean[] zArr2, sa.d dVar, Handler handler, ea.c cVar, boolean z, AdInfoDetailEntry adInfoDetailEntry, int i, int i2) {
            this.a = zArr;
            this.b = zArr2;
            this.c = dVar;
            this.d = handler;
            this.f36e = cVar;
            this.f37f = z;
            this.g = adInfoDetailEntry;
            this.h = i;
            this.i = i2;
        }

        public void a() {
            if (this.f37f) {
                da.c.c(3, this.g.getAd_type(), this.g.getAd_source_id(), 13, this.g.getAd_id(), 1, this.h, this.i);
            } else {
                da.c.c(3, this.g.getAd_type(), this.g.getAd_source_id(), 4, this.g.getAd_id(), 1, this.h, this.i);
            }
        }

        public void b() {
            Log.e("wangyi", "OSET激励视频广告关闭");
            l0.L0(l0.F() + 1);
            nj.a.a().b(new j9.e(this.f37f, true));
            nj.a.a().b(new j9.c());
            l0.y0(1);
            l0.c1(0L);
            if (this.f37f) {
                AdNumShowDao.getInstance().updatePlayCenterTdNum(AdNumShowDao.getInstance().getNum(52) + 1);
                da.c.c(5, this.g.getAd_type(), this.g.getAd_source_id(), 13, this.g.getAd_id(), 1, this.h, this.i);
            } else {
                AdNumShowDao.getInstance().updatePlayTdNum(AdNumShowDao.getInstance().getNum(8) + 1);
                da.c.c(5, this.g.getAd_type(), this.g.getAd_source_id(), 4, this.g.getAd_id(), 1, this.h, this.i);
            }
            ea.c cVar = this.f36e;
            if (cVar != null) {
                cVar.a();
            }
        }

        public void c() {
            this.a[0] = true;
            if (this.b[0]) {
                AnimationDrawable animationDrawable = this.c.d;
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                this.c.dismiss();
                this.d.removeCallbacksAndMessages(null);
                ea.c cVar = this.f36e;
                if (cVar != null) {
                    cVar.c();
                }
            }
            if (this.f37f) {
                da.c.c(4, this.g.getAd_type(), this.g.getAd_source_id(), 13, this.g.getAd_id(), 1, this.h, this.i);
            } else {
                da.c.c(4, this.g.getAd_type(), this.g.getAd_source_id(), 4, this.g.getAd_id(), 1, this.h, this.i);
            }
            Log.e("wangyi", "OSET激励视频广告收到数据");
        }

        public void onAdShow() {
            sa.d dVar = this.c;
            if (dVar != null && dVar.isShowing()) {
                this.c.d.stop();
                this.c.dismiss();
            }
            this.d.removeCallbacksAndMessages(null);
            if (this.f37f) {
                da.c.c(2, this.g.getAd_type(), this.g.getAd_source_id(), 13, this.g.getAd_id(), 1, this.h, this.i);
            } else {
                da.c.c(2, this.g.getAd_type(), this.g.getAd_source_id(), 4, this.g.getAd_id(), 1, this.h, this.i);
            }
            Log.e("wangyi", "OSET激励视频广告展示");
        }

        public void onError(String str, String str2) {
            if (this.b[0]) {
                this.c.d.stop();
                this.c.dismiss();
            }
            ea.c cVar = this.f36e;
            if (cVar != null) {
                cVar.a();
            }
            this.d.removeCallbacksAndMessages(null);
            nj.a.a().b(new j9.e(this.f37f, false));
            if (this.f37f) {
                da.c.c(1, this.g.getAd_type(), this.g.getAd_source_id(), 13, this.g.getAd_id(), 0, this.h, this.i);
            } else {
                da.c.c(1, this.g.getAd_type(), this.g.getAd_source_id(), 4, this.g.getAd_id(), 0, this.h, this.i);
            }
            da.c.b("adposition:4 Ad_source_id:" + this.g.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class l implements View.OnClickListener {
        public final /* synthetic */ ea.c a;
        public final /* synthetic */ String b;
        public final /* synthetic */ AdInfoDetailEntry c;
        public final /* synthetic */ int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f38e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean[] f39f;
        public final /* synthetic */ sa.d g;
        public final /* synthetic */ int h;
        public final /* synthetic */ Handler i;
        public final /* synthetic */ boolean[] j;
        public final /* synthetic */ boolean k;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                sa.d dVar;
                l lVar = l.this;
                if (!lVar.j[0]) {
                    if (lVar.f39f[0] && (dVar = lVar.g) != null && dVar.isShowing()) {
                        l.this.g.d.stop();
                        l.this.g.dismiss();
                    }
                    ea.c cVar = l.this.a;
                    if (cVar != null) {
                        cVar.a();
                    }
                    l.this.i.removeCallbacksAndMessages(null);
                    nj.a.a().b(new j9.e(l.this.k, false));
                    l lVar2 = l.this;
                    if (lVar2.k) {
                        int ad_type = lVar2.c.getAd_type();
                        int ad_source_id = l.this.c.getAd_source_id();
                        int ad_id = l.this.c.getAd_id();
                        l lVar3 = l.this;
                        da.c.c(6, ad_type, ad_source_id, 13, ad_id, 1, lVar3.d, lVar3.f38e);
                    } else {
                        int ad_type2 = lVar2.c.getAd_type();
                        int ad_source_id2 = l.this.c.getAd_source_id();
                        int ad_id2 = l.this.c.getAd_id();
                        l lVar4 = l.this;
                        da.c.c(6, ad_type2, ad_source_id2, 4, ad_id2, 1, lVar4.d, lVar4.f38e);
                    }
                }
                sa.d dVar2 = l.this.g;
                if (dVar2 == null || !dVar2.isShowing()) {
                    return;
                }
                l.this.g.d.stop();
                l.this.g.dismiss();
            }
        }

        public l(ea.c cVar, String str, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, boolean[] zArr, sa.d dVar, int i3, Handler handler, boolean[] zArr2, boolean z) {
            this.a = cVar;
            this.b = str;
            this.c = adInfoDetailEntry;
            this.d = i;
            this.f38e = i2;
            this.f39f = zArr;
            this.g = dVar;
            this.h = i3;
            this.i = handler;
            this.j = zArr2;
            this.k = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.a.c();
            if (!ak.o.b(this.b)) {
                new hls().exec("preload_mp4", this.b, "0");
            }
            da.c.c(7, this.c.getAd_type(), this.c.getAd_source_id(), 4, this.c.getAd_id(), 1, this.d, this.f38e);
            this.f39f[0] = true;
            this.g.showAtLocation(view, 0, 0, 0);
            this.g.d.start();
            AdNumShowDao.getInstance().updatePlayIndex(this.h);
            this.i.postDelayed(new a(), Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class m implements View.OnClickListener {
        public final /* synthetic */ Activity a;

        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public m(Activity activity) {
            this.a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.a, new Intent(this.a, (Class<?>) ExtensionShareActivity.class));
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class n implements fa.i {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ boolean[] b;
        public final /* synthetic */ boolean[] c;
        public final /* synthetic */ Handler d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ sa.c f40e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ fa.h f41f;
        public final /* synthetic */ AdInfoDetailEntry g;
        public final /* synthetic */ int h;
        public final /* synthetic */ int i;
        public final /* synthetic */ boolean[] j;

        public n(boolean[] zArr, boolean[] zArr2, boolean[] zArr3, Handler handler, sa.c cVar, fa.h hVar, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, boolean[] zArr4) {
            this.a = zArr;
            this.b = zArr2;
            this.c = zArr3;
            this.d = handler;
            this.f40e = cVar;
            this.f41f = hVar;
            this.g = adInfoDetailEntry;
            this.h = i;
            this.i = i2;
            this.j = zArr4;
        }

        public void a() {
            da.c.c(3, this.g.getAd_type(), this.g.getAd_source_id(), 5, this.g.getAd_id(), 1, this.h, this.i);
        }

        public void c() {
            this.a[0] = true;
            if (this.b[0] && !this.c[0]) {
                this.d.removeCallbacksAndMessages(null);
                AnimationDrawable animationDrawable = this.f40e.i;
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                if (this.f40e.isShowing()) {
                    this.f41f.b.showAd();
                    this.f41f.b = null;
                    this.f40e.dismiss();
                }
            }
            da.c.c(4, this.g.getAd_type(), this.g.getAd_source_id(), 5, this.g.getAd_id(), 1, this.h, this.i);
        }

        public void onAdShow() {
            Log.i("wangyi", "onAdShow");
            da.c.c(2, this.g.getAd_type(), this.g.getAd_source_id(), 5, this.g.getAd_id(), 1, this.h, this.i);
        }

        public void onError(String str, String str2) {
            sa.c cVar = this.f40e;
            if ((cVar == null || !cVar.i.isRunning()) && !this.j[0]) {
                if (l0.C() == 1) {
                    l0.I0(0);
                    Toast.makeText(ak.r.a(), ak.r.a().getResources().getString(R.string.str_download_ad_result, l0.e() + ""), 0).show();
                    l0.H0(l0.B() + l0.e());
                } else {
                    Toast.makeText(ak.r.a(), ak.r.a().getResources().getString(R.string.str_fail), 0).show();
                    l0.I0(l0.C() + 1);
                }
                this.f40e.dismiss();
            }
            fa.h hVar = this.f41f;
            if (hVar != null) {
                hVar.a();
            }
            da.c.c(1, this.g.getAd_type(), this.g.getAd_source_id(), 5, this.g.getAd_id(), 0, this.h, this.i);
            da.c.b("adposition:5 Ad_source_id:" + this.g.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }

        public void b() {
            l0.H0(l0.B() + l0.e());
            Toast.makeText(ak.r.a(), ak.r.a().getResources().getString(R.string.str_download_ad_result, l0.e() + ""), 0).show();
            AdNumShowDao.getInstance().updateDownloadTdNum(AdNumShowDao.getInstance().getNum(10) + 1);
            Log.i("wangyi", "激励视频广告关闭");
            fa.h hVar = this.f41f;
            if (hVar != null) {
                hVar.a();
            }
            da.c.c(5, this.g.getAd_type(), this.g.getAd_source_id(), 5, this.g.getAd_id(), 1, this.h, this.i);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class o implements sa.c.d {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ fa.h b;
        public final /* synthetic */ sa.c c;
        public final /* synthetic */ boolean[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Handler f42e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean[] f43f;
        public final /* synthetic */ boolean[] g;
        public final /* synthetic */ AdInfoDetailEntry h;
        public final /* synthetic */ int i;
        public final /* synthetic */ int j;

        /* JADX INFO: compiled from: PopUtil.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o oVar = o.this;
                oVar.f43f[0] = true;
                oVar.g[0] = true;
                if (!oVar.a[0]) {
                    int ad_type = oVar.h.getAd_type();
                    int ad_source_id = o.this.h.getAd_source_id();
                    int ad_id = o.this.h.getAd_id();
                    o oVar2 = o.this;
                    da.c.c(6, ad_type, ad_source_id, 5, ad_id, 1, oVar2.i, oVar2.j);
                    if (l0.C() == 1) {
                        l0.I0(0);
                        Toast.makeText(ak.r.a(), ak.r.a().getResources().getString(R.string.str_download_ad_result, l0.e() + ""), 0).show();
                        l0.H0(l0.B() + l0.e());
                    } else {
                        l0.I0(l0.C() + 1);
                    }
                }
                sa.c cVar = o.this.c;
                if (cVar != null && cVar.isShowing()) {
                    AnimationDrawable animationDrawable = o.this.c.i;
                    if (animationDrawable != null) {
                        animationDrawable.stop();
                    }
                    o.this.c.dismiss();
                }
                fa.h hVar = o.this.b;
                if (hVar != null) {
                    hVar.a();
                }
                Handler handler = o.this.f42e;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            }
        }

        public o(boolean[] zArr, fa.h hVar, sa.c cVar, boolean[] zArr2, Handler handler, boolean[] zArr3, boolean[] zArr4, AdInfoDetailEntry adInfoDetailEntry, int i, int i2) {
            this.a = zArr;
            this.b = hVar;
            this.c = cVar;
            this.d = zArr2;
            this.f42e = handler;
            this.f43f = zArr3;
            this.g = zArr4;
            this.h = adInfoDetailEntry;
            this.i = i;
            this.j = i2;
        }

        public void a(boolean z, RelativeLayout relativeLayout, LinearLayout linearLayout, Context context) {
            if (this.a[0]) {
                if (this.b.b != null) {
                    this.c.dismiss();
                    this.b.b.showAd();
                    this.b.b = null;
                    return;
                }
                return;
            }
            this.d[0] = true;
            linearLayout.setVisibility(0);
            relativeLayout.setVisibility(8);
            AnimationDrawable animationDrawable = this.c.i;
            if (animationDrawable != null) {
                animationDrawable.start();
            }
            this.f42e.postDelayed(new a(), Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }

    /* JADX INFO: compiled from: PopUtil.java */
    public class p implements ea.a {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ boolean[] b;
        public final /* synthetic */ Handler c;
        public final /* synthetic */ sa.c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ea.c f44e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ AdInfoDetailEntry f45f;
        public final /* synthetic */ int g;
        public final /* synthetic */ int h;
        public final /* synthetic */ boolean[] i;

        public p(boolean[] zArr, boolean[] zArr2, Handler handler, sa.c cVar, ea.c cVar2, AdInfoDetailEntry adInfoDetailEntry, int i, int i2, boolean[] zArr3) {
            this.a = zArr;
            this.b = zArr2;
            this.c = handler;
            this.d = cVar;
            this.f44e = cVar2;
            this.f45f = adInfoDetailEntry;
            this.g = i;
            this.h = i2;
            this.i = zArr3;
        }

        public void a() {
            da.c.c(3, this.f45f.getAd_type(), this.f45f.getAd_source_id(), 5, this.f45f.getAd_id(), 1, this.g, this.h);
        }

        public void c() {
            if (this.a[0] && !this.b[0]) {
                this.c.removeCallbacksAndMessages(null);
                AnimationDrawable animationDrawable = this.d.i;
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                if (this.d.isShowing()) {
                    ea.c cVar = this.f44e;
                    if (cVar != null) {
                        cVar.c();
                    } else {
                        Log.d("TAG", "The rewarded ad wasn't ready yet.");
                    }
                    this.d.dismiss();
                }
            }
            da.c.c(4, this.f45f.getAd_type(), this.f45f.getAd_source_id(), 5, this.f45f.getAd_id(), 1, this.g, this.h);
        }

        public void onAdShow() {
            Log.i("wangyi", "onAdShow");
            sa.c cVar = this.d;
            if (cVar != null && cVar.isShowing()) {
                this.d.i.stop();
                this.d.dismiss();
            }
            this.c.removeCallbacksAndMessages(null);
            da.c.c(2, this.f45f.getAd_type(), this.f45f.getAd_source_id(), 5, this.f45f.getAd_id(), 1, this.g, this.h);
        }

        public void onError(String str, String str2) {
            sa.c cVar = this.d;
            if ((cVar == null || !cVar.i.isRunning()) && !this.i[0]) {
                if (l0.C() == 1) {
                    l0.I0(0);
                    Toast.makeText(ak.r.a(), ak.r.a().getResources().getString(R.string.str_download_ad_result, l0.e() + ""), 0).show();
                    l0.H0(l0.B() + l0.e());
                } else {
                    Toast.makeText(ak.r.a(), ak.r.a().getResources().getString(R.string.str_fail), 0).show();
                    l0.I0(l0.C() + 1);
                }
                this.d.dismiss();
            }
            ea.c cVar2 = this.f44e;
            if (cVar2 != null) {
                cVar2.a();
            }
            da.c.c(1, this.f45f.getAd_type(), this.f45f.getAd_source_id(), 5, this.f45f.getAd_id(), 0, this.g, this.h);
            da.c.b("adposition:5 Ad_source_id:" + this.f45f.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }

        public void b() {
            l0.H0(l0.B() + l0.e());
            Toast.makeText(ak.r.a(), ak.r.a().getResources().getString(R.string.str_download_ad_result, l0.e() + ""), 0).show();
            AdNumShowDao.getInstance().updateDownloadMobNum(AdNumShowDao.getInstance().getNum(82) + 1);
            Log.i("wangyi", "激励视频广告关闭");
            ea.c cVar = this.f44e;
            if (cVar != null) {
                cVar.a();
            }
            da.c.c(5, this.f45f.getAd_type(), this.f45f.getAd_source_id(), 5, this.f45f.getAd_id(), 1, this.g, this.h);
        }
    }

    public static void a(PopupWindow popupWindow, ea.c cVar, AdInfoDetailEntry adInfoDetailEntry, Activity activity, View view, Handler handler, int i2, int i3) {
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        sa.d dVar = new sa.d(activity);
        cVar.b(new c(zArr, zArr2, zArr3, dVar, handler, cVar, adInfoDetailEntry, i2, i3));
        cVar.c();
        da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), 10, adInfoDetailEntry.getAd_id(), 0, i2, i3);
        view.setOnClickListener(new d(popupWindow, zArr, cVar, zArr2, zArr3, dVar, handler, adInfoDetailEntry, i2, i3));
    }

    public static void b(fa.h hVar, View view, AdInfoDetailEntry adInfoDetailEntry, sa.c cVar, Context context, int i2, int i3) {
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        boolean[] zArr4 = new boolean[1];
        Handler handler = new Handler();
        cVar.showAtLocation(view, 0, 0, 0);
        hVar.b(new n(zArr, zArr2, zArr3, handler, cVar, hVar, adInfoDetailEntry, i2, i3, zArr4));
        RewardVideoLoader rewardVideoLoader = hVar.b;
        if (rewardVideoLoader != null) {
            rewardVideoLoader.loadAd();
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), 5, adInfoDetailEntry.getAd_id(), 1, i2, i3);
        }
        cVar.d(new o(zArr, hVar, cVar, zArr2, handler, zArr4, zArr3, adInfoDetailEntry, i2, i3));
    }

    public static void c(ea.c cVar, View view, AdInfoDetailEntry adInfoDetailEntry, ta.a aVar, Activity activity, int i2, int i3) {
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        Handler handler = new Handler();
        aVar.showAtLocation(view, 0, 0, 0);
        cVar.b(new g(zArr, zArr2, handler, aVar, cVar, adInfoDetailEntry, i2, i3, activity));
        aVar.d(new h(cVar, adInfoDetailEntry, i2, i3, zArr, aVar, handler, new boolean[1], zArr2, activity));
    }

    public static void d(fa.h hVar, View view, AdInfoDetailEntry adInfoDetailEntry, ta.a aVar, Activity activity, int i2, int i3) {
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        boolean[] zArr4 = new boolean[1];
        Handler handler = new Handler();
        aVar.showAtLocation(view, 0, 0, 0);
        hVar.b(new e(zArr, zArr2, zArr3, handler, aVar, hVar, adInfoDetailEntry, i2, i3, activity));
        RewardVideoLoader rewardVideoLoader = hVar.b;
        if (rewardVideoLoader != null) {
            rewardVideoLoader.loadAd();
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), 21, adInfoDetailEntry.getAd_id(), 0, i2, i3);
        }
        aVar.d(new f(zArr, hVar, aVar, zArr2, handler, zArr4, zArr3, activity, adInfoDetailEntry, i2, i3));
    }

    public static void e(ea.c cVar, View view, AdInfoDetailEntry adInfoDetailEntry, sa.c cVar2, Context context, int i2, int i3) {
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        Handler handler = new Handler();
        cVar2.showAtLocation(view, 0, 0, 0);
        cVar.b(new p(zArr, zArr2, handler, cVar2, cVar, adInfoDetailEntry, i2, i3, zArr3));
        cVar2.d(new b(cVar, adInfoDetailEntry, i2, i3, zArr, cVar2, handler, zArr3, zArr2));
    }

    public static void f(boolean z, ea.c cVar, AdInfoDetailEntry adInfoDetailEntry, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, int i5, String str) {
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        videoPlayerView.e(0);
        sa.d dVar = new sa.d(activity);
        cVar.b(new k(zArr, zArr2, dVar, handler, cVar, z, adInfoDetailEntry, i2, i3));
        activity.findViewById(R.id.iv_ad_click_player).setOnClickListener(new l(cVar, str, adInfoDetailEntry, i2, i3, zArr2, dVar, i5, handler, zArr, z));
        activity.findViewById(R.id.iv_ad_share_click_player).setOnClickListener(new m(activity));
    }

    public static void g(boolean z, fa.h hVar, AdInfoDetailEntry adInfoDetailEntry, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, int i5, String str) {
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        int[] iArr = {0};
        videoPlayerView.e(0);
        sa.d dVar = new sa.d(activity);
        hVar.b(new a(zArr, zArr2, zArr3, dVar, handler, hVar, z, adInfoDetailEntry, i2, i3, iArr, activity));
        activity.findViewById(R.id.iv_ad_click_player).setOnClickListener(new i(activity, iArr, str, adInfoDetailEntry, i2, i3, hVar, zArr2, zArr3, dVar, i5, handler, zArr, z));
        activity.findViewById(R.id.iv_ad_share_click_player).setOnClickListener(new j(activity));
    }
}
