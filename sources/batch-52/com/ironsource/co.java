package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class co implements cq {
    private final String a;

    public static final class a {
        public static final a a = new a();
        public static final String b = "IronSource";

        private a() {
        }
    }

    public co(String str) {
        wh.p.g(str, "networkInstanceId");
        this.a = str;
    }

    @Override // com.ironsource.cq
    public String value() {
        if (this.a.length() == 0) {
            return "";
        }
        if (wh.p.b(this.a, "0") || wh.p.b(this.a, a.b)) {
            return a.b;
        }
        return "IronSource_" + this.a;
    }
}
