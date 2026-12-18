package androidx.customview.poolingcontainer;

import java.util.ArrayList;
import jh.s;
import wh.p;

/* JADX INFO: compiled from: PoolingContainer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class PoolingContainerListenerHolder {
    private final ArrayList<PoolingContainerListener> listeners = new ArrayList<>();

    public final void addListener(PoolingContainerListener poolingContainerListener) {
        p.g(poolingContainerListener, "listener");
        this.listeners.add(poolingContainerListener);
    }

    public final void onRelease() {
        for (int iJ = s.j(this.listeners); -1 < iJ; iJ--) {
            this.listeners.get(iJ).onRelease();
        }
    }

    public final void removeListener(PoolingContainerListener poolingContainerListener) {
        p.g(poolingContainerListener, "listener");
        this.listeners.remove(poolingContainerListener);
    }
}
