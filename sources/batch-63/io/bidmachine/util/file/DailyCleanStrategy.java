package io.bidmachine.util.file;

import io.bidmachine.util.DateUtils;
import java.io.File;
import java.util.Date;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: DailyCleanStrategy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class DailyCleanStrategy implements CleanStrategy {
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_DAYS_COUNT = 3;
    private final Date date;

    /* JADX INFO: compiled from: DailyCleanStrategy.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public DailyCleanStrategy(int i) {
        this.date = DateUtils.getDateDaysAgo(i);
    }

    public /* bridge */ /* synthetic */ void clean(File file) {
        super.clean(file);
    }

    public boolean canDelete(File file) {
        p.g(file, "file");
        return DateUtils.isOlderThanDate(file.lastModified(), this.date);
    }

    public /* synthetic */ DailyCleanStrategy(int i, int i2, i iVar) {
        this((i2 & 1) != 0 ? 3 : i);
    }

    public DailyCleanStrategy() {
        this(3);
    }
}
