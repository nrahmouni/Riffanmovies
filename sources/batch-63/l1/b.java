package l1;

import java.io.File;

/* JADX INFO: compiled from: FileSizeBackupStrategy.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b implements a {
    public long a;

    public b(long j2) {
        this.a = j2;
    }

    @Override // l1.a
    public boolean a(File file) {
        if (file.length() > this.a) {
            return true;
        }
        return false;
    }
}
