package io.bidmachine.utils.time;

import androidx.annotation.Nullable;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class SystemTimeManagerInstance implements TimeManagerInstance {
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Nullable
    public String getTimeZoneId() {
        return TimeZone.getDefault().getID();
    }
}
