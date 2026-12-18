package com.bytedance.sdk.openadsdk.multipro.aidl.MY;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO extends IAppOpenAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.IlO.tV.MY IlO;

    private void IlO() {
        this.IlO = null;
    }

    public void onAdClicked() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.IlO.2
            @Override // java.lang.Runnable
            public void run() {
                if (IlO.this.IlO != null) {
                    IlO.this.IlO.onAdClicked();
                }
            }
        });
    }

    public void onAdShow() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                if (IlO.this.IlO != null) {
                    IlO.this.IlO.IlO();
                }
            }
        });
    }

    public void onAdSkip() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                if (IlO.this.IlO != null) {
                    IlO.this.IlO.MY();
                }
            }
        });
    }

    public void onAdTimeOver() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.IlO.4
            @Override // java.lang.Runnable
            public void run() {
                if (IlO.this.IlO != null) {
                    IlO.this.IlO.EO();
                }
            }
        });
    }

    public IlO(com.bytedance.sdk.openadsdk.IlO.tV.MY my) {
        this.IlO = my;
    }

    public void onDestroy() throws RemoteException {
        IlO();
    }
}
