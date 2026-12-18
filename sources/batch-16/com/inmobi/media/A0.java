package com.inmobi.media;

import android.os.Build;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.zzbch$zzq;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class A0 {
    public final Q0 a;
    public final Q0 b;
    public final Y c;
    public final String d;
    public long e;
    public f5 f;
    public final z0 g;
    public final y0 h;

    public final x0 a(S s, Integer num) {
        U u;
        wh.p.g(s, "networkRequest");
        if (num != null && SystemClock.elapsedRealtime() - this.e < num.intValue() * zzbch$zzq.zzf) {
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST), (short) 2009);
        }
        if (s != null) {
            Map map = s.D;
            if (map == null) {
                map = new HashMap();
            }
            s.D = map;
        }
        this.e = SystemClock.elapsedRealtime();
        wh.p.g(s, "mAdNetworkRequest");
        String simpleName = Q.class.getSimpleName();
        try {
            wh.p.g(s, "mRequest");
            m9 m9VarB = s.b();
            u = new U(m9VarB);
            try {
                if (m9VarB.b()) {
                    wh.p.f(simpleName, "TAG");
                }
            } catch (Exception unused) {
                wh.p.f(simpleName, "TAG");
            }
        } catch (Exception unused2) {
            u = null;
        }
        i9 i9Var = u != null ? u.a.c : null;
        if (u == null) {
            a(kotlin.collections.a.m(new Pair[]{ih.i.a("errorCode", (short) 2108)}));
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        }
        if (i9Var != null) {
            a(kotlin.collections.a.m(new Pair[]{ih.i.a("errorCode", i9Var.a.toString())}));
            InMobiAdRequestStatus inMobiAdRequestStatus = u.b;
            if (inMobiAdRequestStatus == null) {
                return null;
            }
            throw new K(inMobiAdRequestStatus, (short) 0);
        }
        wh.p.g(u, "adNetworkResponse");
        this.a.g0();
        try {
            return a(new JSONObject(u.a.a()));
        } catch (JSONException e) {
            a(kotlin.collections.a.m(new Pair[]{ih.i.a("errorCode", (short) 2113)}));
            f5 f5Var = this.f;
            if (f5Var != null) {
                String str = this.d;
                wh.p.f(str, "TAG");
                ((g5) f5Var).a(str, "Error while parsing ad response.", e);
            }
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        }
    }

    public A0(Q0 q0, Q0 q1, Y y) {
        wh.p.g(q0, "mAdStoreListener");
        wh.p.g(q1, "mTelemetryListener");
        wh.p.g(y, "mAdPlacement");
        this.a = q0;
        this.b = q1;
        this.c = y;
        this.d = A0.class.getSimpleName();
        this.g = new z0(this);
        this.h = new y0(this);
    }

    public static String a() throws JSONException {
        String strB = Kb.b();
        if (strB == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        LinkedHashMap linkedHashMap = K2.a;
        jSONObject.put("root", I2.a("root", strB, null).getLastUpdateTimeStamp());
        jSONObject.put("ads", I2.a("ads", strB, null).getLastUpdateTimeStamp());
        jSONObject.put("telemetry", I2.a("telemetry", strB, null).getLastUpdateTimeStamp());
        jSONObject.put("crashReporting", I2.a("crashReporting", strB, null).getLastUpdateTimeStamp());
        jSONObject.put("signals", I2.a("signals", strB, null).getLastUpdateTimeStamp());
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02b2 */
    /* JADX WARN: Code duplicated, block: B:130:0x02ca */
    /* JADX WARN: Code duplicated, block: B:134:0x02de */
    /* JADX WARN: Code duplicated, block: B:135:0x02df */
    /* JADX WARN: Code duplicated, block: B:137:0x02f0 */
    /* JADX WARN: Code duplicated, block: B:140:0x030a */
    /* JADX WARN: Code duplicated, block: B:152:0x0332 */
    /* JADX WARN: Code duplicated, block: B:155:0x034c */
    /* JADX WARN: Code duplicated, block: B:157:0x0350 */
    /* JADX WARN: Code duplicated, block: B:160:0x0364 */
    /* JADX WARN: Code duplicated, block: B:161:0x0389 */
    /* JADX WARN: Code duplicated, block: B:163:0x038c */
    /* JADX WARN: Code duplicated, block: B:164:0x0391 */
    /* JADX WARN: Code duplicated, block: B:166:0x0395 */
    /* JADX WARN: Code duplicated, block: B:171:0x03c8 */
    /* JADX WARN: Code duplicated, block: B:173:0x03ce */
    /* JADX WARN: Code duplicated, block: B:176:0x0427 */
    /* JADX WARN: Code duplicated, block: B:179:0x0434 */
    /* JADX WARN: Code duplicated, block: B:188:0x0457 */
    /* JADX WARN: Code duplicated, block: B:190:0x0465 */
    /* JADX WARN: Code duplicated, block: B:192:0x0469 */
    /* JADX WARN: Code duplicated, block: B:195:0x04a5 */
    /* JADX WARN: Code duplicated, block: B:197:0x04ac */
    /* JADX WARN: Code duplicated, block: B:199:0x04b2 */
    /* JADX WARN: Code duplicated, block: B:201:0x04cb */
    /* JADX WARN: Code duplicated, block: B:204:0x04e1 */
    /* JADX WARN: Code duplicated, block: B:206:0x04ec */
    /* JADX WARN: Code duplicated, block: B:209:0x04fc */
    /* JADX WARN: Code duplicated, block: B:210:0x0502 */
    /* JADX WARN: Code duplicated, block: B:96:0x024c */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x02f0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:173:0x03ce, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x0469, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [org.json.JSONArray] */
    public final x0 a(JSONObject jSONObject) {
        JSONException e;
        Object obj;
        Object obj2;
        f5 f5Var;
        x0 x0Var;
        JSONException e2;
        ?? jSONArray;
        f5 f5Var2;
        ?? r4;
        f5 f5Var3;
        f5 f5Var4;
        Map mapM;
        Boolean boolO;
        f5 f5Var5;
        f5 f5Var6;
        String string;
        f5 f5Var7;
        Map mapM2;
        String strM;
        String strB;
        f5 f5Var8;
        x0 x0VarA;
        f5 f5Var9;
        boolean zOptBoolean;
        f5 f5Var10;
        f5 f5Var11;
        f5 f5Var12;
        f5 f5Var13;
        f5 f5Var14;
        String str = "errorCode";
        try {
            f5 f5Var15 = this.f;
            if (f5Var15 != null) {
                String str2 = this.d;
                wh.p.f(str2, "TAG");
                ((g5) f5Var15).c(str2, "response - " + jSONObject);
            }
            JSONArray jSONArray2 = jSONObject.getJSONArray("adSets");
            wh.p.f(jSONArray2, "getJSONArray(...)");
            try {
                try {
                    try {
                        if (y2.a(jSONArray2)) {
                            obj = "networkType";
                            obj2 = "adType";
                        } else {
                            JSONObject jSONObject2 = jSONObject.getJSONArray("adSets").getJSONObject(0);
                            f5 f5Var16 = this.f;
                            if (f5Var16 != null) {
                                String strOptString = jSONObject.optString("requestId");
                                wh.p.f(strOptString, "optString(...)");
                                ((g5) f5Var16).e("requestID", strOptString);
                            }
                            f5 f5Var17 = this.f;
                            if (f5Var17 != null) {
                                String strOptString2 = jSONObject.optString("placementId");
                                wh.p.f(strOptString2, "optString(...)");
                                ((g5) f5Var17).e("placementID", strOptString2);
                            }
                            f5 f5Var18 = this.f;
                            if (f5Var18 != null) {
                                ((g5) f5Var18).e("adType", String.valueOf(this.c.b()));
                            }
                            f5 f5Var19 = this.f;
                            if (f5Var19 != null) {
                                ((g5) f5Var19).e("placementType", String.valueOf(this.c.m()));
                            }
                            f5 f5Var20 = this.f;
                            if (f5Var20 != null) {
                                ((g5) f5Var20).e("bundleID", String.valueOf(c1.a));
                            }
                            f5 f5Var21 = this.f;
                            if (f5Var21 != null) {
                                ((g5) f5Var21).e("deviceOSVersion", (String) E3.a.c().getSecond());
                            }
                            f5 f5Var22 = this.f;
                            if (f5Var22 != null) {
                                ((g5) f5Var22).e("networkType", E3.q());
                            }
                            f5 f5Var23 = this.f;
                            if (f5Var23 != null) {
                                String str3 = Build.MODEL;
                                wh.p.f(str3, "MODEL");
                                ((g5) f5Var23).e("deviceModel", str3);
                            }
                            f5 f5Var24 = this.f;
                            if (f5Var24 != null) {
                                ((g5) f5Var24).e("publisherID", String.valueOf(Kb.b()));
                            }
                            f5 f5Var25 = this.f;
                            if (f5Var25 != null) {
                                ((g5) f5Var25).e("sdkAdPod", String.valueOf(jSONObject2.optBoolean("isPod")));
                            }
                            f5 f5Var26 = this.f;
                            if (f5Var26 != null) {
                                ((g5) f5Var26).e("sdkVersion", "10.8.3");
                            }
                            f5 f5Var27 = this.f;
                            if (f5Var27 != null) {
                                ((g5) f5Var27).e("tpName", String.valueOf(Lb.d()));
                            }
                            f5 f5Var28 = this.f;
                            if (f5Var28 != null) {
                                ((g5) f5Var28).e("tpVersion", String.valueOf(Lb.f()));
                            }
                            f5 f5Var29 = this.f;
                            if (f5Var29 != null) {
                                ((g5) f5Var29).e("source", "sdk_android");
                            }
                            f5 f5Var30 = this.f;
                            if (f5Var30 != null) {
                                ((g5) f5Var30).e("mkVersion", Lb.a());
                            }
                            f5 f5Var31 = this.f;
                            if (f5Var31 != null) {
                                ((g5) f5Var31).e("isServerSideLogging", String.valueOf(jSONObject2.optBoolean("logEnabled", false)));
                            }
                            f5 f5Var32 = this.f;
                            if (f5Var32 != null) {
                                String strOptString3 = jSONObject2.optString("transactionId", "Not Set");
                                wh.p.f(strOptString3, "optString(...)");
                                ((g5) f5Var32).e("transactionID", strOptString3);
                            }
                            f5 f5Var33 = this.f;
                            if (f5Var33 != null) {
                                ((g5) f5Var33).e("webViewUserAgent", Kb.k());
                            }
                            String strA = a();
                            if (strA != null && (f5Var14 = this.f) != null) {
                                ((g5) f5Var14).e("configData", strA);
                            }
                            obj2 = "adType";
                            obj = "networkType";
                            try {
                                if (jSONObject2.optBoolean("isPod")) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    if (jSONObject2.has("ads")) {
                                        JSONArray jSONArray3 = jSONObject2.getJSONArray("ads");
                                        if (!(jSONArray3 == null || y2.a(jSONArray3))) {
                                            JSONArray jSONArray4 = jSONObject2.getJSONArray("ads");
                                            int i = 0;
                                            for (int length = jSONArray4.length(); i < length; length = length) {
                                                arrayList.add(i, jSONArray4.getJSONObject(i).optString("creativeId"));
                                                arrayList2.add(i, jSONArray4.getJSONObject(i).optString("impressionId"));
                                                i++;
                                            }
                                            f5 f5Var34 = this.f;
                                            if (f5Var34 != null) {
                                                ((g5) f5Var34).e("creativeID", jh.b0.f0(arrayList, " , ", null, null, 0, null, null, 62, null));
                                            }
                                            f5 f5Var35 = this.f;
                                            if (f5Var35 != null) {
                                                ((g5) f5Var35).e("impressionID", jh.b0.f0(arrayList2, " , ", null, null, 0, null, null, 62, null));
                                            }
                                        } else {
                                            f5Var13 = this.f;
                                            if (f5Var13 != null) {
                                                String str4 = this.d;
                                                wh.p.f(str4, "TAG");
                                                ((g5) f5Var13).b(str4, "no ads. cannot update vitals");
                                            }
                                        }
                                    } else {
                                        f5Var13 = this.f;
                                        if (f5Var13 != null) {
                                            String str5 = this.d;
                                            wh.p.f(str5, "TAG");
                                            ((g5) f5Var13).b(str5, "no ads. cannot update vitals");
                                        }
                                    }
                                } else {
                                    try {
                                        if (jSONObject2.has("ads")) {
                                            JSONArray jSONArray5 = jSONObject2.getJSONArray("ads");
                                            if (!(jSONArray5 == null || y2.a(jSONArray5))) {
                                                f5 f5Var36 = this.f;
                                                if (f5Var36 != null) {
                                                    String strOptString4 = jSONObject2.getJSONArray("ads").getJSONObject(0).optString("creativeId");
                                                    wh.p.f(strOptString4, "optString(...)");
                                                    ((g5) f5Var36).e("creativeID", strOptString4);
                                                }
                                                f5 f5Var37 = this.f;
                                                if (f5Var37 != null) {
                                                    String strOptString5 = jSONObject2.getJSONArray("ads").getJSONObject(0).optString("impressionId");
                                                    wh.p.f(strOptString5, "optString(...)");
                                                    ((g5) f5Var37).e("impressionID", strOptString5);
                                                }
                                            } else {
                                                str = "errorCode";
                                                f5Var12 = this.f;
                                                if (f5Var12 != null) {
                                                    String str6 = this.d;
                                                    wh.p.f(str6, "TAG");
                                                    ((g5) f5Var12).b(str6, "no ads. cannot update vitals");
                                                }
                                            }
                                        } else {
                                            str = "errorCode";
                                            f5Var12 = this.f;
                                            if (f5Var12 != null) {
                                                String str7 = this.d;
                                                wh.p.f(str7, "TAG");
                                                ((g5) f5Var12).b(str7, "no ads. cannot update vitals");
                                            }
                                        }
                                    } catch (JSONException e3) {
                                        e = e3;
                                        f5Var = this.f;
                                        if (f5Var != null) {
                                            String str8 = this.d;
                                            wh.p.f(str8, "TAG");
                                            ((g5) f5Var).a(str8, "error while update vitals", e);
                                        }
                                    }
                                }
                            } catch (JSONException e4) {
                                e = e4;
                                str = "errorCode";
                                f5Var = this.f;
                                if (f5Var != null) {
                                    String str9 = this.d;
                                    wh.p.f(str9, "TAG");
                                    ((g5) f5Var).a(str9, "error while update vitals", e);
                                }
                                try {
                                    if (jSONObject.optJSONArray("adSets") != null) {
                                        zOptBoolean = jSONObject.getJSONArray("adSets").getJSONObject(0).optBoolean("logEnabled", false);
                                        f5Var10 = this.f;
                                        if (f5Var10 != null) {
                                            String str10 = this.d;
                                            wh.p.f(str10, "TAG");
                                            ((g5) f5Var10).a(str10, "server side logger lever - " + zOptBoolean);
                                        }
                                        f5Var11 = this.f;
                                        if (f5Var11 != null) {
                                            ((g5) f5Var11).a(zOptBoolean);
                                        }
                                    }
                                } catch (JSONException e5) {
                                    f5 f5Var38 = this.f;
                                    if (f5Var38 != null) {
                                        String str11 = this.d;
                                        wh.p.f(str11, "TAG");
                                        ((g5) f5Var38).a(str11, "error while setting server-side logging lever", e5);
                                    }
                                    f5 f5Var39 = this.f;
                                    if (f5Var39 != null) {
                                        ((g5) f5Var39).a(false);
                                    }
                                }
                                x0Var = null;
                                try {
                                    f5Var6 = this.f;
                                    if (f5Var6 != null) {
                                        String str12 = this.d;
                                        wh.p.f(str12, "TAG");
                                        ((g5) f5Var6).c(str12, "parseAdResponse called");
                                    }
                                    jSONArray = jSONObject.getJSONArray("adSets");
                                    string = jSONObject.getString("requestId");
                                    try {
                                        if (jSONArray.length() != 0) {
                                            f5Var8 = this.f;
                                            if (f5Var8 != null) {
                                                String str13 = this.d;
                                                wh.p.f(str13, "TAG");
                                                ((g5) f5Var8).a(str13, "parseAdResponse responses available");
                                            }
                                            if (this.c.b() != null) {
                                                w0 w0Var = x0.Companion;
                                                JSONObject jSONObject3 = jSONArray.getJSONObject(0);
                                                wh.p.f(jSONObject3, "getJSONObject(...)");
                                                long jL = this.c.l();
                                                String strB2 = this.c.b();
                                                wh.p.d(string);
                                                f5 f5Var40 = this.f;
                                                w0Var.getClass();
                                                x0VarA = w0.a(jSONObject3, jL, strB2, string, f5Var40);
                                            } else {
                                                x0VarA = null;
                                            }
                                            if (x0VarA == null) {
                                                f5Var9 = this.f;
                                                if (f5Var9 != null) {
                                                    String str14 = this.d;
                                                    wh.p.f(str14, "TAG");
                                                    ((g5) f5Var9).b(str14, "adSet is null");
                                                }
                                                a(kotlin.collections.a.m(new Pair[]{ih.i.a(str, (short) 2114)}));
                                                throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                                            }
                                            x0Var = x0VarA;
                                            r4 = str;
                                            if (x0Var == null) {
                                                f5Var5 = this.f;
                                                if (f5Var5 != null) {
                                                    String str15 = this.d;
                                                    wh.p.f(str15, "TAG");
                                                    ((g5) f5Var5).b(str15, "Could not parse ad response:" + jSONObject);
                                                }
                                                a(kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2115)}));
                                                throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                                            }
                                            if (x0Var.m()) {
                                                if (x0Var.p() == null) {
                                                    mapM = kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2116)});
                                                    boolO = x0Var.o();
                                                    if (boolO != null) {
                                                        mapM.put("isRewarded", boolO);
                                                    }
                                                    a(mapM);
                                                    throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                                                }
                                                a(x0Var.o());
                                                f5Var3 = this.f;
                                                if (f5Var3 != null) {
                                                    String str16 = this.d;
                                                    wh.p.f(str16, "TAG");
                                                    ((g5) f5Var3).a(str16, "==== CHECKPOINT REACHED - PARSING COMPLETE ====");
                                                }
                                                f5Var4 = this.f;
                                                if (f5Var4 != null) {
                                                    ((g5) f5Var4).b();
                                                }
                                            } else {
                                                a(x0Var.o());
                                            }
                                            return x0Var;
                                        }
                                        f5Var7 = this.f;
                                        if (f5Var7 != null) {
                                            String str17 = this.d;
                                            wh.p.f(str17, "TAG");
                                            ((g5) f5Var7).b(str17, "Ad response received but no ad available:" + jSONObject);
                                        }
                                        mapM2 = kotlin.collections.a.m(new Pair[]{ih.i.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e)), ih.i.a(obj, E3.q()), ih.i.a("plId", Long.valueOf(this.c.l()))});
                                        strM = this.c.m();
                                        if (strM != null) {
                                            mapM2.put("plType", strM);
                                        }
                                        strB = this.c.b();
                                        if (strB != null) {
                                            mapM2.put(obj2, strB);
                                        }
                                        this.b.b("ServerNoFill", mapM2);
                                        throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), (short) 0);
                                    } catch (JSONException e6) {
                                        e2 = e6;
                                        f5Var2 = this.f;
                                        r4 = jSONArray;
                                        if (f5Var2 != null) {
                                            String str18 = this.d;
                                            wh.p.f(str18, "TAG");
                                            ((g5) f5Var2).a(str18, "Error while parsing ad response.", e2);
                                            r4 = jSONArray;
                                        }
                                    }
                                } catch (JSONException e7) {
                                    e2 = e7;
                                    jSONArray = str;
                                }
                                f5Var2 = this.f;
                                r4 = jSONArray;
                                if (f5Var2 != null) {
                                    String str19 = this.d;
                                    wh.p.f(str19, "TAG");
                                    ((g5) f5Var2).a(str19, "Error while parsing ad response.", e2);
                                    r4 = jSONArray;
                                }
                                if (x0Var == null) {
                                    f5Var5 = this.f;
                                    if (f5Var5 != null) {
                                        String str110 = this.d;
                                        wh.p.f(str110, "TAG");
                                        ((g5) f5Var5).b(str110, "Could not parse ad response:" + jSONObject);
                                    }
                                    a(kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2115)}));
                                    throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                                }
                                if (x0Var.m()) {
                                    if (x0Var.p() == null) {
                                        mapM = kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2116)});
                                        boolO = x0Var.o();
                                        if (boolO != null) {
                                            mapM.put("isRewarded", boolO);
                                        }
                                        a(mapM);
                                        throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                                    }
                                    a(x0Var.o());
                                    f5Var3 = this.f;
                                    if (f5Var3 != null) {
                                        String str111 = this.d;
                                        wh.p.f(str111, "TAG");
                                        ((g5) f5Var3).a(str111, "==== CHECKPOINT REACHED - PARSING COMPLETE ====");
                                    }
                                    f5Var4 = this.f;
                                    if (f5Var4 != null) {
                                        ((g5) f5Var4).b();
                                    }
                                } else {
                                    a(x0Var.o());
                                }
                                return x0Var;
                            }
                            try {
                                if (jSONObject.optJSONArray("adSets") != null) {
                                    zOptBoolean = jSONObject.getJSONArray("adSets").getJSONObject(0).optBoolean("logEnabled", false);
                                    f5Var10 = this.f;
                                    if (f5Var10 != null) {
                                        String str112 = this.d;
                                        wh.p.f(str112, "TAG");
                                        ((g5) f5Var10).a(str112, "server side logger lever - " + zOptBoolean);
                                    }
                                    f5Var11 = this.f;
                                    if (f5Var11 != null) {
                                        ((g5) f5Var11).a(zOptBoolean);
                                    }
                                }
                            } catch (JSONException e8) {
                                f5 f5Var310 = this.f;
                                if (f5Var310 != null) {
                                    String str113 = this.d;
                                    wh.p.f(str113, "TAG");
                                    ((g5) f5Var310).a(str113, "error while setting server-side logging lever", e8);
                                }
                                f5 f5Var311 = this.f;
                                if (f5Var311 != null) {
                                    ((g5) f5Var311).a(false);
                                }
                            }
                            x0Var = null;
                            try {
                                f5Var6 = this.f;
                                if (f5Var6 != null) {
                                    String str114 = this.d;
                                    wh.p.f(str114, "TAG");
                                    ((g5) f5Var6).c(str114, "parseAdResponse called");
                                }
                                jSONArray = jSONObject.getJSONArray("adSets");
                                string = jSONObject.getString("requestId");
                                try {
                                    if (jSONArray.length() != 0) {
                                        f5Var8 = this.f;
                                        if (f5Var8 != null) {
                                            String str115 = this.d;
                                            wh.p.f(str115, "TAG");
                                            ((g5) f5Var8).a(str115, "parseAdResponse responses available");
                                        }
                                        if (this.c.b() != null) {
                                            w0 w0Var2 = x0.Companion;
                                            JSONObject jSONObject4 = jSONArray.getJSONObject(0);
                                            wh.p.f(jSONObject4, "getJSONObject(...)");
                                            long jL2 = this.c.l();
                                            String strB3 = this.c.b();
                                            wh.p.d(string);
                                            f5 f5Var41 = this.f;
                                            w0Var2.getClass();
                                            x0VarA = w0.a(jSONObject4, jL2, strB3, string, f5Var41);
                                        } else {
                                            x0VarA = null;
                                        }
                                        if (x0VarA == null) {
                                            f5Var9 = this.f;
                                            if (f5Var9 != null) {
                                                String str116 = this.d;
                                                wh.p.f(str116, "TAG");
                                                ((g5) f5Var9).b(str116, "adSet is null");
                                            }
                                            a(kotlin.collections.a.m(new Pair[]{ih.i.a(str, (short) 2114)}));
                                            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                                        }
                                        x0Var = x0VarA;
                                        r4 = str;
                                        if (x0Var == null) {
                                            f5Var5 = this.f;
                                            if (f5Var5 != null) {
                                                String str117 = this.d;
                                                wh.p.f(str117, "TAG");
                                                ((g5) f5Var5).b(str117, "Could not parse ad response:" + jSONObject);
                                            }
                                            a(kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2115)}));
                                            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                                        }
                                        if (x0Var.m()) {
                                            if (x0Var.p() == null) {
                                                mapM = kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2116)});
                                                boolO = x0Var.o();
                                                if (boolO != null) {
                                                    mapM.put("isRewarded", boolO);
                                                }
                                                a(mapM);
                                                throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                                            }
                                            a(x0Var.o());
                                            f5Var3 = this.f;
                                            if (f5Var3 != null) {
                                                String str118 = this.d;
                                                wh.p.f(str118, "TAG");
                                                ((g5) f5Var3).a(str118, "==== CHECKPOINT REACHED - PARSING COMPLETE ====");
                                            }
                                            f5Var4 = this.f;
                                            if (f5Var4 != null) {
                                                ((g5) f5Var4).b();
                                            }
                                        } else {
                                            a(x0Var.o());
                                        }
                                        return x0Var;
                                    }
                                    f5Var7 = this.f;
                                    if (f5Var7 != null) {
                                        String str119 = this.d;
                                        wh.p.f(str119, "TAG");
                                        ((g5) f5Var7).b(str119, "Ad response received but no ad available:" + jSONObject);
                                    }
                                    mapM2 = kotlin.collections.a.m(new Pair[]{ih.i.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e)), ih.i.a(obj, E3.q()), ih.i.a("plId", Long.valueOf(this.c.l()))});
                                    strM = this.c.m();
                                    if (strM != null) {
                                        mapM2.put("plType", strM);
                                    }
                                    strB = this.c.b();
                                    if (strB != null) {
                                        mapM2.put(obj2, strB);
                                    }
                                    this.b.b("ServerNoFill", mapM2);
                                    throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), (short) 0);
                                } catch (JSONException e9) {
                                    e2 = e9;
                                    f5Var2 = this.f;
                                    r4 = jSONArray;
                                    if (f5Var2 != null) {
                                        String str120 = this.d;
                                        wh.p.f(str120, "TAG");
                                        ((g5) f5Var2).a(str120, "Error while parsing ad response.", e2);
                                        r4 = jSONArray;
                                    }
                                }
                            } catch (JSONException e10) {
                                e2 = e10;
                                jSONArray = str;
                            }
                        }
                        if (jSONObject.optJSONArray("adSets") != null) {
                            zOptBoolean = jSONObject.getJSONArray("adSets").getJSONObject(0).optBoolean("logEnabled", false);
                            f5Var10 = this.f;
                            if (f5Var10 != null) {
                                String str1110 = this.d;
                                wh.p.f(str1110, "TAG");
                                ((g5) f5Var10).a(str1110, "server side logger lever - " + zOptBoolean);
                            }
                            f5Var11 = this.f;
                            if (f5Var11 != null) {
                                ((g5) f5Var11).a(zOptBoolean);
                            }
                        }
                    } catch (JSONException e11) {
                        f5 f5Var312 = this.f;
                        if (f5Var312 != null) {
                            String str1111 = this.d;
                            wh.p.f(str1111, "TAG");
                            ((g5) f5Var312).a(str1111, "error while setting server-side logging lever", e11);
                        }
                        f5 f5Var313 = this.f;
                        if (f5Var313 != null) {
                            ((g5) f5Var313).a(false);
                        }
                    }
                    if (jSONArray.length() != 0) {
                        f5Var8 = this.f;
                        if (f5Var8 != null) {
                            String str1112 = this.d;
                            wh.p.f(str1112, "TAG");
                            ((g5) f5Var8).a(str1112, "parseAdResponse responses available");
                        }
                        if (this.c.b() != null) {
                            w0 w0Var3 = x0.Companion;
                            JSONObject jSONObject5 = jSONArray.getJSONObject(0);
                            wh.p.f(jSONObject5, "getJSONObject(...)");
                            long jL3 = this.c.l();
                            String strB4 = this.c.b();
                            wh.p.d(string);
                            f5 f5Var42 = this.f;
                            w0Var3.getClass();
                            x0VarA = w0.a(jSONObject5, jL3, strB4, string, f5Var42);
                        } else {
                            x0VarA = null;
                        }
                        if (x0VarA == null) {
                            f5Var9 = this.f;
                            if (f5Var9 != null) {
                                String str1113 = this.d;
                                wh.p.f(str1113, "TAG");
                                ((g5) f5Var9).b(str1113, "adSet is null");
                            }
                            a(kotlin.collections.a.m(new Pair[]{ih.i.a(str, (short) 2114)}));
                            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                        }
                        x0Var = x0VarA;
                        r4 = str;
                        if (x0Var == null) {
                            f5Var5 = this.f;
                            if (f5Var5 != null) {
                                String str1114 = this.d;
                                wh.p.f(str1114, "TAG");
                                ((g5) f5Var5).b(str1114, "Could not parse ad response:" + jSONObject);
                            }
                            a(kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2115)}));
                            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                        }
                        if (x0Var.m()) {
                            if (x0Var.p() == null) {
                                mapM = kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2116)});
                                boolO = x0Var.o();
                                if (boolO != null) {
                                    mapM.put("isRewarded", boolO);
                                }
                                a(mapM);
                                throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                            }
                            a(x0Var.o());
                            f5Var3 = this.f;
                            if (f5Var3 != null) {
                                String str1115 = this.d;
                                wh.p.f(str1115, "TAG");
                                ((g5) f5Var3).a(str1115, "==== CHECKPOINT REACHED - PARSING COMPLETE ====");
                            }
                            f5Var4 = this.f;
                            if (f5Var4 != null) {
                                ((g5) f5Var4).b();
                            }
                        } else {
                            a(x0Var.o());
                        }
                        return x0Var;
                    }
                    f5Var7 = this.f;
                    if (f5Var7 != null) {
                        String str1116 = this.d;
                        wh.p.f(str1116, "TAG");
                        ((g5) f5Var7).b(str1116, "Ad response received but no ad available:" + jSONObject);
                    }
                    mapM2 = kotlin.collections.a.m(new Pair[]{ih.i.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e)), ih.i.a(obj, E3.q()), ih.i.a("plId", Long.valueOf(this.c.l()))});
                    strM = this.c.m();
                    if (strM != null) {
                        mapM2.put("plType", strM);
                    }
                    strB = this.c.b();
                    if (strB != null) {
                        mapM2.put(obj2, strB);
                    }
                    this.b.b("ServerNoFill", mapM2);
                    throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), (short) 0);
                } catch (JSONException e12) {
                    e2 = e12;
                    f5Var2 = this.f;
                    r4 = jSONArray;
                    if (f5Var2 != null) {
                        String str121 = this.d;
                        wh.p.f(str121, "TAG");
                        ((g5) f5Var2).a(str121, "Error while parsing ad response.", e2);
                        r4 = jSONArray;
                    }
                }
                f5Var6 = this.f;
                if (f5Var6 != null) {
                    String str1117 = this.d;
                    wh.p.f(str1117, "TAG");
                    ((g5) f5Var6).c(str1117, "parseAdResponse called");
                }
                jSONArray = jSONObject.getJSONArray("adSets");
                string = jSONObject.getString("requestId");
            } catch (JSONException e13) {
                e2 = e13;
                jSONArray = str;
            }
            str = "errorCode";
        } catch (JSONException e14) {
            e = e14;
            obj = "networkType";
            obj2 = "adType";
        }
        x0Var = null;
        f5Var2 = this.f;
        r4 = jSONArray;
        if (f5Var2 != null) {
            String str122 = this.d;
            wh.p.f(str122, "TAG");
            ((g5) f5Var2).a(str122, "Error while parsing ad response.", e2);
            r4 = jSONArray;
        }
        if (x0Var == null) {
            f5Var5 = this.f;
            if (f5Var5 != null) {
                String str1118 = this.d;
                wh.p.f(str1118, "TAG");
                ((g5) f5Var5).b(str1118, "Could not parse ad response:" + jSONObject);
            }
            a(kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2115)}));
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        }
        if (x0Var.m()) {
            if (x0Var.p() == null) {
                mapM = kotlin.collections.a.m(new Pair[]{ih.i.a(r4, (short) 2116)});
                boolO = x0Var.o();
                if (boolO != null) {
                    mapM.put("isRewarded", boolO);
                }
                a(mapM);
                throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
            }
            a(x0Var.o());
            f5Var3 = this.f;
            if (f5Var3 != null) {
                String str1119 = this.d;
                wh.p.f(str1119, "TAG");
                ((g5) f5Var3).a(str1119, "==== CHECKPOINT REACHED - PARSING COMPLETE ====");
            }
            f5Var4 = this.f;
            if (f5Var4 != null) {
                ((g5) f5Var4).b();
            }
        } else {
            a(x0Var.o());
        }
        return x0Var;
    }

    public final void a(Boolean bool) {
        Map mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e)), ih.i.a("networkType", E3.q()), ih.i.a("plId", Long.valueOf(this.c.l()))});
        String strM = this.c.m();
        if (strM != null) {
            mapM.put("plType", strM);
        }
        if (bool != null) {
            mapM.put("isRewarded", bool);
        }
        String strB = this.c.b();
        if (strB != null) {
            mapM.put("adType", strB);
        }
        this.b.b("ServerFill", mapM);
    }

    public final void a(Map map) {
        wh.p.g(map, "payload");
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e));
        String strB = this.c.b();
        if (strB != null) {
            map.put("adType", strB);
        }
        map.put("networkType", E3.q());
        map.put("plId", Long.valueOf(this.c.l()));
        String strM = this.c.m();
        if (strM != null) {
            map.put("plType", strM);
        }
        this.b.b("ServerError", map);
    }
}
