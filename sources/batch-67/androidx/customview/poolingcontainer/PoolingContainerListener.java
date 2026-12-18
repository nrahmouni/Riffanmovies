package androidx.customview.poolingcontainer;

import androidx.annotation.UiThread;

/* JADX INFO: compiled from: PoolingContainer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface PoolingContainerListener {
    @UiThread
    void onRelease();
}
