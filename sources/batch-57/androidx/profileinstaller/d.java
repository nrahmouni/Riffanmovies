package androidx.profileinstaller;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f84a;

    public /* synthetic */ d(Context context) {
        this.f84a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProfileInstallerInitializer.b(this.f84a);
    }
}
