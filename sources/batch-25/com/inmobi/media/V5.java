package com.inmobi.media;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class V5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final f5 b;
    public int c;
    public int d;

    public V5(FrameLayout frameLayout, f5 f5Var) {
        wh.p.g(frameLayout, "view");
        this.a = frameLayout;
        this.b = f5Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        try {
            f5 f5Var = this.b;
            if (f5Var != null) {
                String str = Y5.a;
                wh.p.f(str, "access$getTAG$p(...)");
                ((g5) f5Var).a(str, "close called");
            }
            this.c = y2.b(this.a.getWidth() / N3.b());
            this.d = y2.b(this.a.getHeight() / N3.b());
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            Boolean bool = Boolean.FALSE;
            synchronized (bool) {
                bool.notify();
                ih.s sVar = ih.s.a;
            }
        } catch (Exception e) {
            f5 f5Var2 = this.b;
            if (f5Var2 != null) {
                String str2 = Y5.a;
                ((g5) f5Var2).b(str2, Ed.a(e, j6.a(str2, "access$getTAG$p(...)", "SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); ")));
            }
        }
    }
}
