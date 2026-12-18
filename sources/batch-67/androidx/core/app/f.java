package androidx.core.app;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class f implements SharedElementCallback.OnSharedElementsReadyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.app.SharedElementCallback.OnSharedElementsReadyListener f19a;

    public /* synthetic */ f(android.app.SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
        this.f19a = onSharedElementsReadyListener;
    }

    public final void onSharedElementsReady() {
        ActivityCompat.SharedElementCallback21Impl.a(this.f19a);
    }
}
