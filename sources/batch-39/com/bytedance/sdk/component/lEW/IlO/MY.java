package com.bytedance.sdk.component.lEW.IlO;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.vSq;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY extends vSq implements EO {
    private final HandlerThread MY;

    public void IlO() {
        removeCallbacksAndMessages(null);
        WeakReference<vSq.IlO> weakReference = this.IlO;
        if (weakReference != null) {
            weakReference.clear();
            this.IlO = null;
        }
    }

    public void MY() {
        HandlerThread handlerThread = this.MY;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public MY(HandlerThread handlerThread, vSq.IlO ilO) {
        super(handlerThread.getLooper(), ilO);
        this.MY = handlerThread;
    }

    public void IlO(vSq.IlO ilO) {
        this.IlO = new WeakReference<>(ilO);
    }
}
