package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class s5 extends ld {
    public final A8 e;
    public final pd f;
    public final f5 g;
    public final String h;
    public final WeakReference i;
    public final z7 j;

    @Override // com.inmobi.media.md
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        wh.p.g(viewGroup, "parent");
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "inflate view");
        }
        View viewB = this.f.b();
        Context context = (Context) this.i.get();
        if (viewB != null && context != null) {
            this.j.a(context, viewB, this.e);
        }
        return this.f.a(view, viewGroup, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(A8 a8, pd pdVar, f5 f5Var) {
        super(a8);
        wh.p.g(a8, "mAdContainer");
        wh.p.g(pdVar, "mViewableAd");
        this.e = a8;
        this.f = pdVar;
        this.g = f5Var;
        this.h = s5.class.getSimpleName();
        this.i = new WeakReference(a8.j());
        this.j = new z7((byte) 0, f5Var);
    }

    @Override // com.inmobi.media.md
    public final View b() {
        return this.f.b();
    }

    @Override // com.inmobi.media.md
    public final X7 c() {
        return this.f.b;
    }

    @Override // com.inmobi.media.md
    public final void e() {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "stop tracking for impression");
        }
        try {
            Context context = (Context) this.i.get();
            if (context != null) {
                f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).a(str2, "stop tracking");
                }
                this.j.a(context, this.e);
            }
        } catch (Exception e) {
            f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                String str3 = this.h;
                wh.p.f(str3, "TAG");
                ((g5) f5Var3).b(str3, "Exception in stopTrackingForImpression with message : " + e.getMessage());
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        } finally {
            this.f.getClass();
        }
    }

    @Override // com.inmobi.media.md
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
        this.f.getClass();
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
    }

    @Override // com.inmobi.media.md
    public final void a(View view) {
        wh.p.g(view, "childView");
        this.f.getClass();
        wh.p.g(view, "childView");
    }

    @Override // com.inmobi.media.md
    public final void a(HashMap map) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            StringBuilder sbA = j6.a(str, "TAG", "start tracking impression with ");
            sbA.append(map != null ? Integer.valueOf(map.size()) : null);
            sbA.append(" friendlyViews");
            ((g5) f5Var).a(str, sbA.toString());
        }
        try {
            try {
                View videoContainerView = this.a.getVideoContainerView();
                M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                Context context = (Context) this.i.get();
                AdConfig.ViewabilityConfig viewability = this.d.getViewability();
                if (context != null && m8 != null && !((t7) this.e).t) {
                    L8 videoView = m8.getVideoView();
                    f5 f5Var2 = this.g;
                    if (f5Var2 != null) {
                        String str2 = this.h;
                        wh.p.f(str2, "TAG");
                        ((g5) f5Var2).a(str2, "start tracking");
                    }
                    this.j.a(context, videoView, this.e, viewability);
                    View viewB = this.f.b();
                    Object tag = videoView.getTag();
                    C8 c8 = tag instanceof C8 ? (C8) tag : null;
                    if (c8 != null && viewB != null && a(c8)) {
                        f5 f5Var3 = this.g;
                        if (f5Var3 != null) {
                            String str3 = this.h;
                            wh.p.f(str3, "TAG");
                            ((g5) f5Var3).a(str3, "start tracking inline ad");
                        }
                        z7 z7Var = this.j;
                        A8 a8 = this.e;
                        z7Var.a(context, viewB, a8, a8.b0, viewability);
                    }
                }
            } catch (Exception e) {
                f5 f5Var4 = this.g;
                if (f5Var4 != null) {
                    String str4 = this.h;
                    wh.p.f(str4, "TAG");
                    ((g5) f5Var4).b(str4, "Exception in startTrackingForImpression with message : " + e.getMessage());
                }
                w5 w5Var = w5.a;
                d2 d2Var = new d2(e);
                wh.p.g(d2Var, "event");
                w5.d.a(d2Var);
            }
        } finally {
            this.f.getClass();
        }
    }

    @Override // com.inmobi.media.md
    public final void a(byte b) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            ((g5) f5Var).a(str, x8.a(str, "TAG", "Received event : ", b));
        }
        this.f.getClass();
    }

    @Override // com.inmobi.media.md
    public final void a(Context context, byte b) {
        pd pdVar;
        wh.p.g(context, "context");
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            ((g5) f5Var).c(str, x8.a(str, "TAG", "onActivityStateChanged state - ", b));
        }
        try {
            if (b == 0) {
                z7 z7Var = this.j;
                z7Var.getClass();
                wh.p.g(context, "context");
                M4 m4 = (M4) z7Var.d.get(context);
                if (m4 != null) {
                    wh.p.f(m4.d, "TAG");
                    for (Map.Entry entry : m4.a.entrySet()) {
                        View view = (View) entry.getKey();
                        K4 k4 = (K4) entry.getValue();
                        m4.c.a(view, k4.a, k4.b);
                    }
                    if (!m4.e.hasMessages(0)) {
                        m4.e.postDelayed(m4.f, m4.g);
                    }
                    m4.c.f();
                }
            } else if (b == 1) {
                z7 z7Var2 = this.j;
                z7Var2.getClass();
                wh.p.g(context, "context");
                M4 m5 = (M4) z7Var2.d.get(context);
                if (m5 != null) {
                    wh.p.f(m5.d, "TAG");
                    m5.c.a();
                    m5.e.removeCallbacksAndMessages(null);
                    m5.b.clear();
                }
            } else if (b == 2) {
                z7 z7Var3 = this.j;
                z7Var3.getClass();
                wh.p.g(context, "context");
                f5 f5Var2 = z7Var3.b;
                if (f5Var2 != null) {
                    String str2 = z7Var3.c;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).a(str2, "Activity destroyed, removing impression tracker");
                }
                M4 m6 = (M4) z7Var3.d.remove(context);
                if (m6 != null) {
                    m6.a.clear();
                    m6.b.clear();
                    m6.c.a();
                    m6.e.removeMessages(0);
                    m6.c.b();
                }
                if (context instanceof Activity) {
                    z7Var3.d.isEmpty();
                }
            } else {
                f5 f5Var3 = this.g;
                if (f5Var3 != null) {
                    String str3 = this.h;
                    wh.p.f(str3, "TAG");
                    ((g5) f5Var3).b(str3, "UnHandled sate ( " + ((int) b) + " ) received in onActivityStateChanged()");
                }
            }
            pdVar = this.f;
        } catch (Exception e) {
            f5 f5Var4 = this.g;
            if (f5Var4 != null) {
                String str4 = this.h;
                wh.p.f(str4, "TAG");
                ((g5) f5Var4).b(str4, "Exception in onActivityStateChanged with message : " + e.getMessage());
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            pdVar = this.f;
        } finally {
            this.f.getClass();
            wh.p.g(context, "context");
        }
        pdVar.getClass();
    }

    @Override // com.inmobi.media.md
    public final void a() {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "destroy");
        }
        Context context = (Context) this.i.get();
        View viewB = this.f.b();
        if (context != null && viewB != null) {
            this.j.a(context, viewB, this.e);
        }
        super.a();
        this.i.clear();
        this.f.a();
    }

    public final boolean a(C8 c8) {
        Object obj = ((D7) c8).t.get("isFullScreen");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        return ((t7) this.e).a == 0 && !(bool != null ? bool.booleanValue() : false);
    }
}
