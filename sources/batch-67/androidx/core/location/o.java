package androidx.core.location;

import androidx.core.os.CancellationSignal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class o implements CancellationSignal.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.CancellableLocationListener f21a;

    public /* synthetic */ o(LocationManagerCompat.CancellableLocationListener cancellableLocationListener) {
        this.f21a = cancellableLocationListener;
    }

    public final void onCancel() {
        this.f21a.cancel();
    }
}
