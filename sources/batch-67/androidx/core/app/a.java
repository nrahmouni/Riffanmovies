package androidx.core.app;

import android.app.Activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f18a;

    public /* synthetic */ a(Activity activity) {
        this.f18a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityCompat.a(this.f18a);
    }
}
