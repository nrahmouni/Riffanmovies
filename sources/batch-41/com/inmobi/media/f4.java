package com.inmobi.media;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f4 {
    public final ArrayList a;
    public final String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4)) {
            return false;
        }
        f4 f4Var = (f4) obj;
        return wh.p.b(this.a, f4Var.a) && wh.p.b(this.b, f4Var.b);
    }

    public f4(ArrayList arrayList, String str) {
        wh.p.g(arrayList, "eventIDs");
        wh.p.g(str, "payload");
        this.a = arrayList;
        this.b = str;
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "EventPayload(eventIDs=" + this.a + ", payload=" + this.b + ", shouldFlushOnFailure=false)";
    }
}
