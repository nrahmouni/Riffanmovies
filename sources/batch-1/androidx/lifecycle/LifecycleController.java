package androidx.lifecycle;

import androidx.annotation.MainThread;
import hi.m1;
import wh.p;

/* JADX INFO: compiled from: LifecycleController.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@MainThread
public final class LifecycleController {
    private final DispatchQueue dispatchQueue;
    private final Lifecycle lifecycle;
    private final Lifecycle.State minState;
    private final LifecycleEventObserver observer;

    private final void handleDestroy(m1 m1Var) {
        m1.a.a(m1Var, null, 1, null);
        finish();
    }

    public LifecycleController(Lifecycle lifecycle, Lifecycle.State state, DispatchQueue dispatchQueue, m1 m1Var) {
        p.g(lifecycle, "lifecycle");
        p.g(state, "minState");
        p.g(dispatchQueue, "dispatchQueue");
        p.g(m1Var, "parentJob");
        this.lifecycle = lifecycle;
        this.minState = state;
        this.dispatchQueue = dispatchQueue;
        d dVar = new d(this, m1Var);
        this.observer = dVar;
        if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            lifecycle.addObserver(dVar);
        } else {
            m1.a.a(m1Var, null, 1, null);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$0(LifecycleController lifecycleController, m1 m1Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        p.g(lifecycleController, "this$0");
        p.g(m1Var, "$parentJob");
        p.g(lifecycleOwner, "source");
        p.g(event, "<anonymous parameter 1>");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            m1.a.a(m1Var, null, 1, null);
            lifecycleController.finish();
        } else if (lifecycleOwner.getLifecycle().getCurrentState().compareTo(lifecycleController.minState) < 0) {
            lifecycleController.dispatchQueue.pause();
        } else {
            lifecycleController.dispatchQueue.resume();
        }
    }

    @MainThread
    public final void finish() {
        this.lifecycle.removeObserver(this.observer);
        this.dispatchQueue.finish();
    }
}
