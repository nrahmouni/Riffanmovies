package com.bytedance.sdk.openadsdk.core.EV;

import com.bytedance.sdk.openadsdk.core.model.oeT;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EO {
    public List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> Bc;
    public String Cc;
    public com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO EO;
    public int IlO;
    public int MY;
    private String NV;
    public String lEW;
    private oeT rp;
    public com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY tV;
    public List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> vCE;
    private final AtomicBoolean EV = new AtomicBoolean(false);
    public String DmF = "endcard_click";

    public void IlO(long j2) {
        com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(this.vCE, null, j2, this.NV, new com.bytedance.sdk.openadsdk.core.EV.MY.EO.MY(this.DmF, this.rp));
    }

    public int MY() {
        return this.IlO;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.EV.EO$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.values().length];
            IlO = iArr;
            try {
                iArr[com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.MY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.IlO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.EO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static float IlO(int i, int i2, int i3, int i4, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO) {
        if (i2 == 0 || i4 == 0) {
            return 0.0f;
        }
        float f = i;
        float f2 = i3;
        return IlO(my, ilO) / ((Math.abs((f / i2) - (f2 / i4)) + Math.abs((f - f2) / f)) + 1.0f);
    }

    public String Cc() {
        if (this.tV == com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.MY && this.EO == com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.MY) {
            return this.Cc;
        }
        return null;
    }

    public int EO() {
        return this.MY;
    }

    public void MY(long j2) {
        if (this.EV.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.EV.MY.EO.MY(this.Bc, null, j2, this.NV);
        }
    }

    public String tV() {
        int i = AnonymousClass1.IlO[this.tV.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.Cc;
            }
            if (i != 3) {
                return null;
            }
            return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.IlO + "\" height=\"" + this.MY + "\" src=\"" + this.Cc + "\"></iframe>";
        }
        com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO = this.EO;
        if (ilO == com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.MY) {
            return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.Cc + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
        }
        if (ilO != com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.EO) {
            return null;
        }
        return "<script src=\"" + this.Cc + "\"></script>";
    }

    public String vCE() {
        return this.Cc;
    }

    public EO(int i, int i2, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my, String str, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list2, String str2) {
        this.vCE = new ArrayList();
        this.Bc = new ArrayList();
        this.IlO = i;
        this.MY = i2;
        this.EO = ilO;
        this.tV = my;
        this.Cc = str;
        this.vCE = list;
        this.Bc = list2;
        this.lEW = str2;
    }

    public static EO MY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        String strOptString = jSONObject.optString("creativeType", com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.IlO.toString());
        String strOptString2 = jSONObject.optString("resourceType", com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.IlO.toString());
        String strOptString3 = jSONObject.optString("contentUrl");
        String strOptString4 = jSONObject.optString("clickThroughUri");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(jSONArrayOptJSONArray.optString(i)).IlO());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
            arrayList2.add(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(jSONArrayOptJSONArray2.optString(i2)).IlO());
        }
        return new EO(iOptInt, iOptInt2, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.valueOf(strOptString), com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.valueOf(strOptString2), strOptString3, arrayList, arrayList2, strOptString4);
    }

    private static float IlO(com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO) {
        int i = AnonymousClass1.IlO[my.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.EO.equals(ilO)) {
            return 1.0f;
        }
        return com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.MY.equals(ilO) ? 0.8f : 0.0f;
    }

    public void IlO(String str) {
        this.NV = str;
    }

    public JSONObject IlO() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.IlO);
        jSONObject.put("height", this.MY);
        jSONObject.put("creativeType", this.EO.toString());
        jSONObject.put("resourceType", this.tV.toString());
        jSONObject.put("contentUrl", this.Cc);
        jSONObject.put("clickThroughUri", this.lEW);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(this.vCE));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(this.Bc));
        return jSONObject;
    }

    public void IlO(oeT oet) {
        this.rp = oet;
    }
}
