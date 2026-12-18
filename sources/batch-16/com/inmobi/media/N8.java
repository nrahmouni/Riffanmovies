package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class N8 {
    public static ViewGroup.LayoutParams a(D7 d7, ViewGroup viewGroup) {
        wh.p.g(d7, "asset");
        wh.p.g(viewGroup, "parent");
        E7 e7 = d7.d;
        Point point = e7.a;
        Point point2 = e7.c;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(a(point.x), a(point.y));
        if (viewGroup instanceof J7) {
            I7 i7 = new I7(a(point.x), a(point.y));
            int iA = a(point2.x);
            int iA2 = a(point2.y);
            i7.a = iA;
            i7.b = iA2;
            return i7;
        }
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a(point.x), a(point.y));
            layoutParams2.setMargins(a(point2.x), a(point2.y), 0, 0);
            return layoutParams2;
        }
        if (viewGroup instanceof AbsListView) {
            return new AbsListView.LayoutParams(a(point.x), a(point.y));
        }
        if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a(point.x), a(point.y));
            layoutParams3.setMargins(a(point2.x), a(point2.y), 0, 0);
            return layoutParams3;
        }
        HashMap map = d9.c;
        wh.p.f("d9", "access$getTAG$cp(...)");
        return layoutParams;
    }

    public static int a(int i) {
        int i2;
        return ((((Context) d9.e.get()) instanceof InMobiAdActivity) || (i2 = d9.f) == 0) ? i : (int) (((((double) i2) * 1.0d) / ((double) d9.g)) * ((double) i));
    }

    public static void a(Context context, ImageView imageView) {
        Bitmap bitmapCreateBitmap;
        if (imageView.getDrawable() == null) {
            float f = N3.d().c;
            t3 t3Var = new t3(context, (byte) 0, null);
            if (Build.VERSION.SDK_INT < 28) {
                t3Var.layout(0, 0, (int) (a(40) * f), (int) (a(40) * f));
                t3Var.setDrawingCacheEnabled(true);
                t3Var.buildDrawingCache();
                bitmapCreateBitmap = t3Var.getDrawingCache();
                wh.p.f(bitmapCreateBitmap, "getDrawingCache(...)");
            } else {
                t3Var.layout(0, 0, (int) (a(40) * f), (int) (a(40) * f));
                bitmapCreateBitmap = Bitmap.createBitmap((int) (a(40) * f), (int) (a(40) * f), Bitmap.Config.ARGB_8888);
                wh.p.f(bitmapCreateBitmap, "createBitmap(...)");
                t3Var.draw(new Canvas(bitmapCreateBitmap));
            }
            imageView.setImageBitmap(bitmapCreateBitmap);
        }
    }

    public static final void a(TextView textView, ArrayList arrayList) {
        HashMap map = d9.c;
        int paintFlags = textView.getPaintFlags();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            int iHashCode = str.hashCode();
            if (iHashCode != -1178781136) {
                if (iHashCode != -1026963764) {
                    if (iHashCode != -891985998) {
                        if (iHashCode == 3029637 && str.equals("bold")) {
                            i |= 1;
                        }
                    } else if (str.equals("strike")) {
                        paintFlags |= 16;
                    }
                } else if (str.equals("underline")) {
                    paintFlags |= 8;
                }
            } else if (str.equals("italic")) {
                i |= 2;
            }
        }
        textView.setTypeface(Typeface.DEFAULT, i);
        textView.setPaintFlags(paintFlags);
    }

    public static void a(View view, E7 e7) {
        wh.p.g(view, "view");
        wh.p.g(e7, "assetStyle");
        int color = Color.parseColor("#00000000");
        try {
            color = Color.parseColor(e7.a());
        } catch (IllegalArgumentException e) {
            HashMap map = d9.c;
            wh.p.f("d9", "access$getTAG$cp(...)");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
        view.setBackgroundColor(color);
        if (wh.p.b("line", e7.e)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(color);
            if (wh.p.b("curved", e7.f)) {
                gradientDrawable.setCornerRadius(e7.h);
            }
            int color2 = Color.parseColor("#ff000000");
            try {
                String str = e7.i;
                Locale locale = Locale.US;
                wh.p.f(locale, "US");
                String lowerCase = str.toLowerCase(locale);
                wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                color2 = Color.parseColor(lowerCase);
            } catch (IllegalArgumentException e2) {
                HashMap map2 = d9.c;
                wh.p.f("d9", "access$getTAG$cp(...)");
                w5 w5Var2 = w5.a;
                d2 d2Var2 = new d2(e2);
                wh.p.g(d2Var2, "event");
                w5.d.a(d2Var2);
            }
            gradientDrawable.setStroke(1, color2);
            view.setBackground(gradientDrawable);
        }
    }

    public static final void a(View view) {
        HashMap map = d9.c;
        view.setBackground(null);
    }
}
