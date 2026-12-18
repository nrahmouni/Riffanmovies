package com.safedk.android.analytics.brandsafety;

import android.os.SystemClock;
import android.text.TextUtils;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ImpressionLog implements Serializable {
    public static final String A = "fgr";
    public static final String B = "vst";
    public static final String C = "adr";
    public static final String D = "url";
    public static final String E = "cuo";
    public static final String F = "typ";
    public static final String G = "vad";
    public static final String H = "mth";
    public static final String I = "ntw";
    public static final String J = "api";
    public static final String K = "org";
    public static final String L = "dec";
    public static final String M = "cnt";
    public static final String N = "can";
    public static final String O = "fin";
    public static final String P = "||";
    public static final String Q = "|";
    public static final String R = "=";
    public static final String S = "[...]";
    private static final String T = "ImpressionLog";
    private static final int U = 60;
    public static final String a = "pre";
    public static final String b = "pr2";
    public static final String c = "prd";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f94d = "mwl";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f95e = "mdl";
    public static final String f = "mwd";
    public static final String g = "mdd";
    public static final String h = "mck";
    public static final String i = "mdh";
    public static final String j = "mfd";
    public static final String k = "mrv";
    public static final String l = "add";
    public static final String m = "cim";
    public static final String n = "clk";
    public static final String o = "vib";
    public static final String p = "vie";
    public static final String q = "ppl";
    public static final String r = "lad";
    public static final String s = "lar";
    private static final long serialVersionUID = -1926507337766691667L;
    public static final String t = "img";
    public static final String u = "jsm";
    public static final String v = "wnr";
    public static final String w = "int";
    public static final String x = "rid";
    public static final String y = "exp";
    public static final String z = "bgr";
    private long V = Long.MAX_VALUE;
    private long W = Long.MAX_VALUE;
    private final Map<Long, List<String>> X = new TreeMap();

    public static class a {
        public String a;
        public String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public ImpressionLog() {
    }

    public ImpressionLog(ImpressionLog impressionLog) {
        a(impressionLog);
    }

    public synchronized void a(ImpressionLog impressionLog) {
        if (impressionLog != null) {
            this.V = Math.min(this.V, impressionLog.V);
            this.W = Math.min(this.W, impressionLog.W);
            synchronized (impressionLog) {
                for (Map.Entry<Long, List<String>> entry : impressionLog.X.entrySet()) {
                    List<String> arrayList = this.X.get(entry.getKey());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.X.put(entry.getKey(), arrayList);
                    }
                    arrayList.addAll(entry.getValue());
                }
            }
        }
    }

    private StringBuilder c(String str, a[] aVarArr) {
        StringBuilder sb = new StringBuilder(str);
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                String strA = aVar.b;
                if (aVar.a.equals(D)) {
                    strA = a(aVar.b, 60);
                }
                sb.append(Q).append(aVar.a).append(R).append(strA);
            }
        }
        return sb;
    }

    public synchronized void a(Long l2, Long l3, String str, a... aVarArr) {
        this.V = Math.min(this.V, l2.longValue());
        this.W = Math.min(this.W, l3.longValue());
        try {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sbC = c(str, aVarArr);
                List<String> arrayList = this.X.get(l3);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.X.put(l3, arrayList);
                    arrayList.add(sbC.toString());
                    Logger.d(T, "add event: " + ((Object) sbC) + " at: " + l2 + ", count: " + arrayList.size());
                } else if (!arrayList.contains(sbC.toString())) {
                    arrayList.add(sbC.toString());
                    Logger.d(T, "add event: " + ((Object) sbC) + " at: " + l2 + ", count: " + arrayList.size());
                }
            }
        } catch (NullPointerException e2) {
            Logger.d(T, "add event failed: type=" + str + ", logEvents=" + this.X + ", timeElapsed=" + l3);
        }
    }

    public void a(String str, a... aVarArr) {
        a(Long.valueOf(System.currentTimeMillis()), Long.valueOf(SystemClock.elapsedRealtime()), str, aVarArr);
    }

    public synchronized void b(Long l2, Long l3, String str, a... aVarArr) {
        this.V = Math.min(this.V, l2.longValue());
        this.W = Math.min(this.W, l3.longValue());
        if (!TextUtils.isEmpty(str)) {
            int iB = 0;
            StringBuilder sbC = c(str, aVarArr);
            for (List<String> list : this.X.values()) {
                for (String str2 : list) {
                    if (str2.contains(sbC.toString())) {
                        iB = b(str2);
                        list.remove(str2);
                        break;
                    }
                }
                iB = iB;
            }
            sbC.append(Q).append(M).append(R).append(iB + 1);
            List<String> arrayList = this.X.get(l3);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.X.put(l3, arrayList);
            }
            arrayList.add(sbC.toString());
            Logger.d(T, "add cumulative event: " + ((Object) sbC) + " at: " + l2 + ", count: " + arrayList.size());
        }
    }

    public void b(String str, a... aVarArr) {
        b(Long.valueOf(System.currentTimeMillis()), Long.valueOf(SystemClock.elapsedRealtime()), str, aVarArr);
    }

    private int b(String str) {
        try {
            String[] strArrSplit = str.split("cnt=");
            if (strArrSplit.length > 1) {
                return Integer.parseInt(strArrSplit[1]);
            }
        } catch (Exception e2) {
            Logger.d(T, "get cumulative event counter, failed to parse event count from: " + str);
        }
        return 0;
    }

    private String a(String str, int i2) {
        if (str != null && str.length() > i2) {
            return str.substring(0, ((i2 * 2) / 3) - 3) + S + str.substring((str.length() - (i2 / 3)) + 2);
        }
        return str;
    }

    public synchronized boolean a(String str) {
        boolean z2;
        Iterator<List<String>> it = this.X.values().iterator();
        while (it.hasNext()) {
            Iterator<String> it2 = it.next().iterator();
            while (it2.hasNext()) {
                if (it2.next().contains(str)) {
                    z2 = true;
                }
            }
        }
        z2 = false;
        return z2;
    }

    public int a() {
        return this.X.size();
    }

    public synchronized String toString() {
        StringBuilder sb;
        boolean z2;
        boolean z3 = true;
        sb = new StringBuilder();
        for (Map.Entry<Long, List<String>> entry : this.X.entrySet()) {
            for (String str : entry.getValue()) {
                if (z3) {
                    sb.append(this.V);
                    z2 = false;
                } else {
                    sb.append(P).append(entry.getKey().longValue() - this.W);
                    z2 = z3;
                }
                sb.append(Q).append(str);
                z3 = z2;
            }
        }
        return sb.toString();
    }
}
