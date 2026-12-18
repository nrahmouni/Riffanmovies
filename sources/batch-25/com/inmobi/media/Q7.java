package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Q7 extends PagerAdapter implements l8 {
    public final P7 a;
    public final d8 b;
    public final String c;
    public final int d;
    public final Handler e;
    public boolean f;
    public final SparseArray g;

    public static final void a(Object obj, Q7 q7) {
        wh.p.g(obj, "$item");
        wh.p.g(q7, "this$0");
        if (obj instanceof View) {
            d8 d8Var = q7.b;
            View view = (View) obj;
            d8Var.getClass();
            wh.p.g(view, "view");
            d8Var.m.a(view);
        }
    }

    public final void destroy() {
        this.f = true;
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.e.removeCallbacks((Runnable) this.g.get(this.g.keyAt(i)));
        }
        this.g.clear();
    }

    public Q7(P7 p7, d8 d8Var) {
        wh.p.g(p7, "mNativeDataModel");
        wh.p.g(d8Var, "mNativeLayoutInflater");
        this.a = p7;
        this.b = d8Var;
        this.c = Q7.class.getSimpleName();
        this.d = 50;
        this.e = new Handler(Looper.getMainLooper());
        this.g = new SparseArray();
    }

    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        wh.p.g(viewGroup, "container");
        wh.p.g(obj, "item");
        if (obj instanceof View) {
            viewGroup.removeView((View) obj);
        }
        Runnable runnable = (Runnable) this.g.get(i);
        if (runnable != null) {
            this.e.removeCallbacks(runnable);
            wh.p.f(this.c, "TAG");
        }
        this.e.post(new z6.r2(obj, this));
    }

    public final int getCount() {
        return this.a.d();
    }

    public final int getItemPosition(Object obj) {
        wh.p.g(obj, "item");
        View view = obj instanceof View ? (View) obj : null;
        Object tag = view != null ? view.getTag() : null;
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -2;
    }

    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        View relativeLayout;
        wh.p.g(viewGroup, "container");
        wh.p.f(this.c, "TAG");
        H7 h7B = this.a.b(i);
        if (h7B == null || (relativeLayout = a(i, viewGroup, h7B)) == null) {
            relativeLayout = new RelativeLayout(viewGroup.getContext());
        }
        relativeLayout.setTag(Integer.valueOf(i));
        viewGroup.addView(relativeLayout);
        return relativeLayout;
    }

    public final boolean isViewFromObject(View view, Object obj) {
        wh.p.g(view, "view");
        wh.p.g(obj, "obj");
        return wh.p.b(view, obj);
    }

    public final ViewGroup a(int i, ViewGroup viewGroup, H7 h7) {
        wh.p.g(viewGroup, "parent");
        wh.p.g(h7, "pageContainerAsset");
        ViewGroup viewGroupA = this.b.a(viewGroup, h7);
        if (viewGroupA != null) {
            int iAbs = Math.abs(this.b.k - i);
            z6.q2 q2Var = new z6.q2(this, i, viewGroupA, viewGroup, h7);
            this.g.put(i, q2Var);
            this.e.postDelayed(q2Var, iAbs * this.d);
        }
        return viewGroupA;
    }

    public static final void a(Q7 q7, int i, ViewGroup viewGroup, ViewGroup viewGroup2, H7 h7) {
        wh.p.g(q7, "this$0");
        wh.p.g(viewGroup, "$it");
        wh.p.g(viewGroup2, "$parent");
        wh.p.g(h7, "$pageContainerAsset");
        if (q7.f) {
            return;
        }
        q7.g.remove(i);
        d8 d8Var = q7.b;
        d8Var.getClass();
        wh.p.g(viewGroup, "container");
        wh.p.g(viewGroup2, "parent");
        wh.p.g(h7, "root");
        d8Var.b(viewGroup, h7);
    }
}
