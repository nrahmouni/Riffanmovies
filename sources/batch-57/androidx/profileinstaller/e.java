package androidx.profileinstaller;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProfileInstallerInitializer f85a;
    public final /* synthetic */ Context b;

    public /* synthetic */ e(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f85a = profileInstallerInitializer;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProfileInstallerInitializer.a(this.f85a, this.b);
    }
}
