package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import io.bidmachine.AdListener;
import io.bidmachine.FullScreenAd;
import io.bidmachine.FullScreenAdObject;
import io.bidmachine.FullScreenAdRequest;
import io.bidmachine.core.Logger;
import io.bidmachine.models.AdObjectParams;
import io.bidmachine.unified.UnifiedFullscreenAdRequestParams;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class FullScreenAd<SelfType extends FullScreenAd<SelfType, AdRequestType, AdObjectType, ListenerType>, AdRequestType extends FullScreenAdRequest<AdRequestType>, AdObjectType extends FullScreenAdObject<AdRequestType>, ListenerType extends AdListener<SelfType>> extends BidMachineAd<SelfType, AdRequestType, AdObjectType, AdObjectParams, UnifiedFullscreenAdRequestParams, ListenerType> {
    public void show() {
        FullScreenAdObject fullScreenAdObject = (FullScreenAdObject) prepareShow(true);
        if (fullScreenAdObject == null) {
            return;
        }
        try {
            resetTracked();
            fullScreenAdObject.show(getContextProvider());
        } catch (Throwable th) {
            Logger.w(th);
            processShowFail(BMError.throwable("Exception showing fullscreen object", th));
        }
    }

    private void resetTracked() {
        ((BidMachineAd) this).isFinishTracked.set(false);
        ((BidMachineAd) this).isCloseTracked.set(false);
    }

    public FullScreenAd(@NonNull Context context, @NonNull AdsType adsType) {
        super(context, adsType);
    }
}
