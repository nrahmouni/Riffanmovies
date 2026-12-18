package com.bytedance.adsdk.ugeno.IlO;

import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MY {
    private String Bc;
    private long Cc;
    private int EO;
    private Map<String, TreeMap<Float, String>> IlO;
    private long MY;
    private JSONObject lEW;
    private String tV;
    private IlO vCE;

    public static class IlO {
        public String IlO;
        public String MY;
    }

    public JSONObject IlO() {
        return this.lEW;
    }

    public Map<String, TreeMap<Float, String>> MY() {
        return this.IlO;
    }

    public IlO Bc() {
        return this.vCE;
    }

    public String Cc() {
        return this.tV;
    }

    public long EO() {
        return this.MY;
    }

    public void IlO(JSONObject jSONObject) {
        this.lEW = jSONObject;
    }

    public void MY(long j) {
        this.Cc = j;
    }

    public String lEW() {
        return this.Bc;
    }

    public int tV() {
        return this.EO;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.IlO + ", mDuration=" + this.MY + ", mPlayCount=" + this.EO + ", mPlayDirection=" + this.tV + ", mDelay=" + this.Cc + ", mTransformOrigin='" + this.vCE + "', mTimingFunction='" + this.Bc + "'}";
    }

    public long vCE() {
        return this.Cc;
    }

    public void IlO(Map<String, TreeMap<Float, String>> map) {
        this.IlO = map;
    }

    public void MY(String str) {
        this.Bc = str;
    }

    public void IlO(long j) {
        this.MY = j;
    }

    public void IlO(int i) {
        this.EO = i;
    }

    public void IlO(String str) {
        this.tV = str;
    }

    public void IlO(IlO ilO) {
        this.vCE = ilO;
    }
}
