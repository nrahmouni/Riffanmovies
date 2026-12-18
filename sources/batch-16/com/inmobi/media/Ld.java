package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Ld {
    public final ArrayList a;
    public final WeakReference b;

    public static final WindowInsets a(Ld ld, View view, WindowInsets windowInsets) {
        wh.p.g(ld, "this$0");
        wh.p.g(view, "<anonymous parameter 0>");
        wh.p.g(windowInsets, "windowInsets");
        if (ld.a.isEmpty()) {
            return windowInsets;
        }
        Iterator it = ld.a.iterator();
        while (it.hasNext()) {
            Pd pd = (Pd) ((Kd) it.next());
            pd.getClass();
            wh.p.g(windowInsets, "windowInsets");
            pd.a.a(windowInsets);
            try {
                Activity activity = (Activity) pd.e.get();
                if (!pd.a.a()) {
                    f5 f5Var = pd.b;
                    if (f5Var != null) {
                        ((g5) f5Var).a("WindowInsetsHandler", "listener is not interested in computing insets, skipping");
                    }
                } else if (activity == null) {
                    f5 f5Var2 = pd.b;
                    if (f5Var2 != null) {
                        ((g5) f5Var2).b("WindowInsetsHandler", "Activity is null, skipping safeArea computation");
                    }
                } else {
                    Nd ndB = y2.a(activity) ? hb.b(windowInsets) : hb.a(windowInsets);
                    Integer numF = N3.f();
                    int iIntValue = numF != null ? numF.intValue() : N3.a(windowInsets);
                    N3.a(Integer.valueOf(iIntValue));
                    pd.a(ndB, iIntValue);
                }
            } catch (Error e) {
                f5 f5Var3 = pd.b;
                if (f5Var3 != null) {
                    ((g5) f5Var3).b("WindowInsetsHandler", "Error in getting safeArea " + e.getMessage());
                }
            } catch (Exception e2) {
                f5 f5Var4 = pd.b;
                if (f5Var4 != null) {
                    ((g5) f5Var4).a("WindowInsetsHandler", "Exception in getting safeArea", e2);
                }
            }
        }
        return windowInsets;
    }

    public Ld(View view) {
        wh.p.g(view, "view");
        this.a = new ArrayList();
        this.b = new WeakReference(view);
        if (E3.a.F()) {
            view.setOnApplyWindowInsetsListener(new z6.z0(this));
        }
    }

    public final void a() {
        View view;
        this.a.clear();
        if (!E3.a.F() || (view = (View) this.b.get()) == null) {
            return;
        }
        view.setOnApplyWindowInsetsListener(null);
    }
}
