package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface ue {

    public static final class a implements ue {
        private final we a;

        public a(we weVar) {
            wh.p.g(weVar, "strategy");
            this.a = weVar;
        }

        @Override // com.ironsource.ue
        public String a() {
            return "WebView is unavailable";
        }

        @Override // com.ironsource.ue
        public we b() {
            return this.a;
        }

        public final we c() {
            return this.a;
        }
    }

    String a();

    we b();
}
