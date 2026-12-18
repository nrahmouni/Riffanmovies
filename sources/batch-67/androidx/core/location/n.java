package androidx.core.location;

import android.location.Location;
import androidx.core.util.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Consumer f20a;
    public final /* synthetic */ Location b;

    public /* synthetic */ n(Consumer consumer, Location location) {
        this.f20a = consumer;
        this.b = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.a(this.f20a, this.b);
    }
}
