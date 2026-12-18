package com.bytedance.sdk.openadsdk.core.EV.IlO;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.cL.Bc;
import com.bytedance.sdk.openadsdk.core.EV.MY.EO;
import com.bytedance.sdk.openadsdk.utils.BS;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class MY {
    public int Cc;
    public int EO;
    public int IlO;
    public final Context MY;
    public double tV;
    public IlO vCE;

    public static class IlO {
        public boolean EO;
        public int IlO;
        public int MY;
    }

    public abstract com.bytedance.sdk.openadsdk.core.EV.IlO IlO(String str, List<EO> list);

    public void IlO(Exception exc, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put("error_code", i);
            com.bytedance.sdk.openadsdk.ea.EO.IlO().IlO("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    public String MY(String str, List<EO> list) {
        Exception e;
        String strTV;
        int i = this.IlO;
        if (i >= 5) {
            return null;
        }
        this.IlO = i + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.Bc.MY.MY myEO = Bc.IlO().MY().EO();
            myEO.MY(str);
            com.bytedance.sdk.component.Bc.MY myIlO = myEO.IlO();
            strTV = myIlO.tV();
            try {
                myIlO.IlO();
            } catch (Exception e2) {
                e = e2;
                IlO(e, 0);
                if (!list.isEmpty()) {
                    EO.MY(list, com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.EO, -1L, null);
                }
            }
        } catch (Exception e3) {
            e = e3;
            strTV = null;
        }
        return strTV;
    }

    public MY(Context context, int i, int i2) {
        this.EO = 0;
        this.tV = 0.0d;
        if (i2 > 0 && i > 0) {
            this.tV = ((double) i) / ((double) i2);
        }
        float fBc = BS.Bc(context);
        if (fBc != 0.0f && i > 0) {
            this.EO = (int) (i / fBc);
        }
        this.MY = context.getApplicationContext();
    }

    public boolean IlO(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }
}
