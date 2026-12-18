package th;

import fi.b0;
import java.io.File;
import wh.p;

/* JADX INFO: compiled from: FilePathComponents.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e {
    public static final int a(String str) {
        int iH0;
        int iH1 = b0.h0(str, File.separatorChar, 0, false, 4, null);
        if (iH1 != 0) {
            if (iH1 > 0 && str.charAt(iH1 - 1) == ':') {
                return iH1 + 1;
            }
            if (iH1 == -1 && b0.Z(str, ':', false, 2, null)) {
                return str.length();
            }
            return 0;
        }
        if (str.length() > 1) {
            char cCharAt = str.charAt(1);
            char c = File.separatorChar;
            if (cCharAt == c && (iH0 = b0.h0(str, c, 2, false, 4, null)) >= 0) {
                int iH2 = b0.h0(str, File.separatorChar, iH0 + 1, false, 4, null);
                return iH2 >= 0 ? iH2 + 1 : str.length();
            }
        }
        return 1;
    }

    public static final boolean b(File file) {
        p.g(file, "<this>");
        String path = file.getPath();
        p.f(path, "getPath(...)");
        return a(path) > 0;
    }
}
