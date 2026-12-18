package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class F9 extends ld {
    public final ld e;
    public z9 f;
    public final VastProperties g;
    public final f5 h;
    public final String i;
    public final float j;
    public final WeakReference k;
    public WeakReference l;

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        wh.p.g(viewGroup, "parent");
        return this.e.a(view, viewGroup, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F9(Context context, ld ldVar, A8 a8, z9 z9Var, VastProperties vastProperties, f5 f5Var) {
        super(a8);
        wh.p.g(context, "context");
        wh.p.g(ldVar, "mViewableAd");
        wh.p.g(a8, "adContainer");
        wh.p.g(vastProperties, "mVastProperties");
        this.e = ldVar;
        this.f = z9Var;
        this.g = vastProperties;
        this.h = f5Var;
        this.i = F9.class.getSimpleName();
        this.j = 1.0f;
        this.k = new WeakReference(context);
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

    public final X7 c() {
        return this.e.c();
    }

    public final View d() {
        return this.e.d();
    }

    public final void e() {
        try {
            x xVar = ((md) this).a;
            if ((xVar instanceof A8) && !((A8) xVar).k()) {
                z9 z9Var = this.f;
                if (z9Var != null) {
                    z9Var.a();
                }
                f5 f5Var = this.h;
                if (f5Var != null) {
                    String str = this.i;
                    wh.p.f(str, "TAG");
                    StringBuilder sb = new StringBuilder("Unregistered VideoView to OMID AdSession : ");
                    z9 z9Var2 = this.f;
                    sb.append(z9Var2 != null ? z9Var2.hashCode() : 0);
                    ((g5) f5Var).a(str, sb.toString());
                }
            }
        } catch (Exception e) {
            f5 f5Var2 = this.h;
            if (f5Var2 != null) {
                String str2 = this.i;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).b(str2, "Exception in stopTrackingForImpression with message : " + e.getMessage());
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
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
        try {
            f5 f5Var = this.h;
            if (f5Var != null) {
                String str = this.i;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "startTrackingForImpression");
            }
            if (((md) this).d.getViewability().getOmidConfig().isOmidEnabled()) {
                G9.a.getClass();
                if (Omid.isActive()) {
                    f5 f5Var2 = this.h;
                    if (f5Var2 != null) {
                        String str2 = this.i;
                        wh.p.f(str2, "TAG");
                        ((g5) f5Var2).a(str2, "OMID enabled and OM SDK initialised");
                    }
                    x xVar = ((md) this).a;
                    if (xVar instanceof A8) {
                        View videoContainerView = ((A8) xVar).getVideoContainerView();
                        M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                        if (m8 instanceof View) {
                            E8 mediaController = m8.getVideoView().getMediaController();
                            this.l = new WeakReference(m8);
                            f5 f5Var3 = this.h;
                            if (f5Var3 != null) {
                                String str3 = this.i;
                                wh.p.f(str3, "TAG");
                                ((g5) f5Var3).a(str3, "creating new OM SDK ad session");
                            }
                            z9 z9Var = this.f;
                            if (z9Var != null) {
                                z9Var.a(m8, mediaController != null ? mediaController.getFriendlyViews() : null, this.e.b());
                            }
                            f5 f5Var4 = this.h;
                            if (f5Var4 != null) {
                                String str4 = this.i;
                                wh.p.f(str4, "TAG");
                                StringBuilder sb = new StringBuilder("Registered ad view with OMID Video AdSession ");
                                z9 z9Var2 = this.f;
                                sb.append(z9Var2 != null ? z9Var2.hashCode() : 0);
                                ((g5) f5Var4).a(str4, sb.toString());
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            f5 f5Var5 = this.h;
            if (f5Var5 != null) {
                String str5 = this.i;
                wh.p.f(str5, "TAG");
                ((g5) f5Var5).b(str5, "Exception in startTrackingForImpression with message : " + e.getMessage());
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        } finally {
            this.e.a(map);
        }
    }

    public final void a(byte b) {
        try {
            f5 f5Var = this.h;
            if (f5Var != null) {
                String str = this.i;
                wh.p.f(str, "TAG");
                ((g5) f5Var).a(str, "onAdView - event - " + ((int) b));
            }
            int duration = 0;
            float fA = this.j;
            if (b == 13) {
                fA = 0.0f;
            } else if (b != 14) {
                if (b == 6) {
                    x xVar = ((md) this).a;
                    if (xVar instanceof A8) {
                        View videoContainerView = ((A8) xVar).getVideoContainerView();
                        M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                        if (m8 != null) {
                            duration = m8.getVideoView().getDuration();
                            Object tag = m8.getVideoView().getTag();
                            fA = a(tag instanceof C8 ? (C8) tag : null);
                        }
                    }
                } else if (b == 5) {
                    x xVar2 = ((md) this).a;
                    if ((xVar2 instanceof A8) && ((A8) xVar2).k()) {
                        return;
                    }
                }
            }
            z9 z9Var = this.f;
            if (z9Var != null) {
                z9Var.a(b, duration, fA, this.g);
            }
        } catch (Exception e) {
            f5 f5Var2 = this.h;
            if (f5Var2 != null) {
                String str2 = this.i;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).b(str2, "Exception in onAdEvent with message : " + e.getMessage());
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        } finally {
            this.e.a(b);
        }
    }

    public final void a(Context context, byte b) {
        wh.p.g(context, "context");
        f5 f5Var = this.h;
        if (f5Var != null) {
            String str = this.i;
            ((g5) f5Var).c(str, x8.a(str, "TAG", "onActivityStateChanged - state - ", b));
        }
        this.e.a(context, b);
    }

    public final void a() {
        super.a();
        f5 f5Var = this.h;
        if (f5Var != null) {
            String str = this.i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "destroy");
        }
        try {
            try {
                this.k.clear();
                WeakReference weakReference = this.l;
                if (weakReference != null) {
                    weakReference.clear();
                }
                this.f = null;
            } catch (Exception e) {
                f5 f5Var2 = this.h;
                if (f5Var2 != null) {
                    String str2 = this.i;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).b(str2, "Exception in destroy with message : " + e.getMessage());
                }
                w5 w5Var = w5.a;
                d2 d2Var = new d2(e);
                wh.p.g(d2Var, "event");
                w5.d.a(d2Var);
            }
        } finally {
            this.e.a();
        }
    }

    public final float a(C8 c8) {
        if (c8 == null) {
            return 0.0f;
        }
        Object obj = c8.t.get("currentMediaVolume");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        Object obj2 = c8.t.get("lastMediaVolume");
        Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num == null || num2 == null || num.intValue() <= 0 || num2.intValue() != 0) {
            return 0.0f;
        }
        return this.j;
    }
}
