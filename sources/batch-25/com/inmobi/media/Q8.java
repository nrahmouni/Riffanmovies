package com.inmobi.media;

import android.content.Context;
import android.widget.ImageView;
import com.ironsource.qs;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Q8 implements InvocationHandler {
    public final D7 a;
    public final WeakReference b;
    public final WeakReference c;

    public Q8(Context context, ImageView imageView, D7 d7) {
        wh.p.g(context, "context");
        wh.p.g(imageView, "imageView");
        wh.p.g(d7, "imageAsset");
        this.a = d7;
        this.b = new WeakReference(context);
        this.c = new WeakReference(imageView);
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String strA;
        HashMap map = d9.c;
        wh.p.f("d9", "access$getTAG$cp(...)");
        Objects.toString(method);
        if (fi.y.B("onError", method != null ? method.getName() : null, true)) {
            Context context = (Context) this.b.get();
            ImageView imageView = (ImageView) this.c.get();
            D7 d7 = this.a;
            if (context != null && imageView != null) {
                String str = d7.p;
                if (fi.y.B("cross_button", d7.b, true)) {
                    if (str != null) {
                        int length = str.length() - 1;
                        int i = 0;
                        boolean z = false;
                        while (i <= length) {
                            boolean z2 = wh.p.i(str.charAt(!z ? i : length), 32) <= 0;
                            if (z) {
                                if (!z2) {
                                    break;
                                }
                                length--;
                            } else if (z2) {
                                i++;
                            } else {
                                z = true;
                            }
                        }
                        strA = i7.a(length, 1, str, i);
                    } else {
                        strA = null;
                    }
                    if (strA == null || strA.length() == 0) {
                        N8.a(context, imageView);
                    }
                }
            }
            HashMap map2 = new HashMap();
            map2.put("[ERRORCODE]", "603");
            d7.a(qs.o, map2, null, null);
        }
        return null;
    }
}
