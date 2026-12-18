package com.fyber.inneractive.sdk.mraid;

import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class B extends y {
    public final com.fyber.inneractive.sdk.web.C a;

    @Override // com.fyber.inneractive.sdk.mraid.y
    public final String a() {
        return "placementType: '" + this.a.toString().toLowerCase(Locale.US) + "'";
    }

    public B(com.fyber.inneractive.sdk.web.C c) {
        this.a = c;
    }
}
