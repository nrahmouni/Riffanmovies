package y6;

import android.window.OnBackInvokedCallback;
import com.inmobi.ads.rendering.InMobiAdActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class e implements OnBackInvokedCallback {
    public final /* synthetic */ InMobiAdActivity a;

    public /* synthetic */ e(InMobiAdActivity inMobiAdActivity) {
        this.a = inMobiAdActivity;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        InMobiAdActivity.a(this.a);
    }
}
