package com.inmobi.media;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x6 implements GoogleApiClient.ConnectionCallbacks {
    public final void onConnectionSuspended(int i) {
        y6.f = false;
        wh.p.f(y6.e, "access$getTAG$p(...)");
    }

    public final void onConnected(Bundle bundle) {
        wh.p.f(y6.e, "access$getTAG$p(...)");
        y6.f = true;
    }
}
