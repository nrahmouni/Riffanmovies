package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ub {
    public final String a;
    public final Class b;

    public final ub a(String str, Class<?> cls) {
        wh.p.g(str, "fieldName");
        wh.p.g(cls, "originClass");
        return new ub(str, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub)) {
            return false;
        }
        ub ubVar = (ub) obj;
        return wh.p.b(this.a, ubVar.a) && wh.p.b(this.b, ubVar.b);
    }

    public ub(String str, Class<?> cls) {
        wh.p.g(str, "fieldName");
        wh.p.g(cls, "originClass");
        this.a = str;
        this.b = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ub a(ub ubVar, String str, Class cls, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ubVar.a;
        }
        if ((i & 2) != 0) {
            cls = ubVar.b;
        }
        return ubVar.a(str, cls);
    }

    public int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        return "RuleKey(fieldName=" + this.a + ", originClass=" + this.b + ')';
    }
}
