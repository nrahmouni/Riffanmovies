package com.unity3d.ads.core.data.manager;

import android.content.Context;
import com.unity3d.services.core.device.Storage;
import io.bidmachine.iab.vast.tags.VastAttributes;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: AndroidStorageManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidStorageManager implements StorageManager {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_INITIALIZED = "configuration.hasInitialized";

    /* JADX INFO: compiled from: AndroidStorageManager.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public void addStorageLocation(com.unity3d.services.core.device.StorageManager.StorageType storageType, String str) {
        p.g(storageType, VastAttributes.TYPE);
        p.g(str, "fileName");
        com.unity3d.services.core.device.StorageManager.addStorageLocation(storageType, str);
    }

    public Storage getStorage(com.unity3d.services.core.device.StorageManager.StorageType storageType) {
        p.g(storageType, VastAttributes.TYPE);
        Storage storage = com.unity3d.services.core.device.StorageManager.getStorage(storageType);
        p.f(storage, "getStorage(type)");
        return storage;
    }

    public void hasInitialized() {
        Storage storage = getStorage(com.unity3d.services.core.device.StorageManager.StorageType.PRIVATE);
        storage.set(KEY_INITIALIZED, Boolean.TRUE);
        storage.writeStorage();
    }

    public boolean hasStorage(com.unity3d.services.core.device.StorageManager.StorageType storageType) {
        p.g(storageType, VastAttributes.TYPE);
        return com.unity3d.services.core.device.StorageManager.hasStorage(storageType);
    }

    public boolean init(Context context) {
        p.g(context, "context");
        return com.unity3d.services.core.device.StorageManager.init(context);
    }

    public void initStorage(com.unity3d.services.core.device.StorageManager.StorageType storageType) {
        p.g(storageType, VastAttributes.TYPE);
        com.unity3d.services.core.device.StorageManager.initStorage(storageType);
    }

    public void removeStorage(com.unity3d.services.core.device.StorageManager.StorageType storageType) {
        p.g(storageType, VastAttributes.TYPE);
        com.unity3d.services.core.device.StorageManager.removeStorage(storageType);
    }
}
