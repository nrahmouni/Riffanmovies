package com.ironsource.sdk.controller;

import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.ih;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface m {

    public static final class a implements m {
        private final String a;
        private final String b;
        private final String c;
        private final String d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            this(str, null, null, null, 14, null);
            wh.p.g(str, "funToCall");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            this(str, str2, null, null, 12, null);
            wh.p.g(str, "funToCall");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            this(str, str2, str3, null, 8, null);
            wh.p.g(str, "funToCall");
        }

        public a(String str, String str2, String str3, String str4) {
            wh.p.g(str, "funToCall");
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }

        public /* synthetic */ a(String str, String str2, String str3, String str4, int i, wh.i iVar) {
            this(str, (i & 2) != 0 ? RootConfig.DEFAULT_URL : str2, (i & 4) != 0 ? RootConfig.DEFAULT_URL : str3, (i & 8) != 0 ? RootConfig.DEFAULT_URL : str4);
        }

        @Override // com.ironsource.sdk.controller.m
        public String a() {
            StringBuilder sb = new StringBuilder();
            sb.append("SSA_CORE.SDKController.runFunction('" + this.a);
            String str = this.b;
            if (!(str == null || str.length() == 0)) {
                sb.append("?parameters=" + this.b);
            }
            String str2 = this.c;
            if (!(str2 == null || str2.length() == 0)) {
                sb.append("','" + this.c);
            }
            String str3 = this.d;
            if (!(str3 == null || str3.length() == 0)) {
                sb.append("','" + this.d);
            }
            sb.append("');");
            String string = sb.toString();
            wh.p.f(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
    }

    public static final class b implements m {
        private int a;
        private String b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(m mVar, int i) {
            this(mVar.a(), i);
            wh.p.g(mVar, "jsMethod");
        }

        public b(String str, int i) {
            wh.p.g(str, "script");
            this.b = str;
            this.a = i;
        }

        @Override // com.ironsource.sdk.controller.m
        public String a() {
            String str = "try{" + this.b + "}catch(e){" + ((this.a != ih.d.b.a() && (this.a < ih.d.c.a() || this.a > ih.d.e.a())) ? "empty" : "console.log(\"JS exception: \" + JSON.stringify(e));") + "}";
            wh.p.f(str, "StringBuilder()\n        …}\")\n          .toString()");
            return str;
        }
    }

    String a();
}
