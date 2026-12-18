package com.fyber.inneractive.sdk.config.global;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f implements d {
    public final String a;
    public final boolean b;

    @Override // com.fyber.inneractive.sdk.config.global.d
    public final boolean a(e eVar) {
        String str = this.a;
        if (str != null) {
            return str.equalsIgnoreCase("android") ? !this.b : this.b;
        }
        return false;
    }

    public final String toString() {
        return "os - " + this.a + " include: " + this.b;
    }

    public f(boolean z, String str) {
        this.a = str;
        this.b = z;
    }
}
