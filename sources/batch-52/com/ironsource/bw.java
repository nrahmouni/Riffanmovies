package com.ironsource;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class bw {
    private final vo a;
    private View b;
    private boolean c;
    private final ViewTreeObserver.OnGlobalLayoutListener d;
    private final ViewTreeObserver.OnWindowFocusChangeListener e;
    private final Rect f;

    public bw(vo voVar) {
        wh.p.g(voVar, "onVisibilityChangeListener");
        this.a = voVar;
        this.d = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ironsource.cx
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                bw.a(this.a);
            }
        };
        this.e = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.ironsource.dx
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                bw.a(this.a, z);
            }
        };
        this.f = new Rect();
    }

    private final void a() {
        boolean zC = c();
        if (this.c != zC) {
            this.c = zC;
            this.a.a(zC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(bw bwVar) {
        wh.p.g(bwVar, "this$0");
        bwVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(bw bwVar, boolean z) {
        wh.p.g(bwVar, "this$0");
        bwVar.a();
    }

    public final void a(View view) {
        wh.p.g(view, "view");
        this.b = view;
        view.getViewTreeObserver().addOnGlobalLayoutListener(this.d);
        view.getViewTreeObserver().addOnWindowFocusChangeListener(this.e);
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        View view = this.b;
        if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this.d);
        }
        View view2 = this.b;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.e);
        }
        this.b = null;
    }

    public final boolean c() {
        View view = this.b;
        if (view != null) {
            return cw.a(view, this.f);
        }
        return false;
    }
}
