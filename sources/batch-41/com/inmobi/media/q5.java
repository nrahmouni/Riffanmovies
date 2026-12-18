package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.adapters.ironsource.IronSourceAdapter;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q5 extends md {
    public final nd e;
    public final C4 f;
    public final f5 g;
    public final String h;

    @Override // com.inmobi.media.md
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        wh.p.g(viewGroup, "parent");
        View viewB = this.e.b();
        if (viewB != null) {
            this.f.a(viewB);
            this.f.b(viewB);
        }
        nd ndVar = this.e;
        ndVar.getClass();
        wh.p.g(viewGroup, "parent");
        return ndVar.d();
    }

    @Override // com.inmobi.media.md
    public final void a(byte b) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(Ya ya, nd ndVar, C4 c4, f5 f5Var) {
        super(ya);
        wh.p.g(ya, "container");
        wh.p.g(ndVar, "mViewableAd");
        wh.p.g(c4, "htmlAdTracker");
        this.e = ndVar;
        this.f = c4;
        this.g = f5Var;
        this.h = q5.class.getSimpleName();
    }

    @Override // com.inmobi.media.md
    public final View b() {
        return this.e.b();
    }

    @Override // com.inmobi.media.md
    public final X7 c() {
        return this.e.b;
    }

    @Override // com.inmobi.media.md
    public final View d() {
        return this.e.d();
    }

    @Override // com.inmobi.media.md
    public final void e() {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "stopTrackingForImpression");
        }
        View viewB = this.e.b();
        if (viewB != null) {
            this.f.a(viewB);
            this.e.getClass();
        }
    }

    @Override // com.inmobi.media.md
    public final void a(HashMap map) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            StringBuilder sbA = j6.a(str, "TAG", "startTrackingForImpression with ");
            sbA.append(map != null ? Integer.valueOf(map.size()) : null);
            sbA.append(" friendly views");
            ((g5) f5Var).a(str, sbA.toString());
        }
        View viewB = this.e.b();
        if (viewB != null) {
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                String str2 = this.h;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).a(str2, "start tracking");
            }
            AdConfig.ViewabilityConfig viewability = this.d.getViewability();
            x xVar = this.a;
            wh.p.e(xVar, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            Ya ya = (Ya) xVar;
            ya.setFriendlyViews(map);
            C4 c4 = this.f;
            c4.getClass();
            wh.p.g(viewB, "view");
            wh.p.g(viewB, IronSourceAdapter.IRONSOURCE_BIDDING_TOKEN_KEY);
            wh.p.g(viewability, "viewabilityConfig");
            f5 f5Var3 = c4.f;
            if (f5Var3 != null) {
                ((g5) f5Var3).c("HtmlAdTracker", "startTrackingForImpression");
            }
            if (c4.a == 0) {
                f5 f5Var4 = c4.f;
                if (f5Var4 != null) {
                    ((g5) f5Var4).b("HtmlAdTracker", "impression type is loaded. return");
                }
            } else if (!wh.p.b(c4.b, "video") && !wh.p.b(c4.b, "audio")) {
                byte b = c4.a;
                M4 m4 = c4.g;
                if (m4 == null) {
                    f5 f5Var5 = c4.f;
                    if (f5Var5 != null) {
                        ((g5) f5Var5).c("HtmlAdTracker", "creating Visibility Tracker for " + ((int) b));
                    }
                    F4 f4 = new F4(viewability, b, c4.f);
                    f5 f5Var6 = c4.f;
                    if (f5Var6 != null) {
                        ((g5) f5Var6).c("HtmlAdTracker", "creating Impression Tracker for " + ((int) b));
                    }
                    M4 m5 = new M4(viewability, f4, c4.j);
                    c4.g = m5;
                    m4 = m5;
                }
                f5 f5Var7 = c4.f;
                if (f5Var7 != null) {
                    ((g5) f5Var7).c("HtmlAdTracker", "impression tracker add view");
                }
                m4.a(viewB, viewB, c4.d, c4.c);
            } else {
                f5 f5Var8 = c4.f;
                if (f5Var8 != null) {
                    ((g5) f5Var8).b("HtmlAdTracker", "creative type is video and audio. return");
                }
            }
            C4 c5 = this.f;
            rd visibility_change_listener = ya.getVISIBILITY_CHANGE_LISTENER();
            c5.getClass();
            wh.p.g(viewB, "view");
            wh.p.g(viewB, IronSourceAdapter.IRONSOURCE_BIDDING_TOKEN_KEY);
            wh.p.g(visibility_change_listener, "listener");
            wh.p.g(viewability, "config");
            f5 f5Var9 = c5.f;
            if (f5Var9 != null) {
                ((g5) f5Var9).c("HtmlAdTracker", "startTrackingForVisibility");
            }
            F4 f5 = c5.h;
            if (f5 == null) {
                f5 = new F4(viewability, (byte) 1, c5.f);
                B4 b4 = new B4(c5);
                f5 f5Var10 = ((yd) f5).e;
                if (f5Var10 != null) {
                    ((g5) f5Var10).c("VisibilityTracker", "setVisibilityTrackerListener logger");
                }
                ((yd) f5).j = b4;
                c5.h = f5;
            }
            c5.i.put(viewB, visibility_change_listener);
            f5.a(viewB, viewB, c5.e);
            this.e.getClass();
        }
    }

    @Override // com.inmobi.media.md
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
        this.e.getClass();
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
    }

    @Override // com.inmobi.media.md
    public final void a(View view) {
        wh.p.g(view, "childView");
        this.e.getClass();
        wh.p.g(view, "childView");
    }

    @Override // com.inmobi.media.md
    public final void a(Context context, byte b) {
        nd ndVar;
        wh.p.g(context, "context");
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            ((g5) f5Var).a(str, x8.a(str, "TAG", "onActivityStateChanged - state - ", b));
        }
        try {
            if (b == 0) {
                this.f.a();
            } else if (b == 1) {
                this.f.b();
            } else if (b == 2) {
                C4 c4 = this.f;
                f5 f5Var2 = c4.f;
                if (f5Var2 != null) {
                    ((g5) f5Var2).c("HtmlAdTracker", "onActivityDestroyed");
                }
                M4 m4 = c4.g;
                if (m4 != null) {
                    m4.a.clear();
                    m4.b.clear();
                    m4.c.a();
                    m4.e.removeMessages(0);
                    m4.c.b();
                }
                c4.g = null;
                F4 f4 = c4.h;
                if (f4 != null) {
                    f4.b();
                }
                c4.h = null;
            } else {
                wh.p.f(this.h, "TAG");
            }
            ndVar = this.e;
        } catch (Exception e) {
            f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                String str2 = this.h;
                wh.p.f(str2, "TAG");
                ((g5) f5Var3).b(str2, "Exception in onActivityStateChanged with message : " + e.getMessage());
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            ndVar = this.e;
        } finally {
            this.e.getClass();
            wh.p.g(context, "context");
        }
        ndVar.getClass();
    }

    @Override // com.inmobi.media.md
    public final void a() {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "destroy");
        }
        View viewB = this.e.b();
        if (viewB != null) {
            this.f.a(viewB);
            this.f.b(viewB);
        }
        super.a();
        this.e.a();
    }
}
