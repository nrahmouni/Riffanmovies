package com.yk.e;

import aj.l;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: ThirdPartySDK.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class IL1Iii implements Runnable {
    public final /* synthetic */ PAGSdk.PAGInitCallback I1I;
    public final /* synthetic */ String IL1Iii;
    public final /* synthetic */ Context ILil;

    /* JADX INFO: renamed from: com.yk.e.IL1Iii$IL1Iii, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ThirdPartySDK.java */
    public class C0000IL1Iii implements PAGSdk.PAGInitCallback {
        public C0000IL1Iii() {
        }

        public final void fail(int i, String str) {
            AdLog.e("pangle init fail: " + i + ", " + str);
            PAGSdk.PAGInitCallback pAGInitCallback = IL1Iii.this.I1I;
            if (pAGInitCallback != null) {
                pAGInitCallback.fail(i, str);
            }
        }

        public final void success() {
            AdLog.i("pangle init success");
            PAGSdk.PAGInitCallback pAGInitCallback = IL1Iii.this.I1I;
            if (pAGInitCallback != null) {
                pAGInitCallback.success();
            }
        }
    }

    public IL1Iii(Context context, PAGSdk.PAGInitCallback pAGInitCallback, String str) {
        this.IL1Iii = str;
        this.ILil = context;
        this.I1I = pAGInitCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PAGSdk.init(this.ILil, new PAGConfig.Builder().appId(this.IL1Iii).appIcon(l.d(this.ILil)).debugLog(Constant.debugFlag).build(), new C0000IL1Iii());
    }
}
