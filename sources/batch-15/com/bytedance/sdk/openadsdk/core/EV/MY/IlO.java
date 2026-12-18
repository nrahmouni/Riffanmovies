package com.bytedance.sdk.openadsdk.core.EV.MY;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class IlO extends EO implements Comparable<IlO> {
    public long IlO;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.EV.MY.IlO$IlO, reason: collision with other inner class name */
    public static class C0010IlO {
        private final String IlO;
        private final long MY;
        private EO.EO EO = EO.EO.IlO;
        private boolean tV = false;

        public IlO IlO() {
            return new IlO(this.MY, this.IlO, this.EO, Boolean.valueOf(this.tV));
        }

        public C0010IlO(String str, long j) {
            this.IlO = str;
            this.MY = j;
        }
    }

    public static int IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length == 3) {
            try {
                return (int) ((Integer.parseInt(strArrSplit[0]) * 60 * 60 * 1000) + (Integer.parseInt(strArrSplit[1]) * 60 * 1000) + (Float.parseFloat(strArrSplit[2]) * 1000.0f));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    public IlO(long j, String str, EO.EO eo, Boolean bool) {
        super(str, eo, bool);
        this.IlO = j;
    }

    public boolean IlO(long j) {
        return this.IlO <= j && !Cc();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(IlO ilO) {
        if (ilO == null) {
            return 1;
        }
        long j = this.IlO;
        long j2 = ilO.IlO;
        if (j > j2) {
            return 1;
        }
        return j < j2 ? -1 : 0;
    }

    public JSONObject IlO() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", EO());
        jSONObject.put("trackingMilliseconds", this.IlO);
        return jSONObject;
    }
}
