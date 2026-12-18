package com.yk.e;

import com.inmobi.sdk.SdkInitializationListener;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.AdLog;

/* JADX INFO: renamed from: com.yk.e.iI丨LLL1, reason: invalid class name */
/* JADX INFO: compiled from: ThirdPartySDK.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class iILLL1 implements SdkInitializationListener {
    public final /* synthetic */ IComCallback IL1Iii;

    public iILLL1(IComCallback iComCallback) {
        this.IL1Iii = iComCallback;
    }

    public final void onInitializationComplete(Error error) {
        if (error == null) {
            AdLog.i("InMobi Init Successful");
            IComCallback iComCallback = this.IL1Iii;
            if (iComCallback != null) {
                iComCallback.onSuccess();
                return;
            }
            return;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("InMobi Init failed -");
        sbIL1Iii.append(error.getMessage());
        AdLog.d(sbIL1Iii.toString());
        IComCallback iComCallback2 = this.IL1Iii;
        if (iComCallback2 != null) {
            iComCallback2.onFailed(-1, error.getMessage());
        }
    }
}
