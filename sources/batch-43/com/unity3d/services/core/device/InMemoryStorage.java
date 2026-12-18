package com.unity3d.services.core.device;

/* JADX INFO: compiled from: InMemoryStorage.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class InMemoryStorage extends Storage {
    public synchronized boolean clearStorage() {
        clearData();
        return true;
    }

    public synchronized boolean readStorage() {
        return true;
    }

    public synchronized boolean writeStorage() {
        return true;
    }

    public InMemoryStorage() {
        super("", StorageManager.StorageType.MEMORY);
    }
}
