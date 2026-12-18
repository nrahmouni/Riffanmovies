package com.aliyun.sls.android.producer;

import android.text.TextUtils;
import com.aliyun.sls.android.producer.utils.TimeUtils;
import com.qihoo.SdkProtected.OSETSDK.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@a
public class Log {
    private final Map<String, String> content = new LinkedHashMap();
    private final Object lock = new Object();
    private long logTime = TimeUtils.getTimeInMillis();

    private String numberToString(Number number) {
        try {
            return JSONObject.numberToString(number);
        } catch (JSONException unused) {
            return "";
        }
    }

    public Map<String, String> getContent() {
        Map<String, String> map;
        synchronized (this.lock) {
            map = this.content;
        }
        return map;
    }

    public long getLogTime() {
        return this.logTime;
    }

    public void putContent(String str, double d) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(d));
        }
    }

    public void putContent(String str, float f) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(f));
        }
    }

    public void putContent(String str, int i) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(i));
        }
    }

    public void putContent(String str, long j) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(j));
        }
    }

    public void putContent(String str, String str2) {
        synchronized (this.lock) {
            this.content.put(str, str2);
        }
    }

    public void putContent(String str, JSONArray jSONArray) {
        synchronized (this.lock) {
            try {
                if (jSONArray != null) {
                    this.content.put(str, jSONArray.toString());
                } else {
                    this.content.put(str, "null");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void putContent(String str, JSONObject jSONObject) {
        synchronized (this.lock) {
            try {
                if (jSONObject != null) {
                    this.content.put(str, jSONObject.toString());
                } else {
                    this.content.put(str, "null");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void putContent(String str, boolean z) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(z));
        }
    }

    public void putContent(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String strValueOf;
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        try {
            jSONObject2 = new JSONObject(jSONObject.toString());
        } catch (JSONException unused) {
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                Object objOpt = jSONObject2.opt(next);
                if (objOpt == null || JSONObject.NULL == objOpt || (objOpt instanceof Boolean)) {
                    strValueOf = String.valueOf(objOpt);
                } else if (objOpt instanceof JSONObject) {
                    strValueOf = ((JSONObject) objOpt).toString();
                } else if (objOpt instanceof JSONArray) {
                    strValueOf = ((JSONArray) objOpt).toString();
                } else {
                    strValueOf = objOpt instanceof Number ? numberToString((Number) objOpt) : objOpt.toString();
                }
                linkedHashMap.put(next, strValueOf);
            }
        }
        putContents(linkedHashMap);
    }

    public void putContents(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        synchronized (this.lock) {
            this.content.putAll(new LinkedHashMap(map));
        }
    }

    @Deprecated
    public void setLogTime(long j) {
        this.logTime = j;
    }
}
