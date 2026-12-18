package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w3 extends yd {
    public final f5 n;
    public final String o;
    public final ViewTreeObserver.OnPreDrawListener p;
    public final WeakReference q;

    @Override // com.inmobi.media.yd
    public final int c() {
        return 100;
    }

    @Override // com.inmobi.media.yd
    public final void d() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(sd sdVar, Activity activity, f5 f5Var) {
        super(sdVar, (byte) 1, f5Var);
        wh.p.g(sdVar, "visibilityChecker");
        wh.p.g(activity, "activity");
        this.n = f5Var;
        String simpleName = w3.class.getSimpleName();
        this.o = simpleName;
        View decorView = activity.getWindow().getDecorView();
        wh.p.f(decorView, "getDecorView(...)");
        this.q = new WeakReference(decorView);
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            z6.z6 z6Var = new z6.z6(this);
            this.p = z6Var;
            viewTreeObserver.addOnPreDrawListener(z6Var);
        } else if (f5Var != null) {
            wh.p.f(simpleName, "TAG");
            ((g5) f5Var).b(simpleName, "Visibility Tracker was unable to track views because the  root view tree observer was not alive");
        }
    }

    public static final boolean a(w3 w3Var) {
        wh.p.g(w3Var, "this$0");
        w3Var.g();
        return true;
    }

    @Override // com.inmobi.media.yd
    public final void b() {
        f5 f5Var = this.n;
        if (f5Var != null) {
            String str = this.o;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "unregisterPreDrawListener");
        }
        View view = (View) this.q.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.p);
            }
        }
        super.b();
    }

    @Override // com.inmobi.media.yd
    public final void e() {
        f5 f5Var = this.n;
        if (f5Var != null) {
            String str = this.o;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        }
        if (this.i.get()) {
            return;
        }
        f5 f5Var2 = this.n;
        if (f5Var2 != null) {
            String str2 = this.o;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).c(str2, "unregisterPreDrawListener");
        }
        View view = (View) this.q.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.p);
            }
        }
        super.e();
    }

    @Override // com.inmobi.media.yd
    public final void f() {
        f5 f5Var = this.n;
        if (f5Var != null) {
            String str = this.o;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        }
        if (this.i.get()) {
            View view = (View) this.q.get();
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnPreDrawListener(this.p);
                } else {
                    f5 f5Var2 = this.n;
                    if (f5Var2 != null) {
                        String str2 = this.o;
                        wh.p.f(str2, "TAG");
                        ((g5) f5Var2).b(str2, "Visibility Tracker was unable to track views because the root view tree observer was not alive");
                    }
                }
            }
            super.f();
        }
    }
}
