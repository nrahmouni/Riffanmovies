package android.net.ssl;

import android.annotation.NonNull;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public /* synthetic */ class SSLSockets {
    static {
        throw new NoClassDefFoundError();
    }

    public static native /* synthetic */ boolean isSupportedSocket(@NonNull SSLSocket sSLSocket);

    public static native /* synthetic */ void setUseSessionTickets(@NonNull SSLSocket sSLSocket, boolean z);
}
