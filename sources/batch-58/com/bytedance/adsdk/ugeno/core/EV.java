package com.bytedance.adsdk.ugeno.core;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EV {
    private EV Cc;
    private JSONObject EO;
    private com.bytedance.adsdk.ugeno.MY.EO IlO;
    private int MY;
    private EV tV;

    public com.bytedance.adsdk.ugeno.MY.EO IlO() {
        return this.IlO;
    }

    public int MY() {
        return this.MY;
    }

    public JSONObject EO() {
        return this.EO;
    }

    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        this.IlO = eo;
    }

    public void MY(EV ev) {
        this.Cc = ev;
    }

    public EV tV() {
        return this.tV;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.IlO + ", mEventType=" + this.MY + ", mEvent=" + this.EO + '}';
    }

    public void IlO(int i) {
        this.MY = i;
    }

    public void IlO(JSONObject jSONObject) {
        this.EO = jSONObject;
    }

    public void IlO(EV ev) {
        this.tV = ev;
    }
}
