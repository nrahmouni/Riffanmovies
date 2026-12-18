package androidx.profileinstaller;

import android.view.Choreographer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f87a;

    public /* synthetic */ g(Runnable runnable) {
        this.f87a = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        ProfileInstallerInitializer.Choreographer16Impl.a(this.f87a, j);
    }
}
