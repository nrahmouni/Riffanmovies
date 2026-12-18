package a7;

import android.content.Context;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SdkInitializationListener f14c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15d;

    public /* synthetic */ b(Context context, String str, SdkInitializationListener sdkInitializationListener, long j) {
        this.a = context;
        this.b = str;
        this.f14c = sdkInitializationListener;
        this.f15d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InMobiSdk.a(this.a, this.b, this.f14c, this.f15d);
    }
}
