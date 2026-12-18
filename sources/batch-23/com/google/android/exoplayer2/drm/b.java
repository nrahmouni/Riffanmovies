package com.google.android.exoplayer2.drm;

import androidx.annotation.Nullable;
import java.util.Map;
import n3.i;

/* JADX INFO: compiled from: ErrorStateDrmSession.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b<T extends i> implements DrmSession<T> {
    public final DrmSession.DrmSessionException a;

    public void acquire() {
    }

    @Nullable
    public T getMediaCrypto() {
        return null;
    }

    public int getState() {
        return 1;
    }

    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Nullable
    public Map<String, String> queryKeyStatus() {
        return null;
    }

    public void release() {
    }

    @Nullable
    public DrmSession.DrmSessionException getError() {
        return this.a;
    }

    public b(DrmSession.DrmSessionException drmSessionException) {
        this.a = (DrmSession.DrmSessionException) e5.a.e(drmSessionException);
    }
}
