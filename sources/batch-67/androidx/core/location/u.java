package androidx.core.location;

import android.location.Location;
import java.util.function.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class u implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.core.util.Consumer f22a;

    public /* synthetic */ u(androidx.core.util.Consumer consumer) {
        this.f22a = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f22a.accept((Location) obj);
    }
}
