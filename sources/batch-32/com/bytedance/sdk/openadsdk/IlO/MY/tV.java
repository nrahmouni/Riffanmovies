package com.bytedance.sdk.openadsdk.IlO.MY;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class tV implements PAGNativeAdData {
    private final IlO IlO;

    public View getAdChoicesView() {
        IlO ilO = this.IlO;
        if (ilO != null) {
            return ilO.EV();
        }
        return null;
    }

    public View getAdLogoView() {
        IlO ilO = this.IlO;
        if (ilO != null) {
            return ilO.NV();
        }
        return null;
    }

    public String getButtonText() {
        IlO ilO = this.IlO;
        if (ilO != null) {
            return ilO.vCE();
        }
        return null;
    }

    public String getDescription() {
        IlO ilO = this.IlO;
        if (ilO != null) {
            return ilO.Cc();
        }
        return null;
    }

    public PAGImageItem getIcon() {
        IlO ilO = this.IlO;
        if (ilO != null) {
            return ilO.EO();
        }
        return null;
    }

    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        return oeT.Cc(this.IlO.IlO) ? PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    public PAGMediaView getMediaView() {
        IlO ilO = this.IlO;
        if (ilO != null) {
            return ilO.Bc();
        }
        return null;
    }

    public String getTitle() {
        IlO ilO = this.IlO;
        if (ilO != null) {
            return ilO.tV();
        }
        return null;
    }

    public tV(IlO ilO) {
        this.IlO = ilO;
    }
}
