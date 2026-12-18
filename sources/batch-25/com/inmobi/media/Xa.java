package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Xa extends Md {
    public final /* synthetic */ Ya a;

    public final boolean a() {
        return !wh.p.b("Hidden", this.a.getViewState());
    }

    public Xa(Ya ya) {
        this.a = ya;
    }

    public final void a(I9 i9, Od od) {
        JSONObject jSONObjectA;
        wh.p.g(i9, "orientation");
        wh.p.g(od, "finalInsets");
        Ya ya = this.a;
        f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = Ya.P0;
            ((g5) f5Var).c(str, Wa.a(ya, str, "TAG", "fireOnSafeAreaChanged "));
        }
        StringBuilder sb = new StringBuilder("window.imraid.broadcastEvent('onSafeAreaChange', ");
        wh.p.g(od, "<this>");
        wh.p.g(i9, "orientation");
        try {
            od.getClass();
            wh.p.g(i9, "orientation");
            Nd nd = (Nd) od.a.get(i9);
            if (nd != null) {
                jSONObjectA = nd.a();
                jSONObjectA.put("orientation", J9.a(i9));
            } else {
                jSONObjectA = null;
            }
        } catch (Exception unused) {
        }
        sb.append(jSONObjectA);
        sb.append(')');
        ya.b(sb.toString());
        Ya ya2 = this.a;
        ya2.getClass();
        od.getClass();
        wh.p.g(i9, "orientation");
        Nd nd2 = (Nd) od.a.get(i9);
        if (nd2 == null) {
            return;
        }
        if (nd2.b == 0 && nd2.c == 0) {
            return;
        }
        ya2.setCloseAssetArea(nd2);
        wh.p.g(ya2, "renderView");
        Nd nd3 = ya2.M0;
        wh.p.g(nd3, "insets");
        View viewFindViewById = ya2.getRootView().findViewById(65531);
        t3 t3Var = viewFindViewById instanceof t3 ? (t3) viewFindViewById : null;
        if (t3Var == null) {
            return;
        }
        View viewFindViewById2 = ya2.getRootView().findViewById(65531);
        t3 t3Var2 = viewFindViewById2 instanceof t3 ? (t3) viewFindViewById2 : null;
        if (t3Var2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = t3Var.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = t3Var2.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 == null) {
            return;
        }
        layoutParams2.setMargins(0, nd3.b, nd3.c, 0);
        layoutParams4.setMargins(0, nd3.b, nd3.c, 0);
    }
}
