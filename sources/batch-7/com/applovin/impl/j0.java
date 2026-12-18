package com.applovin.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class j0 extends w4 {
    private final String g;
    private final com.applovin.impl.sdk.network.a h;

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z) {
            super(aVar, kVar, z);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, JSONObject jSONObject, int i) {
            ((w4) this).a.u().a(j0.this.g, j0.this.h.f(), i, jSONObject, null, true);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            ((w4) this).a.u().a(j0.this.g, j0.this.h.f(), i, jSONObject, str2, false);
        }
    }

    public j0(String str, com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
        super("CommunicatorRequestTask", kVar, str);
        this.g = str;
        this.h = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((w4) this).a.q0().a(new a(this.h, ((w4) this).a, d()));
    }
}
