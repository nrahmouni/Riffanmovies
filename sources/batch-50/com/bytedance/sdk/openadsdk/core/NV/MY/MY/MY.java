package com.bytedance.sdk.openadsdk.core.NV.MY.MY;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.MY.EO;
import com.bytedance.adsdk.ugeno.core.NV;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MY extends com.bytedance.adsdk.ugeno.MY.IlO<IlO> {
    private JSONArray BES;
    private int La;
    private int eeU;

    private void tV() {
        for (int i = 0; i < ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.size(); i++) {
            EO eo = (EO) ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.get(i);
            if (eo != null) {
                NV nv = new NV(((EO) this).MY);
                nv.IlO(((EO) this).cJK);
                ((IlO) ((EO) this).Cc).IlO(nv.IlO(eo.wPn(), ((EO) this).tV, null));
            }
        }
    }

    public View IlO() {
        try {
            IlO ilO = new IlO(((EO) this).MY);
            ((EO) this).Cc = ilO;
            ilO.IlO(this);
        } catch (Throwable unused) {
            ((EO) this).Cc = new View(((EO) this).MY);
        }
        return ((EO) this).Cc;
    }

    private void EO() {
        List list = ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO;
        if (list == null || list.isEmpty()) {
            return;
        }
        EO eo = (EO) ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.get(0);
        if (this.BES == null) {
            return;
        }
        for (int i = 0; i < this.BES.length(); i++) {
            NV nv = new NV(((EO) this).MY);
            nv.IlO(((EO) this).cJK);
            try {
                JSONObject jSONObjectOptJSONObject = this.BES.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        ((EO) this).tV.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        ((EO) this).tV.put("$item", jSONObjectOptJSONObject);
                    }
                    ((IlO) ((EO) this).Cc).IlO(nv.IlO(eo.wPn(), ((EO) this).tV, null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public MY(Context context) {
        super(context);
        this.eeU = 0;
        this.La = 0;
    }

    public void MY() {
        super.MY();
        View view = ((EO) this).Cc;
        if (!(view instanceof IlO)) {
            return;
        }
        ((IlO) view).setOrientation(this.eeU);
        ((IlO) ((EO) this).Cc).IlO(this);
        if (this.La == 1) {
            tV();
        } else {
            EO();
        }
    }

    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "driveMode":
                this.La = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0);
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.eeU = 1;
                    break;
                } else {
                    this.eeU = 0;
                    break;
                }
                break;
            case "dataList":
                this.BES = com.bytedance.adsdk.ugeno.Bc.MY.IlO(str2, null);
                break;
        }
    }

    public void IlO(EO eo) {
        if (eo == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.add(eo);
    }

    public void IlO(EO eo, ViewGroup.LayoutParams layoutParams) {
        if (eo == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.add(eo);
    }
}
