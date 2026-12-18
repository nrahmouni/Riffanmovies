package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Cc implements com.bytedance.sdk.openadsdk.IlO.tV.MY {
    private final PAGAppOpenAdInteractionListener IlO;
    private final AtomicBoolean MY = new AtomicBoolean(false);

    public void EO() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (this.MY.getAndSet(true) || (pAGAppOpenAdInteractionListener = this.IlO) == null) {
            return;
        }
        pAGAppOpenAdInteractionListener.onAdDismissed();
    }

    public void IlO() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.IlO;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdShowed();
        }
    }

    public void MY() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (this.MY.getAndSet(true) || (pAGAppOpenAdInteractionListener = this.IlO) == null) {
            return;
        }
        pAGAppOpenAdInteractionListener.onAdDismissed();
    }

    public void onAdClicked() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.IlO;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdClicked();
        }
    }

    public Cc(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.IlO = pAGAppOpenAdInteractionListener;
    }
}
