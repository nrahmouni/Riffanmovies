package io.bidmachine.util.file;

import java.io.File;
import wh.p;

/* JADX INFO: compiled from: PrefixCleanStrategy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class PrefixCleanStrategy implements CleanStrategy {
    private final String prefix;

    public /* bridge */ /* synthetic */ void clean(File file) {
        super.clean(file);
    }

    public PrefixCleanStrategy(String str) {
        p.g(str, "prefix");
        this.prefix = str;
    }

    public boolean canDelete(File file) {
        p.g(file, "file");
        return FileUtils.startWith(file, this.prefix);
    }
}
