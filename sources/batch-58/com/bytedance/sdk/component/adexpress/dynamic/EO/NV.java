package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class NV {
    public static Bc IlO(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc, com.bytedance.sdk.component.adexpress.dynamic.tV.NV nv, com.bytedance.sdk.component.adexpress.MY.hp hpVar) {
        String str = null;
        if (context == null || cc == null || bc == null) {
            return null;
        }
        String strGQ = bc.gQ();
        String strKBB = hpVar.kBB();
        strGQ.hashCode();
        switch (strGQ) {
            case "0":
                return new Cc(context, cc, bc);
            case "1":
                return new EO(context, cc, bc);
            case "2":
                return new MY(context, cc, bc);
            case "5":
                return bc.AK() == 1 ? new cl(context, cc, bc, bc.HTA()) : new zPa(context, cc, bc);
            case "6":
            case "11":
                return new bWL(context, cc, bc);
            case "7":
            case "14":
                return new rp(context, cc, bc);
            case "8":
                return new hp(context, cc, bc);
            case "9":
            case "16":
                return new ea(context, cc, bc, strGQ, nv.IlO(), nv.MY(), nv.tV(), nv.Bc());
            case "10":
                return new tV(context, cc, bc);
            case "12":
                return new zPa(context, cc, bc);
            case "13":
                return new cl(context, cc, bc);
            case "17":
            case "18":
                return new xF(context, cc, bc, strGQ, nv);
            case "20":
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return new EV(context, cc, bc, strKBB + "static/lotties/glass-swipe/glass-swipe.json", "20");
                }
                if (!TextUtils.isEmpty(strKBB)) {
                    str = strKBB + "brush_mask.json";
                }
                return new EV(context, cc, bc, str, "20");
            case "22":
                if (!com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return new es(context, cc, bc);
                }
                return new EV(context, cc, bc, strKBB + "static/lotties/202327swiper-up-star/index.json", "22");
            case "23":
                if (!com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return null;
                }
                return new EV(context, cc, bc, strKBB + "static/lotties/202327swiper-up-star/click.json", "23");
            case "24":
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return new IlO(context, cc, bc);
                }
                if (!TextUtils.isEmpty(strKBB)) {
                    str = strKBB + "swiper_up_star.json";
                }
                return new EV(context, cc, bc, str, "24");
            case "25":
                if (!com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return null;
                }
                return new EV(context, cc, bc, strKBB + "static/lotties/gesture-slide.json", "25");
            case "29":
                return new vCE(context, cc, bc, nv.IlO(), nv.MY(), nv.tV(), nv.Bc());
            default:
                return null;
        }
    }
}
