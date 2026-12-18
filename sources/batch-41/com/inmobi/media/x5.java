package com.inmobi.media;

import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class x5 extends S1 {
    public final String e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(String str, String str2, String str3, String str4) {
        super(str3, str4);
        wh.p.g(str, "eventId");
        wh.p.g(str2, "componentType");
        wh.p.g(str3, "eventType");
        this.e = str;
        this.f = str2;
    }

    public final String toString() {
        return ((S1) this).a + '@' + this.f + ' ';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public x5(String str, String str2, String str3) {
        String string = UUID.randomUUID().toString();
        wh.p.f(string, "toString(...)");
        this(string, str, str2, str3);
    }
}
