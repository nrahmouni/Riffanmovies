package com.bytedance.sdk.openadsdk.core.NV.MY;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MY extends com.bytedance.adsdk.ugeno.DmF.vCE.MY {
    private String BES;
    private String La;

    public MY(Context context) {
        super(context);
    }

    public void Bc(String str) {
        float f;
        float f2;
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) {
            str = "";
        }
        if (TextUtils.isEmpty(this.La) || TextUtils.equals(this.La, "null")) {
            this.La = "";
        }
        if (TextUtils.isEmpty(this.BES) || TextUtils.equals(this.BES, "null")) {
            this.BES = "";
        }
        String str2 = this.BES + str + this.La;
        ((com.bytedance.adsdk.ugeno.DmF.vCE.MY) this).IlO = str2;
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setText(str2);
        try {
            if (((com.bytedance.adsdk.ugeno.MY.EO) this).lMM) {
                f = ((com.bytedance.adsdk.ugeno.MY.EO) this).OOq;
            } else {
                f = ((com.bytedance.adsdk.ugeno.MY.EO) this).tl;
            }
            if (((com.bytedance.adsdk.ugeno.MY.EO) this).nvX) {
                f2 = ((com.bytedance.adsdk.ugeno.MY.EO) this).wPn;
            } else {
                f2 = ((com.bytedance.adsdk.ugeno.MY.EO) this).tl;
            }
            float fMeasureText = ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).getPaint().measureText(((com.bytedance.adsdk.ugeno.DmF.vCE.MY) this).IlO);
            if (fMeasureText >= 0.0f) {
                Cc((int) (f + fMeasureText + f2));
            }
        } catch (Throwable unused) {
        }
    }

    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        str.hashCode();
        if (!str.equals("before")) {
            if (str.equals("after")) {
                this.La = str2;
                return;
            }
            return;
        }
        this.BES = str2;
    }

    public void MY() {
        super.MY();
        if (TextUtils.isEmpty(this.La) || TextUtils.equals(this.La, "null")) {
            this.La = "";
        }
        if (TextUtils.isEmpty(this.BES) || TextUtils.equals(this.BES, "null")) {
            this.BES = "";
        }
        String str = this.BES + this.La;
        ((com.bytedance.adsdk.ugeno.DmF.vCE.MY) this).IlO = str;
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setText(str);
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setGravity(17);
    }
}
