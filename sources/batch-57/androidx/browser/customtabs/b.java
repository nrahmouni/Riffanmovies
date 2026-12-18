package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EngagementSignalsCallback f46a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ b(EngagementSignalsCallback engagementSignalsCallback, boolean z, Bundle bundle) {
        this.f46a = engagementSignalsCallback;
        this.b = z;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomTabsSession.1.j(this.f46a, this.b, this.c);
    }
}
