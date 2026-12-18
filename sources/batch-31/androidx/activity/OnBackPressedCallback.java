package androidx.activity;

import androidx.annotation.MainThread;
import ih.s;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import wh.p;

/* JADX INFO: compiled from: OnBackPressedCallback.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class OnBackPressedCallback {
    private final CopyOnWriteArrayList<Cancellable> cancellables = new CopyOnWriteArrayList<>();
    private vh.a<s> enabledChangedCallback;
    private boolean isEnabled;

    @MainThread
    public abstract void handleOnBackPressed();

    public final void addCancellable(Cancellable cancellable) {
        p.g(cancellable, "cancellable");
        this.cancellables.add(cancellable);
    }

    public final vh.a<s> getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    @MainThread
    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @MainThread
    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((Cancellable) it.next()).cancel();
        }
    }

    public final void removeCancellable(Cancellable cancellable) {
        p.g(cancellable, "cancellable");
        this.cancellables.remove(cancellable);
    }

    @MainThread
    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        vh.a<s> aVar = this.enabledChangedCallback;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(vh.a<s> aVar) {
        this.enabledChangedCallback = aVar;
    }

    public OnBackPressedCallback(boolean z) {
        this.isEnabled = z;
    }
}
