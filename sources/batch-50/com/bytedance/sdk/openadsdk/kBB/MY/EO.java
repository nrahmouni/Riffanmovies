package com.bytedance.sdk.openadsdk.kBB.MY;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.facebook.ads.AdError;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO extends MY {
    private int tV;

    @Override // com.bytedance.sdk.openadsdk.kBB.MY.MY
    public void MY(int i) {
    }

    public EO(Integer num, View view, oeT oet, Cc.IlO ilO) {
        super(num, view, oet, AdError.NETWORK_ERROR_CODE, ilO);
        this.tV = -1;
        MY(view);
    }

    private void MY(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.tV = width * height >= 242500 ? 1 : 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.kBB.MY.MY
    public boolean EO() {
        WeakReference<View> weakReference = this.IlO;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.IlO.get();
        if (this.tV == -1) {
            MY(view);
        }
        return vCE.IlO(view, this.tV == 1, this.MY.fHv());
    }

    @Override // com.bytedance.sdk.openadsdk.kBB.MY.MY
    public int vCE() {
        oeT oet = this.MY;
        if (oet != null && oet.WIv() && this.MY.OyN() == 1) {
            return AdError.NETWORK_ERROR_CODE;
        }
        return 100;
    }

    @Override // com.bytedance.sdk.openadsdk.kBB.MY.MY
    public void tV() {
        super.tV();
    }
}
