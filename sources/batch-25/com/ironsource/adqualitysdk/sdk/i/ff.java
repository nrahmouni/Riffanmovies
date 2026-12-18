package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ff<T> extends ee {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private T f806;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            T t = this.f806;
            T t2 = ((ff) obj).f806;
            if (t != null) {
                return t.equals(t2);
            }
            if (t2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t = this.f806;
        if (t != null) {
            return t.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f806);
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        return new du(this.f806);
    }

    public ff(T t, dm dmVar) {
        super(dmVar);
        this.f806 = t;
    }
}
