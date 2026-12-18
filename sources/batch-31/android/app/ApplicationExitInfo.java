package android.app;

import android.annotation.Nullable;
import android.os.Parcelable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class ApplicationExitInfo implements Parcelable {
    static {
        throw new NoClassDefFoundError();
    }

    @Nullable
    public native /* synthetic */ String getDescription();

    public native /* synthetic */ int getReason();

    public native /* synthetic */ long getTimestamp();

    @Nullable
    public native /* synthetic */ InputStream getTraceInputStream() throws IOException;
}
