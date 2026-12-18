package com.ironsource.mediationsdk.demandOnly;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface p {

    public static class a implements p {
        private final String a;

        public a(String str) {
            wh.p.g(str, "plumbus");
            this.a = str;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.p
        public String value() {
            return this.a;
        }
    }

    public static final class b extends a {
        public b() {
            super("");
        }
    }

    String value();
}
