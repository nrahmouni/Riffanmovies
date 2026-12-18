package com.inmobi.media;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class rc {
    public final S0 a;
    public final String b;
    public final String c;
    public final String d;
    public String e;

    public rc(S0 s0, String str, String str2, String str3) {
        wh.p.g(str3, "markupType");
        this.a = s0;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final LinkedHashMap a() {
        String strM;
        String strQ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        S0 s0 = this.a;
        if (s0 != null && (strQ = s0.a.q()) != null) {
            linkedHashMap.put("adType", strQ);
        }
        S0 s1 = this.a;
        if (s1 != null) {
            linkedHashMap.put("plId", Long.valueOf(s1.a.I().l()));
        }
        S0 s2 = this.a;
        if (s2 != null && (strM = s2.a.I().m()) != null) {
            linkedHashMap.put("plType", strM);
        }
        S0 s3 = this.a;
        String str = null;
        if (s3 != null) {
            x0 x0VarY = s3.a.y();
            Boolean boolO = x0VarY != null ? x0VarY.o() : null;
            if (boolO != null) {
                linkedHashMap.put("isRewarded", boolO);
            }
        }
        String str2 = this.c;
        if (str2 != null) {
            linkedHashMap.put("creativeId", str2);
        }
        String str3 = this.b;
        if (str3 != null) {
            linkedHashMap.put("creativeType", str3);
        }
        linkedHashMap.put("markupType", this.d);
        String str4 = this.e;
        if (str4 != null) {
            str = str4;
        } else {
            wh.p.y("triggerSource");
        }
        linkedHashMap.put("trigger", str);
        S0 s4 = this.a;
        if (s4 != null && s4.a().length() > 0) {
            linkedHashMap.put("metadataBlob", this.a.a());
        }
        return linkedHashMap;
    }

    public final void b() {
        sc scVar;
        AtomicBoolean atomicBoolean;
        S0 s0 = this.a;
        if (s0 == null || (scVar = s0.b) == null || (atomicBoolean = scVar.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", E3.q());
            a().put("errorCode", (short) 2180);
            LinkedHashMap linkedHashMapA = a();
            ic icVar = ic.a;
            ic.b("AdImpressionSuccessful", linkedHashMapA, mc.SDK);
        }
    }

    public final void c() {
        sc scVar;
        AtomicBoolean atomicBoolean;
        S0 s0 = this.a;
        if (s0 == null || (scVar = s0.b) == null || (atomicBoolean = scVar.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", E3.q());
            a().put("errorCode", (short) 2177);
            LinkedHashMap linkedHashMapA = a();
            ic icVar = ic.a;
            ic.b("AdImpressionSuccessful", linkedHashMapA, mc.SDK);
        }
    }

    public final void d() {
        sc scVar;
        AtomicBoolean atomicBoolean;
        S0 s0 = this.a;
        if (s0 == null || (scVar = s0.b) == null || (atomicBoolean = scVar.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", E3.q());
            a().put("errorCode", (short) 0);
            LinkedHashMap linkedHashMapA = a();
            ic icVar = ic.a;
            ic.b("AdImpressionSuccessful", linkedHashMapA, mc.SDK);
        }
    }
}
