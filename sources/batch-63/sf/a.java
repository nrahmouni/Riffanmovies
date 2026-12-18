package sf;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements OnBackInvokedCallback {
    public final /* synthetic */ io.bidmachine.rendering.internal.a a;

    public /* synthetic */ a(io.bidmachine.rendering.internal.a aVar) {
        this.a = aVar;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        io.bidmachine.rendering.internal.a.b(this.a);
    }
}
