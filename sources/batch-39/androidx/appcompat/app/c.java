package androidx.appcompat.app;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class c implements OnBackInvokedCallback {
    public final /* synthetic */ AppCompatDelegateImpl a;

    public /* synthetic */ c(AppCompatDelegateImpl appCompatDelegateImpl) {
        this.a = appCompatDelegateImpl;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.a.onBackPressed();
    }
}
