package androidx.core.view;

import android.view.WindowInsetsController;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a2 implements WindowInsetsController.OnControllableInsetsChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WindowInsetsControllerCompat.Impl30 f70a;
    public final /* synthetic */ WindowInsetsControllerCompat.OnControllableInsetsChangedListener b;

    public /* synthetic */ a2(WindowInsetsControllerCompat.Impl30 impl30, WindowInsetsControllerCompat.OnControllableInsetsChangedListener onControllableInsetsChangedListener) {
        this.f70a = impl30;
        this.b = onControllableInsetsChangedListener;
    }

    @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
    public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i) {
        WindowInsetsControllerCompat.Impl30.a(this.f70a, this.b, windowInsetsController, i);
    }
}
