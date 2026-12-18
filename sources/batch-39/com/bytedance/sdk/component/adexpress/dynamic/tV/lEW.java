package com.bytedance.sdk.component.adexpress.dynamic.tV;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lEW {
    private float Bc;
    private float Cc;
    private Cc DmF;
    private float EO;
    private lEW EV;
    private String IlO;
    private float MY;
    private List<lEW> NV;
    private boolean bWL;
    private String hp;
    private float lEW;
    private List<List<lEW>> rp;
    private float tV;
    private float vCE;
    private Map<String, String> ea = new HashMap();
    private Map<Integer, String> zPa = new HashMap();

    public float Bc() {
        return this.EO;
    }

    public float Cc() {
        return this.Cc;
    }

    public String EO() {
        return this.IlO;
    }

    public String IlO() {
        return this.hp;
    }

    public Map<Integer, String> MY() {
        return this.zPa;
    }

    public float tV() {
        return this.tV;
    }

    public float vCE() {
        return this.MY;
    }

    public void AXM() {
        List<List<lEW>> list = this.rp;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<lEW> list2 : this.rp) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.rp = arrayList;
    }

    public void Bc(float f) {
        this.lEW = f;
    }

    public void Cc(float f) {
        this.vCE = f;
    }

    public float DmF() {
        return this.Bc;
    }

    public void EO(float f) {
        this.MY = f;
    }

    public List<lEW> EV() {
        return this.NV;
    }

    public void IlO(String str) {
        this.hp = str;
    }

    public void MY(String str) {
        this.IlO = str;
    }

    public Cc NV() {
        return this.DmF;
    }

    public int bWL() {
        vCE vceCc = this.DmF.Cc();
        return vceCc.quf() + vceCc.uvo();
    }

    public boolean cL() {
        List<lEW> list = this.NV;
        return list == null || list.size() <= 0;
    }

    public List<List<lEW>> cl() {
        return this.rp;
    }

    public float ea() {
        vCE vceCc = this.DmF.Cc();
        return hp() + vceCc.ea() + vceCc.zPa() + (vceCc.rp() * 2.0f);
    }

    public boolean es() {
        return this.bWL;
    }

    public int hp() {
        vCE vceCc = this.DmF.Cc();
        return vceCc.KC() + vceCc.Ea();
    }

    public boolean kBB() {
        return this.DmF.Cc().PTq() < 0 || this.DmF.Cc().VH() < 0 || this.DmF.Cc().aa() < 0 || this.DmF.Cc().ED() < 0;
    }

    public float lEW() {
        return this.vCE;
    }

    public boolean oeT() {
        return TextUtils.equals(this.DmF.Cc().wPn(), "flex");
    }

    public lEW rp() {
        return this.EV;
    }

    public void tV(float f) {
        this.EO = f;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.IlO + "', x=" + this.MY + ", y=" + this.EO + ", width=" + this.vCE + ", height=" + this.Bc + ", remainWidth=" + this.lEW + ", rootBrick=" + this.DmF + ", childrenBrickUnits=" + this.NV + '}';
    }

    public String vAh() {
        return this.DmF.Cc().vAh();
    }

    public void vCE(float f) {
        this.Bc = f;
    }

    public Map<String, String> xF() {
        return this.ea;
    }

    public float zPa() {
        vCE vceCc = this.DmF.Cc();
        return bWL() + vceCc.cl() + vceCc.bWL() + (vceCc.rp() * 2.0f);
    }

    public void EO(String str) {
        this.DmF.Cc().vCE(str);
    }

    public void IlO(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    this.zPa.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void MY(float f) {
        this.Cc = f;
    }

    public void MY(List<List<lEW>> list) {
        this.rp = list;
    }

    public void IlO(float f) {
        this.tV = f;
    }

    public void IlO(Cc cc2) {
        this.DmF = cc2;
    }

    public void IlO(List<lEW> list) {
        this.NV = list;
    }

    public void IlO(lEW lew) {
        this.EV = lew;
    }

    public void IlO(boolean z) {
        this.bWL = z;
    }

    public void IlO(String str, String str2) {
        this.ea.put(str, str2);
    }

    public String IlO(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.DmF.MY());
        sb.append(":");
        sb.append(this.IlO);
        if (this.DmF.Cc() != null) {
            sb.append(":");
            sb.append(this.DmF.Cc().NST());
        }
        sb.append(":");
        sb.append(i);
        return sb.toString();
    }
}
