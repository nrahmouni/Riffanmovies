package f3;

import android.content.Context;
import com.vungle.ads.InitializationListener;

/* JADX INFO: compiled from: VungleSdkWrapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface a {
    String a(Context context);

    void b(Context context, String str, InitializationListener initializationListener);

    String getSdkVersion();

    boolean isInitialized();
}
