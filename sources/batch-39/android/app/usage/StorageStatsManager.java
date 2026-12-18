package android.app.usage;

import android.annotation.NonNull;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public /* synthetic */ class StorageStatsManager {
    static {
        throw new NoClassDefFoundError();
    }

    public native /* synthetic */ long getFreeBytes(@NonNull UUID uuid) throws IOException;

    public native /* synthetic */ long getTotalBytes(@NonNull UUID uuid) throws IOException;
}
