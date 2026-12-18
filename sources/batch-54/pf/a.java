package pf;

import android.media.ThumbnailUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: CacheUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Nullable
    public static File cacheVideoFile(@NonNull String str, @NonNull File file, int i) throws Throwable {
        Throwable th;
        Exception e;
        ?? r6;
        ?? r0 = 0;
        try {
            try {
                i = b.getInputStream(str, i);
                try {
                    File file2 = new File(file, Utils.generateFileName(str));
                    if (file2.exists() && file2.length() > 0 && isVideoFileSupported(file2)) {
                        Utils.close(i);
                        return file2;
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = i.read(bArr);
                        if (i2 <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                    }
                    Utils.close(fileOutputStream);
                    r6 = i;
                    if (isVideoFileSupported(file2)) {
                        Utils.close(i);
                        return file2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    Logger.w(e);
                    r6 = i;
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = i;
                Utils.close(r0);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            i = 0;
        } catch (Throwable th3) {
            th = th3;
            Utils.close(r0);
            throw th;
        }
        Utils.close(r6);
        return null;
    }

    private static boolean isVideoFileSupported(@NonNull File file) {
        if (ThumbnailUtils.createVideoThumbnail(file.getPath(), 1) != null) {
            return true;
        }
        return false;
    }
}
