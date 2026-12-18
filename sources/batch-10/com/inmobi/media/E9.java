package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class E9 extends ld {
    public final ld e;
    public z9 f;
    public final f5 g;
    public final String h;

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        wh.p.g(viewGroup, "parent");
        return this.e.a(view, viewGroup, z);
    }

    public final View b() {
        return this.e.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E9(t7 t7Var, ld ldVar, z9 z9Var, f5 f5Var) {
        super(t7Var);
        wh.p.g(t7Var, "adContainer");
        wh.p.g(ldVar, "mViewableAd");
        this.e = ldVar;
        this.f = z9Var;
        this.g = f5Var;
        this.h = E9.class.getSimpleName();
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
        this.e.a(view, friendlyObstructionPurpose);
    }

    public final void b(HashMap map) {
        View viewG;
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "registerView");
        }
        x xVar = ((md) this).a;
        if (!(xVar instanceof t7) || (viewG = ((t7) xVar).g()) == null) {
            return;
        }
        f5 f5Var2 = this.g;
        if (f5Var2 != null) {
            String str2 = this.h;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "creating AD session");
        }
        z9 z9Var = this.f;
        if (z9Var != null) {
            z9Var.a(viewG, map, this.e.b());
        }
    }

    public final View d() {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "inflateView");
        }
        return this.e.d();
    }

    public final void e() {
        try {
            try {
                f5 f5Var = this.g;
                if (f5Var != null) {
                    String str = this.h;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).c(str, "stopTrackingForImpression");
                }
                z9 z9Var = this.f;
                if (z9Var != null) {
                    z9Var.a();
                }
            } catch (Exception e) {
                f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).b(str2, "Exception in stopTrackingForImpression with message : " + e.getMessage());
                }
            }
        } finally {
            this.e.e();
        }
    }

    public final void a(View view) {
        wh.p.g(view, "childView");
        this.e.a(view);
    }

    public final void a(HashMap map) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "startTrackingForImpression");
        }
        try {
            try {
                if (((md) this).d.getViewability().getOmidConfig().isOmidEnabled()) {
                    G9.a.getClass();
                    if (Omid.isActive()) {
                        f5 f5Var2 = this.g;
                        if (f5Var2 != null) {
                            String str2 = this.h;
                            wh.p.f(str2, "TAG");
                            ((g5) f5Var2).a(str2, "OMID enabled and initialised");
                        }
                        b(map);
                        a((byte) 19);
                    }
                }
            } catch (Exception e) {
                f5 f5Var3 = this.g;
                if (f5Var3 != null) {
                    String str3 = this.h;
                    wh.p.f(str3, "TAG");
                    ((g5) f5Var3).b(str3, "Exception in startTrackingForImpression with message : " + e.getMessage());
                }
            }
        } finally {
            this.e.a(map);
        }
    }

    public final void a(byte b) {
        y yVar;
        AdEvents adEvents;
        AdEvents adEvents2;
        try {
            try {
                f5 f5Var = this.g;
                if (f5Var != null) {
                    String str = this.h;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).c(str, "onAdEvent - event - " + ((int) b));
                }
                z9 z9Var = this.f;
                if (z9Var != null && z9.a(z9Var.e, (byte) 2)) {
                    byte b2 = b;
                    if (b2 == 0) {
                        y yVar2 = z9Var.g;
                        if (yVar2 != null && (adEvents2 = yVar2.a) != null) {
                            adEvents2.impressionOccurred();
                        }
                    } else if (b2 == 19 && (yVar = z9Var.g) != null && (adEvents = yVar.a) != null) {
                        adEvents.loaded();
                    }
                }
            } catch (Exception e) {
                f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).b(str2, "Exception in onAdEvent with message : " + e.getMessage());
                }
            }
        } finally {
            this.e.a(b);
        }
    }

    public final void a(Context context, byte b) {
        wh.p.g(context, "context");
        this.e.a(context, b);
    }

    public final void a() {
        super.a();
        f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "destroy");
        }
        try {
            this.f = null;
        } catch (Exception e) {
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                String str2 = this.h;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).b(str2, "Exception in destroy with message : " + e.getMessage());
            }
        } finally {
            this.e.a();
        }
    }
}
