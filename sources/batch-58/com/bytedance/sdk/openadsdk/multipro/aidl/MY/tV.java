package com.bytedance.sdk.openadsdk.multipro.aidl.MY;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class tV extends IRewardAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.IlO.Cc.IlO IlO;

    public void onDestroy() throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO() {
        this.IlO = null;
    }

    public void onAdClose() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV.3
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.IlO != null) {
                    tV.this.IlO.MY();
                }
                tV.this.IlO();
            }
        });
    }

    public void onAdShow() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV.1
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.IlO != null) {
                    tV.this.IlO.IlO();
                }
            }
        });
    }

    public void onAdVideoBarClick() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV.2
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.IlO != null) {
                    tV.this.IlO.onAdClicked();
                }
            }
        });
    }

    public void onRewardVerify(final boolean z, final int i, final String str, final int i2, final String str2) throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV.4
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.IlO != null) {
                    tV.this.IlO.IlO(z, i, str, i2, str2);
                }
            }
        });
    }

    public tV(com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO) {
        this.IlO = ilO;
    }
}
