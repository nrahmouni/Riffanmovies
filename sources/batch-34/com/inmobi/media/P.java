package com.inmobi.media;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.widget.RelativeLayout;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class P {
    public final RelativeLayout a;
    public I9 b;
    public float c;
    public boolean d;

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public abstract void f();

    public abstract void g();

    public P(RelativeLayout relativeLayout) {
        wh.p.g(relativeLayout, "adBackgroundView");
        this.a = relativeLayout;
        this.b = J9.a(N3.g());
        this.c = 1.0f;
    }

    public void a(I9 i9) {
        wh.p.g(i9, com.ironsource.a9.h.n);
        this.b = i9;
    }

    public final void e() {
        M3 m3;
        M3 m4;
        RelativeLayout.LayoutParams layoutParams;
        if (this.c == 1.0f) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(10);
            this.a.setLayoutParams(layoutParams2);
            return;
        }
        if (this.d) {
            O3 o3 = N3.a;
            Context context = this.a.getContext();
            wh.p.f(context, "getContext(...)");
            wh.p.g(context, "context");
            Display displayA = N3.a(context);
            if (displayA == null) {
                m4 = N3.b;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                displayA.getRealMetrics(displayMetrics);
                m3 = new M3(displayMetrics.widthPixels, displayMetrics.heightPixels);
                m4 = m3;
            }
        } else {
            O3 o4 = N3.a;
            Context context2 = this.a.getContext();
            wh.p.f(context2, "getContext(...)");
            wh.p.g(context2, "context");
            Display displayA2 = N3.a(context2);
            if (displayA2 == null) {
                m4 = N3.b;
            } else {
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                displayA2.getMetrics(displayMetrics2);
                m3 = new M3(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
                m4 = m3;
            }
        }
        Objects.toString(this.b);
        if (J9.b(this.b)) {
            layoutParams = new RelativeLayout.LayoutParams(yh.b.b(m4.a * this.c), -1);
            layoutParams.addRule(9);
        } else {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, yh.b.b(m4.b * this.c));
            layoutParams3.addRule(10);
            layoutParams = layoutParams3;
        }
        this.a.setLayoutParams(layoutParams);
    }
}
