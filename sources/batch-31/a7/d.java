package a7;

import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ SdkInitializationListener a;
    public final /* synthetic */ String b;

    public /* synthetic */ d(SdkInitializationListener sdkInitializationListener, String str) {
        this.a = sdkInitializationListener;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InMobiSdk.c(this.a, this.b);
    }
}
