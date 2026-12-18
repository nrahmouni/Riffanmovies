package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.ironsourceads.banner.BannerAdInfo;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class o6 implements b6 {
    private final vj a;
    private final zg b;
    private final u4 c;
    private final o3 d;
    private final qn e;
    private final zu f;
    private final ei g;
    private final ei.a h;
    private BannerAdInfo i;
    private WeakReference<p6> j;
    private WeakReference<FrameLayout> k;

    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            wh.p.g(view, "v");
            xg size = o6.this.d().getSize();
            ((FrameLayout) view).addView(o6.this.d(), 0, new FrameLayout.LayoutParams(size.c(), size.a(), 17));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            wh.p.g(view, "v");
            ((FrameLayout) view).removeAllViews();
        }
    }

    public o6(vj vjVar, zg zgVar, u4 u4Var, o3 o3Var, qn qnVar, zu zuVar, ei eiVar, ei.a aVar) {
        wh.p.g(vjVar, a9.h.p0);
        wh.p.g(zgVar, "container");
        wh.p.g(u4Var, "auctionDataReporter");
        wh.p.g(o3Var, "analytics");
        wh.p.g(qnVar, "networkDestroyAPI");
        wh.p.g(zuVar, "threadManager");
        wh.p.g(eiVar, "sessionDepthService");
        wh.p.g(aVar, "sessionDepthServiceEditor");
        this.a = vjVar;
        this.b = zgVar;
        this.c = u4Var;
        this.d = o3Var;
        this.e = qnVar;
        this.f = zuVar;
        this.g = eiVar;
        this.h = aVar;
        String strF = vjVar.f();
        wh.p.f(strF, "adInstance.instanceId");
        String strE = vjVar.e();
        wh.p.f(strE, "adInstance.id");
        this.i = new BannerAdInfo(strF, strE);
        this.j = new WeakReference<>(null);
        this.k = new WeakReference<>(null);
        oo ooVar = new oo();
        vjVar.a(ooVar);
        ooVar.a(this);
    }

    public /* synthetic */ o6(vj vjVar, zg zgVar, u4 u4Var, o3 o3Var, qn qnVar, zu zuVar, ei eiVar, ei.a aVar, int i, wh.i iVar) {
        this(vjVar, zgVar, u4Var, o3Var, (i & 16) != 0 ? new rn() : qnVar, (i & 32) != 0 ? lg.a : zuVar, (i & 64) != 0 ? qm.r.d().k() : eiVar, (i & 128) != 0 ? qm.r.a().e() : aVar);
    }

    private final a a() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(o6 o6Var) {
        wh.p.g(o6Var, "this$0");
        h3.d.a.b().a(o6Var.d);
        o6Var.e.a(o6Var.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(o6 o6Var) {
        wh.p.g(o6Var, "this$0");
        p6 p6Var = o6Var.j.get();
        if (p6Var != null) {
            p6Var.onBannerAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(o6 o6Var) {
        wh.p.g(o6Var, "this$0");
        p6 p6Var = o6Var.j.get();
        if (p6Var != null) {
            p6Var.onBannerAdShown();
        }
    }

    public final void a(BannerAdInfo bannerAdInfo) {
        wh.p.g(bannerAdInfo, "<set-?>");
        this.i = bannerAdInfo;
    }

    public final void a(WeakReference<p6> weakReference) {
        wh.p.g(weakReference, "<set-?>");
        this.j = weakReference;
    }

    public final void b() {
        zu.a(this.f, new t00(this), 0L, 2, null);
    }

    public final void b(WeakReference<FrameLayout> weakReference) {
        wh.p.g(weakReference, a9.h.X);
        this.k = weakReference;
        FrameLayout frameLayout = weakReference.get();
        if (frameLayout != null) {
            frameLayout.addOnAttachStateChangeListener(a());
        }
    }

    public final BannerAdInfo c() {
        return this.i;
    }

    public final zg d() {
        return this.b;
    }

    public final WeakReference<p6> e() {
        return this.j;
    }

    public final WeakReference<FrameLayout> f() {
        return this.k;
    }

    public final void finalize() {
        b();
    }

    public void onBannerClick() {
        h3.a.a.a().a(this.d);
        this.f.a(new u00(this));
    }

    public void onBannerShowSuccess() {
        ei eiVar = this.g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        h3.a.a.f(new l3[]{new k3.w(eiVar.a(ad_unit))}).a(this.d);
        this.h.b(ad_unit);
        this.c.c("onBannerShowSuccess");
        this.f.a(new v00(this));
    }
}
