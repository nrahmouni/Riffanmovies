package com.unity3d.services.core.lifecycle;

import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.properties.ClientProperties;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class CachedLifecycle {
    private static LifecycleCache _listener;

    public static LifecycleCache getLifecycleListener() {
        return _listener;
    }

    public static void setLifecycleListener(LifecycleCache lifecycleCache) {
        _listener = lifecycleCache;
    }

    public static void register() {
        if (ClientProperties.getApplication() != null && getLifecycleListener() == null) {
            setLifecycleListener(new LifecycleCache(new ConfigurationReader()));
            ClientProperties.getApplication().registerActivityLifecycleCallbacks(getLifecycleListener());
        }
    }

    public static void unregister() {
        if (ClientProperties.getApplication() != null && getLifecycleListener() != null) {
            ClientProperties.getApplication().unregisterActivityLifecycleCallbacks(getLifecycleListener());
            setLifecycleListener(null);
        }
    }
}
