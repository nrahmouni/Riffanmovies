package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class uu {
    private String a;

    public uu() {
        this(null, 1, null);
    }

    public uu(String str) {
        this.a = str;
    }

    public /* synthetic */ uu(String str, int i, wh.i iVar) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ uu a(uu uuVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uuVar.a;
        }
        return uuVar.a(str);
    }

    public final uu a(String str) {
        return new uu(str);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.a;
    }

    public final void b(String str) {
        this.a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uu) && wh.p.b(this.a, ((uu) obj).a);
    }

    public int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "TestSuiteSettings(controllerUrl=" + this.a + ')';
    }
}
