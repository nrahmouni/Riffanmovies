package th;

import java.io.File;
import kotlin.io.FileWalkDirection;
import wh.p;

/* JADX INFO: compiled from: FileTreeWalk.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class h extends g {
    public static final d p(File file, FileWalkDirection fileWalkDirection) {
        p.g(file, "<this>");
        p.g(fileWalkDirection, "direction");
        return new d(file, fileWalkDirection);
    }

    public static /* synthetic */ d q(File file, FileWalkDirection fileWalkDirection, int i, Object obj) {
        if ((i & 1) != 0) {
            fileWalkDirection = FileWalkDirection.TOP_DOWN;
        }
        return p(file, fileWalkDirection);
    }
}
