package com.yk.e.object;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ErrMsgParams {
    private String apiUrl = "";
    private String reqData = "";
    private String repData = "";
    private String platform = "";
    private long apiCostTime = 0L;

    public long getApiCostTime() {
        return this.apiCostTime;
    }

    public String getApiUrl() {
        return this.apiUrl;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getRepData() {
        return this.repData;
    }

    public String getReqData() {
        return this.reqData;
    }

    public void setApiCostTime(long j) {
        this.apiCostTime = j;
    }

    public void setApiUrl(String str) {
        this.apiUrl = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setRepData(String str) {
        this.repData = str;
    }

    public void setReqData(String str) {
        this.reqData = str;
    }

    public String toString() {
        return "ErrMsgParams{apiUrl='" + this.apiUrl + "', reqData='" + this.reqData + "', repData='" + this.repData + "', platform='" + this.platform + "', apiCostTime=" + this.apiCostTime + '}';
    }
}
