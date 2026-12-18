package androidx.lifecycle;

import hi.m1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class d implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LifecycleController f31a;
    public final /* synthetic */ m1 b;

    public /* synthetic */ d(LifecycleController lifecycleController, m1 m1Var) {
        this.f31a = lifecycleController;
        this.b = m1Var;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        LifecycleController.a(this.f31a, this.b, lifecycleOwner, event);
    }
}
