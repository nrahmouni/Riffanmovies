package com.bytedance.sdk.component.vCE.IlO.tV.IlO;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class IlO implements com.bytedance.sdk.component.vCE.IlO.tV.IlO {
    private long Bc;
    private long Cc;
    private String DmF;
    private byte EO;
    private String EV;
    public JSONObject IlO;
    private MY MY;
    private byte NV;
    private String lEW;
    private int rp;
    private byte tV;
    private long vCE;

    public IlO(String str, JSONObject jSONObject) {
        this.DmF = str;
        this.IlO = jSONObject;
    }

    public static com.bytedance.sdk.component.vCE.IlO.tV.IlO EO(String str) {
        try {
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(str);
            int iOptInt = jSONObjectJsonObjectInit.optInt("type");
            int iOptInt2 = jSONObjectJsonObjectInit.optInt("priority");
            IlO ilO = new IlO();
            ilO.IlO((byte) iOptInt);
            ilO.MY((byte) iOptInt2);
            ilO.IlO(jSONObjectJsonObjectInit.optJSONObject("event"));
            ilO.IlO(jSONObjectJsonObjectInit.optString("localId"));
            ilO.MY(jSONObjectJsonObjectInit.optString("genTime"));
            ilO.IlO(jSONObjectJsonObjectInit.optInt("channel"));
            return ilO;
        } catch (JSONException unused) {
            return null;
        }
    }

    public synchronized JSONObject Bc() {
        MY my;
        if (this.IlO == null && (my = this.MY) != null) {
            this.IlO = my.IlO(EV());
        }
        return this.IlO;
    }

    public MY IlO() {
        return this.MY;
    }

    public byte MY() {
        return this.NV;
    }

    public byte Cc() {
        return this.tV;
    }

    public long DmF() {
        return this.vCE;
    }

    public String EV() {
        return this.EV;
    }

    public void IlO(JSONObject jSONObject) {
        this.IlO = jSONObject;
    }

    public void MY(String str) {
        this.lEW = str;
    }

    public int NV() {
        return this.rp;
    }

    public long lEW() {
        return this.Cc;
    }

    public String rp() {
        return this.lEW;
    }

    public byte tV() {
        return this.EO;
    }

    public String vCE() {
        if (TextUtils.isEmpty(this.DmF)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.DmF);
            jSONObject.put("event", Bc());
            jSONObject.put("genTime", rp());
            jSONObject.put("priority", (int) this.tV);
            jSONObject.put("type", (int) this.EO);
            jSONObject.put("channel", this.rp);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public void IlO(byte b) {
        this.EO = b;
    }

    public void MY(long j) {
        this.vCE = j;
    }

    public IlO(String str, MY my) {
        this.DmF = str;
        this.MY = my;
    }

    public void IlO(String str) {
        this.DmF = str;
    }

    public void MY(byte b) {
        this.tV = b;
    }

    public void IlO(long j) {
        this.Cc = j;
    }

    public void IlO(int i) {
        this.rp = i;
    }

    private IlO() {
    }

    public void EO(byte b) {
        this.NV = b;
    }

    public String EO() {
        return this.DmF;
    }

    public void EO(long j) {
        this.Bc = j;
    }
}
