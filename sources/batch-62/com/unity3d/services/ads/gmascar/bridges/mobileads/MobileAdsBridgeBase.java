package com.unity3d.services.ads.gmascar.bridges.mobileads;

import android.content.Context;
import com.unity3d.services.core.reflection.GenericBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class MobileAdsBridgeBase extends GenericBridge implements IMobileAdsBridge {
    public static final String initializationStatusMethodName = "getInitializationStatus";
    public static final String initializeMethodName = "initialize";

    public String getClassName() {
        return "com.google.android.gms.ads.MobileAds";
    }

    public Object getInitializationStatus() {
        return callNonVoidMethod(initializationStatusMethodName, null, new Object[0]);
    }

    public abstract boolean hasSCARBiddingSupport();

    public void initialize(Context context, Object obj) {
        callVoidMethod(initializeMethodName, null, new Object[]{context, obj});
    }

    public MobileAdsBridgeBase(Map<String, Class<?>[]> map) {
        super(map);
    }

    public String getVersionString() {
        Object objCallNonVoidMethod = callNonVoidMethod(getVersionMethodName(), null, new Object[0]);
        if (objCallNonVoidMethod == null) {
            return "0.0.0";
        }
        return objCallNonVoidMethod.toString();
    }
}
