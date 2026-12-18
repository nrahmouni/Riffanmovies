package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.lb;
import com.ironsource.pm;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface o extends lb<String> {

    public static final class a implements o {
        private final String a;

        public a(String str) {
            wh.p.g(str, "rowAdm");
            this.a = str;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.o
        public <T> T a(pm<String, T> pmVar) {
            wh.p.g(pmVar, "mapper");
            return (T) pmVar.a(this.a);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public String a() {
            return this.a;
        }
    }

    <T> T a(pm<String, T> pmVar);
}
