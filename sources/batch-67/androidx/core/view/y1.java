package androidx.core.view;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class y1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f27a;

    public /* synthetic */ y1(View view) {
        this.f27a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WindowInsetsControllerCompat.Impl20.a(this.f27a);
    }
}
