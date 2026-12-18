package androidx.profileinstaller;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f86a;

    public /* synthetic */ f(Context context) {
        this.f86a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProfileInstallerInitializer.c(this.f86a);
    }
}
