package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pr implements ai, ai.a {
    private or a;
    private boolean b;

    public hl a() {
        or orVar = this.a;
        if (orVar != null) {
            return new hl(orVar);
        }
        return null;
    }

    public void a(or orVar) {
        wh.p.g(orVar, "sdkConfig");
        this.a = orVar;
    }

    public xj b() {
        or orVar = this.a;
        if (orVar != null) {
            return new xj(orVar);
        }
        return null;
    }

    public boolean c() {
        return this.b;
    }

    public void d() {
        this.b = true;
    }
}
