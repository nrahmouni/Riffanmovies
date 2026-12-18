package com.bytedance.adsdk.ugeno.DmF.EO;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.DmF.tV.EO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class IlO extends EO {
    private int La;

    public abstract String Bc(String str);

    @Override // com.bytedance.adsdk.ugeno.DmF.tV.EO
    public void MY() {
        this.IlO = DmF(this.IlO);
        super.MY();
        ((com.bytedance.adsdk.ugeno.DmF.tV.IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setColorFilter(this.La);
        ((com.bytedance.adsdk.ugeno.DmF.tV.IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    public IlO(Context context) {
        super(context);
        this.La = -16777216;
    }

    private String DmF(String str) {
        String strBc = Bc(str);
        if (TextUtils.isEmpty(strBc)) {
            return "";
        }
        return "local://".concat(String.valueOf(strBc));
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.tV.EO
    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        str.hashCode();
        if (str.equals("textColor")) {
            this.La = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
        }
    }
}
