package com.unity3d.ads.core.data.manager;

import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.properties.SdkProperties;
import wh.p;

/* JADX INFO: compiled from: AndroidSDKPropertiesManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidSDKPropertiesManager implements SDKPropertiesManager {
    public void setInitializeState(SdkProperties.InitializationState initializationState) {
        p.g(initializationState, "initializeState");
        SdkProperties.setInitializeState(initializationState);
    }

    public SdkProperties.InitializationState getCurrentInitializationState() {
        SdkProperties.InitializationState currentInitializationState = SdkProperties.getCurrentInitializationState();
        p.f(currentInitializationState, "getCurrentInitializationState()");
        return currentInitializationState;
    }

    public void setInitializationTime() {
        SdkProperties.setInitializationTime(Device.getElapsedRealtime());
    }

    public void setInitializationTimeSinceEpoch() {
        SdkProperties.setInitializationTimeSinceEpoch(System.currentTimeMillis());
    }

    public void setInitialized(boolean z) {
        SdkProperties.setInitialized(z);
    }
}
