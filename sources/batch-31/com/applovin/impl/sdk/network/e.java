package com.applovin.impl.sdk.network;

import com.applovin.impl.i4;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends com.applovin.impl.sdk.network.a {
    private String s;
    private boolean t;

    public static class a extends com.applovin.impl.sdk.network.a.a {
        private String r;
        private boolean s;

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public a a(String str) {
            ((com.applovin.impl.sdk.network.a.a) this).c = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public a b(int i) {
            ((com.applovin.impl.sdk.network.a.a) this).j = i;
            return this;
        }

        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public a b(String str) {
            ((com.applovin.impl.sdk.network.a.a) this).b = str;
            return this;
        }

        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public a c(String str) {
            ((com.applovin.impl.sdk.network.a.a) this).a = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public a b(Map map) {
            ((com.applovin.impl.sdk.network.a.a) this).d = map;
            return this;
        }

        public a e(String str) {
            this.r = str;
            return this;
        }

        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public a c(int i) {
            ((com.applovin.impl.sdk.network.a.a) this).i = i;
            return this;
        }

        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public a a(boolean z) {
            ((com.applovin.impl.sdk.network.a.a) this).n = z;
            return this;
        }

        public a h(boolean z) {
            this.s = z;
            return this;
        }

        /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
        public a b(boolean z) {
            ((com.applovin.impl.sdk.network.a.a) this).p = z;
            return this;
        }

        public a(k kVar) {
            super(kVar);
            ((com.applovin.impl.sdk.network.a.a) this).h = ((Integer) kVar.a(l4.B2)).intValue();
            ((com.applovin.impl.sdk.network.a.a) this).i = ((Integer) kVar.a(l4.A2)).intValue();
            ((com.applovin.impl.sdk.network.a.a) this).j = ((Integer) kVar.a(l4.K2)).intValue();
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public a a(Map map) {
            ((com.applovin.impl.sdk.network.a.a) this).e = map;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public a a(int i) {
            ((com.applovin.impl.sdk.network.a.a) this).h = i;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public a a(JSONObject jSONObject) {
            ((com.applovin.impl.sdk.network.a.a) this).f = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public a a(Object obj) {
            ((com.applovin.impl.sdk.network.a.a) this).g = obj;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public a a(i4.a aVar) {
            ((com.applovin.impl.sdk.network.a.a) this).q = aVar;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public e a() {
            return new e(this);
        }
    }

    public static a b(k kVar) {
        return new a(kVar);
    }

    public String s() {
        return this.s;
    }

    public boolean t() {
        return this.s != null;
    }

    public boolean u() {
        return this.t;
    }

    public e(a aVar) {
        super(aVar);
        this.s = aVar.r;
        this.t = aVar.s;
    }
}
