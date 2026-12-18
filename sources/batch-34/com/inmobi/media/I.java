package com.inmobi.media;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RegionIterator;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class I {
    public final Ya a;
    public final long b;
    public final Qa c;
    public final f5 d;
    public final Context e;
    public B f;
    public n4 g;
    public final ScheduledThreadPoolExecutor h;
    public final AtomicBoolean i;
    public ScheduledFuture j;
    public Pd k;
    public final H l;

    /* JADX WARN: Code duplicated, block: B:95:0x01ac */
    public static final void a(I i) {
        C c;
        float fHeight;
        n4 n4Var;
        Pair pair;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        i.getClass();
        Rect rect = new Rect();
        ArrayList arrayList = null;
        if (i.a.getRootView() != null && i.a.getVisibility() == 0 && Kb.m() && i.a.getGlobalVisibleRect(rect)) {
            Context context = i.e;
            wh.p.f(context, "context");
            wh.p.g(context, "<this>");
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                pair = new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
            } catch (Exception unused) {
                pair = new Pair(0, 0);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            Rect rect2 = new Rect();
            if (!i.a.getLocalVisibleRect(rect2) || rect2.isEmpty()) {
                c = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                View rootView = i.a.getRootView();
                if (rootView instanceof ViewGroup) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayDeque arrayDeque = new ArrayDeque();
                    arrayDeque.push(rootView);
                    boolean z = false;
                    while (!arrayDeque.isEmpty()) {
                        View view = (View) arrayDeque.pop();
                        if (view.getVisibility() == 0) {
                            if (wh.p.b(view, i.a)) {
                                z = true;
                            } else {
                                Rect rect3 = new Rect();
                                if (view.getLocalVisibleRect(rect3) && !rect3.isEmpty()) {
                                    Rect rect4 = new Rect();
                                    boolean globalVisibleRect = view.getGlobalVisibleRect(rect4);
                                    if (wh.p.b(view, i.a) || (globalVisibleRect && rect4.intersect(rect))) {
                                        if (!(view instanceof t3)) {
                                            boolean z2 = !E3.a.H() || view.getZ() >= i.a.getZ();
                                            if (z && z2) {
                                                arrayList3.add(rect4);
                                            }
                                            if (view instanceof ViewGroup) {
                                                ViewGroup viewGroup = (ViewGroup) view;
                                                for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                                                    arrayDeque.push(viewGroup.getChildAt(childCount));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    B b = i.f;
                    if (b != null && (rectF4 = b.b) != null) {
                        a(rect, arrayList3, rectF4);
                    }
                    B b2 = i.f;
                    if (b2 != null && (rectF3 = b2.b) != null) {
                        a(rect, arrayList3, rectF3);
                    }
                    B b3 = i.f;
                    if (b3 != null && (rectF2 = b3.c) != null) {
                        a(rect, arrayList3, rectF2);
                    }
                    B b4 = i.f;
                    if (b4 != null && (rectF = b4.d) != null) {
                        a(rect, arrayList3, rectF);
                    }
                    if (arrayList3.size() == 1) {
                        arrayList2.add(new RectF((Rect) arrayList3.get(0)));
                    } else {
                        Region region = new Region();
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            region.op((Rect) it.next(), Region.Op.UNION);
                        }
                        RegionIterator regionIterator = new RegionIterator(region);
                        Rect rect5 = new Rect();
                        while (regionIterator.next(rect5)) {
                            arrayList2.add(new RectF(rect5));
                        }
                    }
                }
                c = new C(new RectF(rect2), arrayList2, iIntValue, iIntValue2);
            }
        } else {
            c = null;
        }
        synchronized (i) {
            try {
                if (c == null) {
                    n4Var = new n4(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, null, null);
                } else {
                    RectF rectF5 = c.a;
                    if (rectF5.isEmpty()) {
                        n4Var = new n4(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, null, null);
                    } else {
                        float measuredHeight = i.a.getMeasuredHeight() * i.a.getMeasuredWidth();
                        if (measuredHeight <= StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) {
                            n4Var = new n4(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, null, null);
                        } else {
                            ArrayList<RectF> arrayList4 = new ArrayList();
                            int[] iArr = new int[2];
                            i.a.getLocationInWindow(iArr);
                            Pair pair2 = new Pair(Float.valueOf(iArr[0]), Float.valueOf(iArr[1]));
                            float fFloatValue = ((Number) pair2.component1()).floatValue();
                            float fFloatValue2 = ((Number) pair2.component2()).floatValue();
                            for (RectF rectF6 : c.b) {
                                arrayList4.add(new RectF(rectF6.left - fFloatValue, rectF6.top - fFloatValue2, rectF6.right - fFloatValue, rectF6.bottom - fFloatValue2));
                            }
                            ArrayList<RectF> arrayList5 = c.b;
                            if (arrayList5.isEmpty()) {
                                fHeight = 0.0f;
                            } else {
                                fHeight = 0.0f;
                                for (RectF rectF7 : arrayList5) {
                                    fHeight += rectF7.height() * rectF7.width();
                                }
                            }
                            float fMin = Math.min(fHeight, measuredHeight);
                            RectF rectF8 = new RectF(rectF5);
                            float fWidth = rectF8.width();
                            float fHeight2 = rectF8.height();
                            float fA = y2.a(Math.min((Math.max(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, ((fWidth <= StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD || fHeight2 <= StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) ? 0.0f : Math.max(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, fWidth * fHeight2)) - fMin) / measuredHeight) * 100.0f, 100.0f));
                            o4 o4Var = new o4(Math.max(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, y2.a(rectF5.left / N3.b())), Math.max(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, y2.a(rectF5.top / N3.b())), Math.max(0, y2.b(rectF5.width() / N3.b())), Math.max(0, y2.b(rectF5.height() / N3.b())));
                            if (!arrayList4.isEmpty()) {
                                ArrayList arrayList6 = new ArrayList(jh.t.r(arrayList4, 10));
                                for (RectF rectF9 : arrayList4) {
                                    arrayList6.add(new o4(Math.max(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, y2.a(rectF9.left / N3.b())), Math.max(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, y2.a(rectF9.top / N3.b())), Math.max(0, y2.b(rectF9.width() / N3.b())), Math.max(0, y2.b(y2.b(rectF9.height()) / N3.b()))));
                                }
                                arrayList = new ArrayList(jh.b0.v0(arrayList6, new D()));
                            }
                            n4Var = new n4(fA, o4Var, arrayList);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        i.a(n4Var);
    }

    public I(Ya ya, long j, Qa qa, f5 f5Var) {
        wh.p.g(ya, "adView");
        wh.p.g(qa, "listener");
        this.a = ya;
        this.b = j;
        this.c = qa;
        this.d = f5Var;
        this.e = ya.getContext();
        this.h = (ScheduledThreadPoolExecutor) m4.c.getValue();
        this.i = new AtomicBoolean(false);
        this.l = new H(this);
    }

    public final void a(n4 n4Var) {
        if (wh.p.b(n4Var, this.g)) {
            return;
        }
        Qa qa = this.c;
        qa.getClass();
        wh.p.g(n4Var, "metrics");
        Ya ya = qa.a;
        StringBuilder sb = new StringBuilder("window.mraidview.broadcastEvent('exposureChange', ");
        sb.append(n4Var.a);
        sb.append(", ");
        o4 o4Var = n4Var.b;
        Object jSONArray = "null";
        sb.append(o4Var != null ? p4.a(o4Var) : "null");
        sb.append(", ");
        ArrayList arrayList = n4Var.c;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(jh.t.r(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(p4.a((o4) it.next()));
            }
            jSONArray = new JSONArray((Collection) arrayList2);
        }
        sb.append(jSONArray);
        sb.append(");");
        ya.b(sb.toString());
        this.g = n4Var;
    }

    public static final void a(Rect rect, ArrayList arrayList, RectF rectF) {
        if (rectF.intersect(new RectF(rect))) {
            arrayList.add(new Rect(y2.b(rectF.left), y2.b(rectF.top), y2.b(rectF.right), y2.b(rectF.bottom)));
        }
    }
}
