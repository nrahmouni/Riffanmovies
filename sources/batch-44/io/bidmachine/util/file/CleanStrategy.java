package io.bidmachine.util.file;

import ih.s;
import java.io.File;

/* JADX INFO: compiled from: CleanStrategy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface CleanStrategy {
    boolean canDelete(File file);

    default void clean(File file) {
        if (file != null) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null && canDelete(file2)) {
                            FileUtils.deleteFile(file2);
                        }
                    }
                    s sVar = s.a;
                }
            } catch (Throwable unused) {
            }
        }
    }
}
