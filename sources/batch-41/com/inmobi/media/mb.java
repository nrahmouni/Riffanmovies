package com.inmobi.media;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class mb {
    public final String a;
    public final jb b;
    public final HashMap c;
    public final HashMap d;
    public final String e;
    public final kb f;
    public final boolean g;
    public final lb h;
    public final int i;
    public final int j;
    public final boolean k;
    public k9 l;
    public int m;

    public final String toString() {
        return "URL:" + j9.a(this.a, this.d) + " | TAG:null | METHOD:" + this.b + " | PAYLOAD:" + this.e + " | HEADERS:" + this.c + " | RETRY_POLICY:" + this.h;
    }

    public mb(ib ibVar) {
        boolean zBooleanValue;
        int iIntValue;
        boolean zBooleanValue2;
        wh.p.f(mb.class.getSimpleName(), "getSimpleName(...)");
        this.a = ibVar.a;
        this.b = ibVar.b;
        this.c = ibVar.c;
        this.d = ibVar.d;
        String str = ibVar.e;
        this.e = str == null ? "" : str;
        this.f = kb.LOW;
        Boolean bool = ibVar.f;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.g = zBooleanValue;
        this.h = ibVar.g;
        Integer num = ibVar.h;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 60000;
        }
        this.i = iIntValue;
        Integer num2 = ibVar.i;
        this.j = num2 != null ? num2.intValue() : 60000;
        Boolean bool2 = ibVar.j;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        this.k = zBooleanValue2;
    }
}
