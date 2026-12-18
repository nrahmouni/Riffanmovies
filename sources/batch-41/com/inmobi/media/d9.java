package com.inmobi.media;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.inmobi.commons.core.configs.AdConfig;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d9 {
    public static volatile WeakReference d;
    public int a;
    public final HashMap b;
    public static final HashMap c = kotlin.collections.a.j(new Pair[]{ih.i.a(j8.class, (byte) 0), ih.i.a(Ib.class, (byte) 1), ih.i.a(Hb.class, (byte) 2), ih.i.a(J7.class, (byte) 3), ih.i.a(ImageView.class, (byte) 6), ih.i.a(M8.class, (byte) 7), ih.i.a(P8.class, (byte) 4), ih.i.a(Button.class, (byte) 5), ih.i.a(t8.class, (byte) 8), ih.i.a(Ya.class, (byte) 9), ih.i.a(x4.class, (byte) 10)});
    public static WeakReference e = new WeakReference(null);
    public static int f = 1;
    public static int g = 1;

    /* JADX WARN: Code duplicated, block: B:41:0x0083 */
    public final View a(Context context, D7 d7, AdConfig adConfig) {
        byte b;
        View viewA;
        wh.p.g(context, "context");
        wh.p.g(d7, "asset");
        wh.p.g(adConfig, "adConfig");
        wh.p.g(d7, "nativeAsset");
        if (!(d7 instanceof H7)) {
            switch (d7.c) {
                case "CTA":
                    b = 5;
                    break;
                case "GIF":
                    b = 10;
                    break;
                case "ICON":
                    b = 6;
                    break;
                case "TEXT":
                    b = 4;
                    break;
                case "IMAGE":
                    b = 6;
                    break;
                case "TIMER":
                    b = 8;
                    break;
                case "VIDEO":
                    b = 7;
                    break;
                case "WEBVIEW":
                    b = 9;
                    break;
                default:
                    b = -1;
                    break;
            }
        } else {
            H7 h7 = (H7) d7;
            if (h7.C) {
                b = 0;
            } else if (h7.D) {
                byte b2 = h7.z;
                b = (b2 != 0 && b2 == 1) ? (byte) 2 : (byte) 1;
            } else {
                b = 3;
            }
        }
        View view = null;
        if (-1 == b) {
            wh.p.f("d9", "TAG");
            return null;
        }
        R8 r8 = (R8) this.b.get(Byte.valueOf(b));
        if (r8 != null) {
            wh.p.g(context, "context");
            wh.p.g(d7, "asset");
            wh.p.g(adConfig, "adConfig");
            e = new WeakReference(context);
            if (r8.a.isEmpty()) {
                r8.b++;
                viewA = r8.a(context);
            } else {
                r8.c++;
                viewA = (View) jh.x.B(r8.a);
                r8.d.a--;
            }
            view = viewA;
            if (view != null) {
                r8.a(view, d7, adConfig);
            }
        }
        return view;
    }

    public d9(Context context) {
        e = new WeakReference(context);
        this.b = kotlin.collections.a.j(new Pair[]{ih.i.a((byte) 0, new W8(this)), ih.i.a((byte) 3, new S8(this)), ih.i.a((byte) 1, new b9(this)), ih.i.a((byte) 2, new X8(this)), ih.i.a((byte) 6, new V8(this)), ih.i.a((byte) 10, new U8(this)), ih.i.a((byte) 7, new a9(this)), ih.i.a((byte) 4, new Y8(this)), ih.i.a((byte) 5, new T8(this)), ih.i.a((byte) 8, new Z8(this)), ih.i.a((byte) 9, new c9(this))});
    }

    public final void b(View view) {
        Byte b = (Byte) c.get(view.getClass());
        byte bByteValue = b != null ? b.byteValue() : (byte) -1;
        if (-1 == bByteValue) {
            wh.p.f("d9", "TAG");
            view.toString();
            return;
        }
        R8 r8 = (R8) this.b.get(Byte.valueOf(bByteValue));
        if (r8 == null) {
            wh.p.f("d9", "TAG");
            return;
        }
        if (this.a >= 300) {
            int size = 0;
            R8 r9 = null;
            Iterator it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                R8 r10 = (R8) ((Map.Entry) it.next()).getValue();
                if (r10.a.size() > size) {
                    size = r10.a.size();
                    r9 = r10;
                }
            }
            if (r9 != null && r9.a.size() > 0) {
                jh.x.B(r9.a);
            }
        }
        r8.a(view);
    }

    public static final void a(d9 d9Var, Button button, D7 d7) {
        d9Var.getClass();
        E7 e7 = d7.d;
        wh.p.e(e7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeCtaAsset.NativeCtaAssetStyle");
        K7 k7 = (K7) e7;
        button.setLayoutParams(new ViewGroup.LayoutParams(N8.a(((E7) k7).a.x), N8.a(((E7) k7).a.y)));
        Object obj = d7.e;
        button.setText(obj instanceof CharSequence ? (CharSequence) obj : null);
        button.setTextSize(1, N8.a(k7.l));
        int color = Color.parseColor("#ff000000");
        try {
            String str = k7.n;
            Locale locale = Locale.US;
            wh.p.f(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            color = Color.parseColor(lowerCase);
        } catch (IllegalArgumentException e2) {
            wh.p.f("d9", "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e2);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
        button.setTextColor(color);
        int color2 = Color.parseColor("#00000000");
        try {
            color2 = Color.parseColor(k7.a());
        } catch (IllegalArgumentException e3) {
            wh.p.f("d9", "TAG");
            w5 w5Var2 = w5.a;
            d2 d2Var2 = new d2(e3);
            wh.p.g(d2Var2, "event");
            w5.d.a(d2Var2);
        }
        button.setBackgroundColor(color2);
        button.setTextAlignment(4);
        button.setGravity(17);
        N8.a(button, k7.o);
        N8.a(button, k7);
    }

    public static final void a(d9 d9Var, ImageView imageView, D7 d7) {
        int i;
        int i2;
        int i3;
        String str;
        d9Var.getClass();
        Object obj = d7.e;
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            int iA = N8.a(d7.d.a.x);
            int iA2 = N8.a(d7.d.a.y);
            String str3 = d7.d.g;
            if (wh.p.b(str3, "aspectFit")) {
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else if (wh.p.b(str3, "aspectFill")) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            Context context = (Context) e.get();
            int i4 = 0;
            if (context != null && iA > 0 && iA2 > 0) {
                int length = str2.length() - 1;
                int i5 = 0;
                boolean z = false;
                while (i5 <= length) {
                    boolean z2 = wh.p.i(str2.charAt(!z ? i5 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i5++;
                    } else {
                        z = true;
                    }
                }
                if (str2.subSequence(i5, length + 1).toString().length() > 0) {
                    R9 r9 = R9.a;
                    RequestCreator requestCreatorLoad = r9.a(context).load(str2);
                    Object objA = r9.a(new Q8(context, imageView, d7));
                    wh.p.e(objA, "null cannot be cast to non-null type com.squareup.picasso.Callback");
                    requestCreatorLoad.into(imageView, (Callback) objA);
                    if (fi.y.B("cross_button", d7.b, true) && ((str = d7.p) == null || str.length() == 0)) {
                        new Handler(Looper.getMainLooper()).postDelayed(new O8(context, imageView), 2000L);
                    }
                }
            }
            H7 h7 = d7.r;
            if (h7 == null || !wh.p.b("line", ((D7) h7).d.e)) {
                i = 0;
                i2 = 0;
                i3 = 0;
            } else {
                E7 e7 = ((D7) h7).d;
                int i6 = e7.c.x == d7.d.c.x ? 1 : 0;
                i2 = N8.a(e7.a.x) == N8.a(d7.d.a.x) + d7.d.c.x ? 1 : 0;
                i3 = N8.a(((D7) h7).d.c.y) == N8.a(d7.d.c.y) ? 1 : 0;
                i4 = N8.a(((D7) h7).d.a.y) == N8.a(d7.d.c.y) + N8.a(d7.d.a.y) ? 1 : 0;
                if (N8.a(((D7) h7).d.a.x) == N8.a(d7.d.a.x)) {
                    i = i4;
                    i2 = 1;
                    i4 = 1;
                } else {
                    i = i4;
                    i4 = i6;
                }
            }
            imageView.setPaddingRelative(i4, i3, i2, i);
            N8.a(imageView, d7.d);
        }
    }

    public static final void a(d9 d9Var, TextView textView, D7 d7) {
        d9Var.getClass();
        E7 e7 = d7.d;
        wh.p.e(e7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeTextAsset.NativeTextAssetStyle");
        m8 m8Var = (m8) e7;
        textView.setLayoutParams(new ViewGroup.LayoutParams(N8.a(((E7) m8Var).a.x), N8.a(((E7) m8Var).a.y)));
        Object obj = d7.e;
        textView.setText(obj instanceof CharSequence ? (CharSequence) obj : null);
        textView.setTypeface(Typeface.DEFAULT);
        byte b = m8Var.m;
        if (b == 0) {
            textView.setGravity(8388627);
        } else if (b == 1) {
            textView.setGravity(8388629);
        } else if (b == 2) {
            textView.setGravity(17);
        } else {
            textView.setGravity(8388627);
        }
        textView.setTextSize(1, N8.a(m8Var.l));
        int color = Color.parseColor("#ff000000");
        try {
            String str = m8Var.n;
            Locale locale = Locale.US;
            wh.p.f(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            color = Color.parseColor(lowerCase);
        } catch (IllegalArgumentException e2) {
            wh.p.f("d9", "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e2);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
        textView.setTextColor(color);
        int color2 = Color.parseColor("#00000000");
        try {
            color2 = Color.parseColor(m8Var.a());
        } catch (IllegalArgumentException e3) {
            wh.p.f("d9", "TAG");
            w5 w5Var2 = w5.a;
            d2 d2Var2 = new d2(e3);
            wh.p.g(d2Var2, "event");
            w5.d.a(d2Var2);
        }
        textView.setBackgroundColor(color2);
        textView.setTextAlignment(1);
        N8.a(textView, m8Var.o);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setHorizontallyScrolling(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        N8.a(textView, m8Var);
    }

    public final void a(View view) {
        wh.p.g(view, "view");
        if (!(view instanceof j8) && !(view instanceof J7)) {
            b(view);
            return;
        }
        J7 j7 = (J7) view;
        if (j7.getChildCount() == 0) {
            b(view);
            return;
        }
        Stack stack = new Stack();
        stack.push(j7);
        while (!stack.isEmpty()) {
            J7 j8 = (J7) stack.pop();
            int childCount = j8.getChildCount();
            while (true) {
                childCount--;
                if (-1 < childCount) {
                    View childAt = j8.getChildAt(childCount);
                    j8.removeViewAt(childCount);
                    if (childAt instanceof J7) {
                        stack.push(childAt);
                    } else {
                        wh.p.d(childAt);
                        b(childAt);
                    }
                }
            }
            wh.p.d(j8);
            b(j8);
        }
    }

    public static void a(t8 t8Var, D7 d7) {
        t8Var.setVisibility(4);
        wh.p.e(d7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeTimerAsset");
        q8 q8Var = (q8) d7;
        p8 p8Var = q8Var.x;
        o8 o8Var = p8Var.a;
        o8 o8Var2 = p8Var.b;
        try {
            long jA = o8Var != null ? o8Var.a() : 0L;
            long jA2 = o8Var2 != null ? o8Var2.a() : 0L;
            if (jA2 >= 0) {
                t8Var.setTimerValue(jA2);
                new Handler(Looper.getMainLooper()).postDelayed(new z6.w4(q8Var, t8Var), jA * ((long) 1000));
            }
        } catch (Exception e2) {
            wh.p.f("d9", "TAG");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e2, "event"));
        }
    }

    public static final void a(q8 q8Var, t8 t8Var) {
        wh.p.g(q8Var, "$timerAsset");
        wh.p.g(t8Var, "$timerView");
        if (e.get() != null) {
            if (q8Var.y) {
                t8Var.setVisibility(0);
            }
            t8Var.d();
        }
    }
}
