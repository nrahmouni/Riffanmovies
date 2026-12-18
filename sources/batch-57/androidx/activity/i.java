package androidx.activity;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class i implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vh.a f35a;

    public /* synthetic */ i(vh.a aVar) {
        this.f35a = aVar;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        OnBackPressedDispatcher.Api33Impl.a(this.f35a);
    }
}
