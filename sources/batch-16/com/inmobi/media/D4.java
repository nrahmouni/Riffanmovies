package com.inmobi.media;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class D4 extends P {
    public final WeakReference e;
    public final x f;
    public final RelativeLayout g;
    public boolean h;

    public final void a(I9 i9) {
        wh.p.g(i9, "orientation");
        wh.p.g(i9, "orientation");
        ((P) this).b = i9;
        x xVar = this.f;
        wh.p.e(xVar, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
        Ya ya = (Ya) xVar;
        int iA = J9.a(i9);
        f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "fireOrientationChange " + ya + ' ' + iA);
        }
        ya.b("window.imraid.broadcastEvent('orientationChange','" + iA + "');");
    }

    public final void d() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D4(WeakReference weakReference, x xVar, RelativeLayout relativeLayout) {
        super(relativeLayout);
        wh.p.g(weakReference, "activityRef");
        wh.p.g(xVar, "adContainer");
        wh.p.g(relativeLayout, "adBackgroundView");
        this.e = weakReference;
        this.f = xVar;
        this.g = relativeLayout;
    }

    public final void b() {
        Activity activity = (Activity) this.e.get();
        if (!(activity instanceof InMobiAdActivity) ? false : ((InMobiAdActivity) activity).e) {
            try {
                w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.b(null);
                }
            } catch (Exception unused) {
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
            }
        } else {
            x xVar = this.f;
            wh.p.e(xVar, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            Ya ya = (Ya) xVar;
            ya.setFullScreenActivityContext(null);
            try {
                ya.a();
            } catch (Exception unused2) {
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
            }
            SparseArray sparseArray = InMobiAdActivity.k;
            x xVar2 = this.f;
            wh.p.g(xVar2, "container");
            InMobiAdActivity.k.remove(xVar2.hashCode());
        }
        this.f.b();
    }

    public final void c() {
        if (this.h) {
            return;
        }
        try {
            this.h = true;
            w fullScreenEventsListener = this.f.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.a(null);
            }
        } catch (Exception unused) {
        }
    }

    public final void f() {
        this.g.setBackgroundColor(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        md viewableAd = this.f.getViewableAd();
        View viewD = viewableAd != null ? viewableAd.d() : null;
        if (viewD != null) {
            ViewParent parent = viewD.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(viewD);
            }
            this.g.addView(viewD, layoutParams);
        }
    }

    public final void g() {
        if (1 == this.f.getPlacementType()) {
            try {
                HashMap map = new HashMap();
                md viewableAd = this.f.getViewableAd();
                if (viewableAd != null) {
                    viewableAd.a(map);
                }
            } catch (Exception unused) {
                w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.a();
                }
            }
        }
    }

    public final void a() {
        x xVar = this.f;
        Ya ya = xVar instanceof Ya ? (Ya) xVar : null;
        if (ya == null) {
            return;
        }
        f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = Ya.P0;
            ((g5) f5Var).a(str, Wa.a(ya, str, "TAG", "fireBackButtonPressedEvent "));
        }
        String str2 = ya.C;
        if (str2 != null) {
            ya.a(str2, "broadcastEvent('backButtonPressed')");
        }
        if (ya.B) {
            return;
        }
        try {
            ya.a();
        } catch (Exception unused) {
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }
}
