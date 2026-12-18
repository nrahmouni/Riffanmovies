package com.yk.e;

import com.yk.e.inf.IComCallback;
import com.yk.e.util.AdLog;
import sg.bigo.ads.BigoAdSdk;

/* JADX INFO: renamed from: com.yk.e.l丨Li1LL, reason: invalid class name */
/* JADX INFO: compiled from: ThirdPartySDK.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class lLi1LL implements BigoAdSdk.InitListener {
    public final /* synthetic */ IComCallback IL1Iii;

    public lLi1LL(IComCallback iComCallback) {
        this.IL1Iii = iComCallback;
    }

    public final void onInitialized() {
        AdLog.i("Bigo initialized");
        ILil.I丨L = true;
        IComCallback iComCallback = this.IL1Iii;
        if (iComCallback != null) {
            iComCallback.onSuccess();
        }
    }
}
