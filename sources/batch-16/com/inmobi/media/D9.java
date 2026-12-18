package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class D9 extends ld {
    public static final /* synthetic */ int h = 0;
    public final md e;
    public z9 f;
    public final f5 g;

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        wh.p.g(viewGroup, "parent");
        return this.e.a(view, viewGroup, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D9(x xVar, md mdVar, z9 z9Var, f5 f5Var) {
        super(xVar);
        wh.p.g(xVar, "adContainer");
        wh.p.g(mdVar, "mViewableAd");
        this.e = mdVar;
        this.f = z9Var;
        this.g = f5Var;
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
        z9 z9Var = this.f;
        if (z9Var != null) {
            z9Var.a(view, friendlyObstructionPurpose);
        }
    }

    public final View b() {
        return this.e.b();
    }

    public final View d() {
        f5 f5Var = this.g;
        if (f5Var != null) {
            wh.p.f("D9", "TAG");
            ((g5) f5Var).c("D9", "inflateView called");
        }
        return this.e.d();
    }

    public final void e() {
        try {
            try {
                f5 f5Var = this.g;
                if (f5Var != null) {
                    wh.p.f("D9", "TAG");
                    ((g5) f5Var).a("D9", "stopTrackingForImpression");
                }
                z9 z9Var = this.f;
                if (z9Var != null) {
                    z9Var.a();
                }
            } catch (Exception e) {
                f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    wh.p.f("D9", "TAG");
                    ((g5) f5Var2).b("D9", "Exception in stopTrackingForImpression with message : " + e.getMessage());
                }
            }
        } finally {
            this.e.e();
        }
    }

    public final void a(View view) {
        wh.p.g(view, "childView");
        z9 z9Var = this.f;
        if (z9Var != null) {
            wh.p.g(view, "childView");
            byte b = z9Var.e;
            if (b > 0) {
                AdSession adSession = z9Var.f;
                if (adSession != null) {
                    adSession.removeFriendlyObstruction(view);
                    return;
                }
                return;
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(new Exception("Omid AdSession State Error currentState :: " + ((int) b) + ", expectedState :: 1"));
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
    }

    public final void a(HashMap map) {
        View view;
        f5 f5Var = this.g;
        if (f5Var != null) {
            wh.p.f("D9", "TAG");
            ((g5) f5Var).a("D9", "startTrackingForImpression");
        }
        try {
            try {
                if (((md) this).d.getViewability().getOmidConfig().isOmidEnabled()) {
                    G9.a.getClass();
                    if (Omid.isActive()) {
                        x xVar = ((md) this).a;
                        if (xVar instanceof t7) {
                            t7 t7Var = (t7) xVar;
                            view = t7Var.H;
                            if (view == null) {
                                view = t7Var.I;
                            }
                        } else {
                            View viewB = this.e.b();
                            view = viewB instanceof WebView ? (WebView) viewB : null;
                        }
                        if (view != null) {
                            f5 f5Var2 = this.g;
                            if (f5Var2 != null) {
                                wh.p.f("D9", "TAG");
                                ((g5) f5Var2).a("D9", "creating OMSDK session");
                            }
                            z9 z9Var = this.f;
                            if (z9Var != null) {
                                z9Var.a(view, map, null);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                f5 f5Var3 = this.g;
                if (f5Var3 != null) {
                    wh.p.f("D9", "TAG");
                    ((g5) f5Var3).b("D9", "Exception in startTrackingForImpression with message : " + e.getMessage());
                }
            }
        } finally {
            this.e.a(map);
        }
    }

    public final void a(byte b) {
        this.e.a(b);
    }

    public final void a(Context context, byte b) {
        wh.p.g(context, "context");
        this.e.a(context, b);
    }

    public final void a() {
        f5 f5Var = this.g;
        if (f5Var != null) {
            wh.p.f("D9", "TAG");
            ((g5) f5Var).c("D9", "destroy");
        }
        super.a();
        try {
            this.f = null;
        } catch (Exception e) {
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                wh.p.f("D9", "TAG");
                ((g5) f5Var2).a("D9", "Exception in destroy with message", e);
            }
        } finally {
            this.e.a();
        }
    }
}
