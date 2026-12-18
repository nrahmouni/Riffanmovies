package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.UUID;
import o5.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface ForegroundUpdater {
    @NonNull
    i<Void> setForegroundAsync(@NonNull Context context, @NonNull UUID uuid, @NonNull ForegroundInfo foregroundInfo);
}
