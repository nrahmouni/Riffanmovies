package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c9 extends R8 {
    public final /* synthetic */ d9 e;

    public final View a(Context context) {
        wh.p.g(context, "context");
        try {
            Context applicationContext = context.getApplicationContext();
            wh.p.f(applicationContext, "getApplicationContext(...)");
            return new Ya(applicationContext, (byte) 0, null, null, false, null, 0L, null, null, 252);
        } catch (Exception e) {
            HashMap map = d9.c;
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    public final void a(View view, D7 d7, AdConfig adConfig) {
        wh.p.g(view, "view");
        wh.p.g(d7, "asset");
        wh.p.g(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof Ya) {
            Ya ya = (Ya) view;
            this.e.getClass();
            try {
                f9 f9Var = d7 instanceof f9 ? (f9) d7 : null;
                ya.a(Ya.O0, adConfig);
                f5 f5Var = ya.i;
                if (f5Var != null) {
                    String str = Ya.P0;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).a(str, "disableUrlsToOpenInExternalApp " + ya);
                }
                ya.s = true;
                Object obj = d7.e;
                String str2 = obj instanceof String ? (String) obj : null;
                String str3 = f9Var != null ? f9Var.y : null;
                if (str3 != null) {
                    int iHashCode = str3.hashCode();
                    if (iHashCode == -1081286672) {
                        if (!str3.equals("REF_IFRAME")) {
                        }
                        ya.d(str2);
                        return;
                    }
                    if (iHashCode == 84303) {
                        if (!str3.equals("URL")) {
                        }
                        ya.d(str2);
                        return;
                    } else if (iHashCode != 2228139) {
                        if (iHashCode != 83774455 || !str3.equals("REF_HTML")) {
                        }
                        ya.c(str2);
                        return;
                    } else {
                        if (!str3.equals("HTML")) {
                        }
                        ya.c(str2);
                        return;
                    }
                }
                ya.d(str2);
            } catch (Exception e) {
                wh.p.f("d9", "TAG");
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        }
    }

    public final void a(View view) {
        wh.p.g(view, "view");
        if (!(view instanceof Ya) || ((Ya) view).T) {
            return;
        }
        super.a(view);
    }
}
