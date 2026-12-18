package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EngagementSignalsCallback f49a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ e(EngagementSignalsCallback engagementSignalsCallback, int i, Bundle bundle) {
        this.f49a = engagementSignalsCallback;
        this.b = i;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomTabsSession.2.f(this.f49a, this.b, this.c);
    }
}
