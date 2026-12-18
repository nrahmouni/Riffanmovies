package com.bykv.vk.openvk.IlO.IlO.IlO.EO;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY {
    private String Bc;
    private String Cc;
    private String DmF;
    private long EO;
    private double EV;
    private int IlO;
    private int MY;
    private String NV;
    private int hp;
    private String lEW;
    private int rp;
    private double tV;
    private String vCE;
    private float bWL = -1.0f;
    private int ea = 0;
    private int zPa = 0;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private int f220cl = 0;
    private int cL = 0;
    private int es = 307200;
    private int xF = 1;

    public double Bc() {
        return this.EV;
    }

    public long Cc() {
        return this.EO;
    }

    public String DmF() {
        return this.Cc;
    }

    public int EO() {
        return this.MY;
    }

    public int IlO() {
        return this.rp;
    }

    public int MY() {
        return this.IlO;
    }

    public String NV() {
        return this.vCE;
    }

    public float lEW() {
        return this.bWL;
    }

    public int tV() {
        return this.hp;
    }

    public double vCE() {
        return this.tV;
    }

    public boolean AXM() {
        return this.f220cl == 0;
    }

    public void Bc(int i) {
        this.cL = i;
    }

    public void Cc(String str) {
        this.DmF = str;
    }

    public void DmF(int i) {
        this.zPa = i;
    }

    public void EO(int i) {
        this.MY = i;
    }

    public String EV() {
        return this.Bc;
    }

    public void IlO(int i) {
        this.rp = i;
    }

    public void MY(int i) {
        this.IlO = i;
    }

    public void NV(int i) {
        this.xF = Math.min(4, Math.max(1, i));
    }

    public String bWL() {
        if (TextUtils.isEmpty(this.NV)) {
            this.NV = com.bykv.vk.openvk.IlO.IlO.IlO.Bc.MY.IlO(this.Bc);
        }
        return this.NV;
    }

    public JSONObject cL() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", MY());
            jSONObject.put("cover_url", NV());
            jSONObject.put("cover_width", EO());
            jSONObject.put("endcard", rp());
            jSONObject.put("file_hash", bWL());
            jSONObject.put("resolution", DmF());
            jSONObject.put("size", Cc());
            jSONObject.put("video_duration", vCE());
            jSONObject.put("video_url", EV());
            jSONObject.put("playable_download_url", hp());
            jSONObject.put("if_playable_loading_show", es());
            jSONObject.put("remove_loading_page_type", xF());
            jSONObject.put("fallback_endcard_judge", IlO());
            jSONObject.put("video_preload_size", ea());
            jSONObject.put("reward_video_cached_type", zPa());
            jSONObject.put("execute_cached_type", cl());
            jSONObject.put("endcard_render", tV());
            jSONObject.put("replay_time", oeT());
            jSONObject.put("play_speed_ratio", lEW());
            if (Bc() > 0.0d) {
                jSONObject.put("start", Bc());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int cl() {
        return this.cL;
    }

    public int ea() {
        if (this.es < 0) {
            this.es = 307200;
        }
        long j = this.es;
        long j2 = this.EO;
        if (j > j2) {
            this.es = (int) j2;
        }
        return this.es;
    }

    public int es() {
        return this.ea;
    }

    public String hp() {
        return this.DmF;
    }

    public void lEW(int i) {
        this.ea = i;
    }

    public int oeT() {
        return this.xF;
    }

    public String rp() {
        return this.lEW;
    }

    public void tV(int i) {
        this.hp = i;
    }

    public void vCE(String str) {
        this.NV = str;
    }

    public int xF() {
        return this.zPa;
    }

    public int zPa() {
        return this.f220cl;
    }

    public void Cc(int i) {
        this.es = i;
    }

    public void EO(String str) {
        this.Bc = str;
    }

    public void IlO(long j) {
        this.EO = j;
    }

    public void MY(String str) {
        this.vCE = str;
    }

    public void tV(String str) {
        this.lEW = str;
    }

    public void vCE(int i) {
        this.f220cl = i;
    }

    public void IlO(double d) {
        this.tV = d;
    }

    public void IlO(String str) {
        this.Cc = str;
    }
}
