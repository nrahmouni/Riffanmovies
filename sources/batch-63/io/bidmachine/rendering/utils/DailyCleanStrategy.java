package io.bidmachine.rendering.utils;

import java.io.File;
import java.util.Date;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class DailyCleanStrategy extends CleanStrategy {
    private final Date a;

    public DailyCleanStrategy() {
        this(3);
    }

    public boolean a(File file) {
        return FileUtils.isFileOlderThanDate(file, this.a);
    }

    public DailyCleanStrategy(int i) {
        this.a = Utils.getDate(i);
    }
}
