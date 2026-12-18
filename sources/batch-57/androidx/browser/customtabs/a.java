package androidx.browser.customtabs;

import android.os.IBinder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomTabsService.1 f45a;
    public final /* synthetic */ CustomTabsSessionToken b;

    public /* synthetic */ a(CustomTabsService.1 r1, CustomTabsSessionToken customTabsSessionToken) {
        this.f45a = r1;
        this.b = customTabsSessionToken;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        CustomTabsService.1.f(this.f45a, this.b);
    }
}
