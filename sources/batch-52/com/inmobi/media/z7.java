package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class z7 {
    public final byte a;
    public final f5 b;
    public final String c = z7.class.getSimpleName();
    public final WeakHashMap d = new WeakHashMap();
    public final WeakHashMap e = new WeakHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final w7 g = new w7();
    public final y7 h = new y7(this);
    public final x7 i = new x7();

    public final void a(Context context, View view, t7 t7Var, AdConfig.ViewabilityConfig viewabilityConfig) {
        wh.p.g(context, "context");
        wh.p.g(view, "view");
        wh.p.g(t7Var, "token");
        wh.p.g(viewabilityConfig, "viewabilityConfig");
        M4 m4 = (M4) this.d.get(context);
        if (m4 == null) {
            m4 = context instanceof Activity ? new M4(viewabilityConfig, new w3(this.i, (Activity) context, this.b), this.g) : new M4(viewabilityConfig, new T9(this.i, viewabilityConfig, (byte) 1, this.b), this.g);
            this.d.put(context, m4);
        }
        byte b = this.a;
        if (b == 0) {
            m4.a(view, t7Var, viewabilityConfig.getVideoImpressionMinPercentageViewed(), viewabilityConfig.getVideoImpressionMinTimeViewed());
        } else if (b == 1) {
            m4.a(view, t7Var, viewabilityConfig.getImpressionMinPercentageViewed(), viewabilityConfig.getImpressionMinTimeViewed());
        } else {
            m4.a(view, t7Var, viewabilityConfig.getImpressionMinPercentageViewed(), viewabilityConfig.getImpressionMinTimeViewed());
        }
    }

    public z7(byte b, f5 f5Var) {
        this.a = b;
        this.b = f5Var;
    }

    public final void a(Context context, t7 t7Var) {
        wh.p.g(context, "context");
        wh.p.g(t7Var, "token");
        M4 m4 = (M4) this.d.get(context);
        if (m4 != null) {
            wh.p.g(t7Var, "token");
            View view = null;
            for (Map.Entry entry : m4.a.entrySet()) {
                if (wh.p.b(((K4) entry.getValue()).a, t7Var)) {
                    view = (View) entry.getKey();
                    break;
                }
            }
            if (view != null) {
                wh.p.g(view, "view");
                m4.a.remove(view);
                m4.b.remove(view);
                m4.c.a(view);
            }
            if (m4.a.isEmpty()) {
                f5 f5Var = this.b;
                if (f5Var != null) {
                    String str = this.c;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).a(str, "Impression tracker is free, removing it");
                }
                M4 m5 = (M4) this.d.remove(context);
                if (m5 != null) {
                    m5.a.clear();
                    m5.b.clear();
                    m5.c.a();
                    m5.e.removeMessages(0);
                    m5.c.b();
                }
                if (context instanceof Activity) {
                    this.d.isEmpty();
                }
            }
        }
    }

    public final void a(Context context, View view, t7 t7Var) {
        wh.p.g(context, "context");
        wh.p.g(view, "view");
        wh.p.g(t7Var, "token");
        yd ydVar = (yd) this.e.get(context);
        if (ydVar != null) {
            if (t7Var != null) {
                View view2 = null;
                for (Map.Entry entry : ydVar.a.entrySet()) {
                    if (wh.p.b(((vd) entry.getValue()).d, t7Var)) {
                        view2 = (View) entry.getKey();
                        break;
                    }
                }
                if (view2 != null) {
                    ydVar.a(view2);
                }
            }
            if (ydVar.a.isEmpty()) {
                f5 f5Var = this.b;
                if (f5Var != null) {
                    String str = this.c;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).a(str, "Impression tracker is free, removing it");
                }
                yd ydVar2 = (yd) this.e.remove(context);
                if (ydVar2 != null) {
                    ydVar2.b();
                }
                if (context instanceof Activity) {
                    this.e.isEmpty();
                }
            }
        }
        this.f.remove(view);
    }

    public final void a(Context context, View view, t7 t7Var, rd rdVar, AdConfig.ViewabilityConfig viewabilityConfig) {
        wh.p.g(context, "context");
        wh.p.g(view, "view");
        wh.p.g(t7Var, "token");
        wh.p.g(rdVar, "listener");
        wh.p.g(viewabilityConfig, "config");
        yd t10 = (yd) this.e.get(context);
        if (t10 == null) {
            if (context instanceof Activity) {
                t10 = new w3(this.i, (Activity) context, this.b);
            } else {
                t10 = new T9(this.i, viewabilityConfig, (byte) 1, this.b);
            }
            y7 y7Var = this.h;
            f5 f5Var = t10.e;
            if (f5Var != null) {
                ((g5) f5Var).c("VisibilityTracker", "setVisibilityTrackerListener logger");
            }
            t10.j = y7Var;
            this.e.put(context, t10);
        }
        this.f.put(view, rdVar);
        byte b = this.a;
        if (b == 0) {
            t10.a(view, t7Var, viewabilityConfig.getVideoMinPercentagePlay());
        } else if (b == 1) {
            t10.a(view, t7Var, viewabilityConfig.getDisplayMinPercentageAnimate());
        } else {
            t10.a(view, t7Var, viewabilityConfig.getDisplayMinPercentageAnimate());
        }
    }
}
