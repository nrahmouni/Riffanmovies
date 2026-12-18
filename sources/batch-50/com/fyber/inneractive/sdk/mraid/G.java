package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class G extends y {
    public final boolean a;

    @Override // com.fyber.inneractive.sdk.mraid.y
    public final String a() {
        return "viewable: ".concat(this.a ? InneractiveMediationDefs.SHOW_HOUSE_AD_YES : "false");
    }

    public G(boolean z) {
        this.a = z;
    }
}
