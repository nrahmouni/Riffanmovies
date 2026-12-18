package sg.bigo.ads.ad.interstitial.a.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.n.d;
import sg.bigo.ads.common.p.e;
import sg.bigo.ads.common.p.f;
import sg.bigo.ads.common.p.g;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.f.a.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c implements sg.bigo.ads.ad.interstitial.a.b.c {

    @NonNull
    public final sg.bigo.ads.api.core.c a;

    @Nullable
    public final sg.bigo.ads.ad.interstitial.a.b.c.b b;
    public View c;
    public WebView d;
    public View e;
    public sg.bigo.ads.ad.interstitial.a.b.c.a f;
    public long h;
    public boolean i;
    public sg.bigo.ads.core.f.a.a.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f68l;

    @Nullable
    private final sg.bigo.ads.core.player.c n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final p f69o;

    @NonNull
    private final Ad p;
    public boolean g = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f67j = false;

    @NonNull
    private final List<sg.bigo.ads.core.f.a.a.a> m = new ArrayList();

    public class a extends FrameLayout {
        private i b;

        public a(@NonNull Context context) {
            super(context);
            this.b = new i();
        }

        @Override // android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 1) {
                this.b.b = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            if (motionEvent.getActionMasked() == 0) {
                this.b.a = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    public class b implements View.OnTouchListener {
        public final sg.bigo.ads.core.f.a.a.a a;
        public final ViewConfiguration b;
        public final int c;
        public float e;
        public float f;
        public boolean d = false;
        public i g = new i();

        public b(Context context, sg.bigo.ads.core.f.a.a.a aVar) {
            this.a = aVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.b = viewConfiguration;
            this.c = viewConfiguration.getScaledTouchSlop();
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                this.d = true;
                this.e = motionEvent.getX();
                this.f = motionEvent.getY();
                this.g.a = new Point((int) this.e, (int) this.f);
            } else if (motionEvent.getActionMasked() == 1) {
                if (this.d) {
                    this.d = false;
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.g.b = new Point((int) x, (int) y);
                    if (Math.abs(this.e - x) < this.c && Math.abs(this.f - y) < this.c) {
                        c cVar = c.this;
                        cVar.a(cVar.g().b.e, this.g);
                    }
                }
            } else if (motionEvent.getAction() == 3) {
                this.d = false;
            }
            return true;
        }
    }

    public c(@NonNull Ad ad, @NonNull sg.bigo.ads.api.core.c cVar, @Nullable sg.bigo.ads.core.player.c cVar2, @Nullable p pVar, @Nullable sg.bigo.ads.ad.interstitial.a.b.c.b bVar) {
        this.n = cVar2;
        this.f69o = pVar;
        this.p = ad;
        this.a = cVar;
        this.b = bVar;
        if (pVar != null) {
            Iterator it = pVar.A.iterator();
            while (it.hasNext()) {
                List<sg.bigo.ads.core.f.a.a.a> list = ((sg.bigo.ads.core.f.a.a) it.next()).b;
                if (list != null) {
                    for (sg.bigo.ads.core.f.a.a.a aVar : list) {
                        if (aVar.a() && aVar.b()) {
                            this.m.add(aVar);
                        }
                    }
                    for (sg.bigo.ads.core.f.a.a.a aVar2 : list) {
                        if (aVar2.a() && aVar2.c()) {
                            this.m.add(aVar2);
                        }
                    }
                }
            }
        }
        this.f68l = !this.m.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Context context, final List<sg.bigo.ads.core.f.a.a.a> list, @Nullable final sg.bigo.ads.core.f.a.a.a aVar, final int i) {
        d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.g) {
                    sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "static vast companion destroyed, stop preload.");
                    return;
                }
                if (list.isEmpty()) {
                    sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "image list empty, stop preload.");
                    c cVar = c.this;
                    sg.bigo.ads.ad.interstitial.a.b.c.b bVar = cVar.b;
                    if (bVar != null) {
                        sg.bigo.ads.api.core.c cVar2 = cVar.a;
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - c.this.h;
                        sg.bigo.ads.core.f.a.a.a aVar2 = aVar;
                        bVar.a(cVar2, jElapsedRealtime, aVar2 == null ? null : aVar2.b, i - 1, aVar2 == null ? null : aVar2.e, "load failed");
                        return;
                    }
                    return;
                }
                c.this.k = (sg.bigo.ads.core.f.a.a.a) list.remove(0);
                String str = c.this.k.b;
                sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "try to preload image: ".concat(String.valueOf(str)));
                if (URLUtil.isNetworkUrl(str)) {
                    e.a(context, str, c.this.a.al(), new g() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.1.1
                        public final void a(int i2, @NonNull String str2, String str3) {
                            sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "image load failed: " + str2 + ", try to preload next image.");
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            c cVar3 = c.this;
                            cVar3.a(context, list, cVar3.k, i + 1);
                        }

                        public final void a(@NonNull Bitmap bitmap, @NonNull f fVar) {
                            String string;
                            sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "image load success.");
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            final c cVar3 = c.this;
                            final Context context2 = context;
                            sg.bigo.ads.core.f.a.a.a aVar3 = cVar3.k;
                            int i2 = i;
                            sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "try to handle image.");
                            View view = null;
                            if (aVar3.b()) {
                                sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "handle jpg/png image.");
                                AdImageView adImageView = new AdImageView(context2);
                                adImageView.setImageBitmap(bitmap);
                                adImageView.setOnTouchListener(cVar3.new b(context2, aVar3));
                                string = null;
                                view = adImageView;
                            } else if (aVar3.c()) {
                                sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "handle gif image.");
                                try {
                                    File file = new File(fVar.d);
                                    if (file.exists()) {
                                        URI uri = file.toURI();
                                        WebView webView = new WebView(context2);
                                        webView.getSettings().setAllowFileAccess(true);
                                        webView.getSettings().setAllowFileAccessFromFileURLs(false);
                                        webView.getSettings().setAllowUniversalAccessFromFileURLs(false);
                                        if (uri.toString().startsWith("file://")) {
                                            webView.getSettings().setJavaScriptEnabled(false);
                                        } else {
                                            webView.getSettings().setJavaScriptEnabled(true);
                                        }
                                        webView.loadUrl(uri.toString());
                                        webView.getSettings().setLoadWithOverviewMode(true);
                                        webView.getSettings().setUseWideViewPort(true);
                                        webView.setOnTouchListener(cVar3.new b(context2, aVar3));
                                        cVar3.d = webView;
                                        string = null;
                                        view = webView;
                                    } else {
                                        sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "gif image file is not exists.");
                                        string = "git file not exists";
                                    }
                                } catch (Exception e) {
                                    string = e.toString();
                                }
                            } else {
                                string = null;
                            }
                            if (view == null) {
                                sg.bigo.ads.ad.interstitial.a.b.c.b bVar2 = cVar3.b;
                                if (bVar2 != null) {
                                    cVar3.f67j = true;
                                    bVar2.a(cVar3.a, SystemClock.elapsedRealtime() - cVar3.h, aVar3.b, i2, aVar3.e, string);
                                    return;
                                }
                                return;
                            }
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            if (width <= 0 || height <= 0) {
                                width = sg.bigo.ads.common.utils.e.a(context2, aVar3.c);
                                height = sg.bigo.ads.common.utils.e.a(context2, aVar3.d);
                            }
                            float f = context2.getResources().getDisplayMetrics().widthPixels;
                            float fC = sg.bigo.ads.common.utils.e.c(context2);
                            if (f > 0.0f && fC > 0.0f) {
                                float f2 = height;
                                float f3 = width;
                                float f4 = (f2 * f) / f3;
                                if (f4 > fC) {
                                    f = (f3 * fC) / f2;
                                } else {
                                    fC = f4;
                                }
                                width = (int) f;
                                height = (int) fC;
                            }
                            FrameLayout.LayoutParams layoutParams = (width <= 0 || height <= 0) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(width, height, 17);
                            final a aVar4 = cVar3.new a(context2);
                            aVar4.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.2
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    c.this.a(context2, aVar4.b);
                                }
                            });
                            cVar3.e = view;
                            aVar4.addView(view, layoutParams);
                            cVar3.c = aVar4;
                            sg.bigo.ads.ad.interstitial.a.b.c.b bVar3 = cVar3.b;
                            if (bVar3 != null) {
                                cVar3.i = true;
                                bVar3.a(cVar3.a, SystemClock.elapsedRealtime() - cVar3.h, aVar3.b, i2, aVar3.e);
                            }
                        }
                    });
                    return;
                }
                sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "image url is invalid: " + str + ", try to preload next image.");
                c cVar3 = c.this;
                cVar3.a(context, list, cVar3.k, i + 1);
            }
        });
    }

    @Nullable
    public final View a() {
        return this.c;
    }

    public final void a(int i) {
        sg.bigo.ads.core.player.c cVar;
        if (i != 1 || (cVar = this.n) == null) {
            return;
        }
        cVar.b();
    }

    public final void a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        int i3;
        int i4;
        View view = this.e;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || (i3 = layoutParams.width) == -1 || (i4 = layoutParams.height) == 0 || i3 == 0) {
            return;
        }
        if (i > 0 && i2 > 0) {
            float f = i;
            float f2 = i4;
            float f3 = i3;
            float f4 = (f2 * f) / f3;
            float f5 = i2;
            if (f4 > f5) {
                f = (f3 * f5) / f2;
                f4 = f5;
            }
            i3 = (int) f;
            i4 = (int) f4;
        }
        layoutParams.width = i3;
        layoutParams.height = i4;
        this.e = null;
    }

    public final void a(Context context, i iVar) {
        sg.bigo.ads.api.core.e eVarA;
        int i = 0;
        sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "handle ad click.");
        if (this.a.f().c() == 0 || !(this.p instanceof sg.bigo.ads.ad.c)) {
            eVarA = sg.bigo.ads.ad.interstitial.a.a.a.a(context, this.p, this.a, null, this.f69o, this.k);
        } else {
            sg.bigo.ads.controller.landing.d.a(this.c.getContext(), g());
            eVarA = new sg.bigo.ads.api.core.e();
            i = 1;
        }
        eVarA.g = i;
        sg.bigo.ads.core.player.c cVar = this.n;
        if (cVar != null && !cVar.c()) {
            this.n.a();
        }
        sg.bigo.ads.ad.interstitial.a.b.c.a aVar = this.f;
        if (aVar != null) {
            aVar.a(iVar, eVarA);
        }
    }

    public final boolean a(Context context) {
        String str;
        if (!this.f68l) {
            str = "image resource is disable.";
        } else if (this.g) {
            str = "static vast companion destroyed, stop preload.";
        } else {
            if (!this.m.isEmpty()) {
                this.h = SystemClock.elapsedRealtime();
                sg.bigo.ads.ad.interstitial.a.b.c.b bVar = this.b;
                if (bVar != null) {
                    bVar.a(this.a);
                }
                a(context, this.m, null, 0);
                return true;
            }
            str = "image list empty, stop preload.";
        }
        sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", str);
        return false;
    }

    public final boolean b() {
        return (this.g || this.c == null) ? false : true;
    }

    public final void c() {
        View view = this.c;
        if (view instanceof WebView) {
            ((WebView) view).onResume();
        }
    }

    public final void d() {
        View view = this.c;
        if (view instanceof WebView) {
            ((WebView) view).onPause();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void e() {
        sg.bigo.ads.common.t.a.a(0, 3, "StaticVastCompanion", "release");
        WebView webView = this.d;
        if (webView != null) {
            webView.setOnTouchListener(null);
            this.d.destroy();
            this.d = null;
        }
        View view = this.c;
        if (view != null) {
            u.b(view);
            this.c = null;
        }
        this.g = true;
    }

    public final void f() {
        sg.bigo.ads.ad.interstitial.a.b.c.b bVar;
        if (this.f67j || this.i || (bVar = this.b) == null || this.h <= 0) {
            return;
        }
        bVar.a(this.a, SystemClock.elapsedRealtime() - this.h);
    }

    public final sg.bigo.ads.ad.c<?, ?> g() {
        Ad ad = this.p;
        return ad instanceof s ? ((s) ad).x : (sg.bigo.ads.ad.c) ad;
    }
}
