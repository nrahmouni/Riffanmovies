package io.bidmachine.rendering.utils;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PrefixCleanStrategy extends CleanStrategy {
    private final String a;

    public PrefixCleanStrategy(@NonNull String str) {
        this.a = str;
    }

    public boolean a(File file) {
        return FileUtils.startWith(file, this.a);
    }
}
