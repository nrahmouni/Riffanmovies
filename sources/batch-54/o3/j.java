package o3;

import java.io.IOException;

/* JADX INFO: compiled from: ExtractorUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class j {
    public static int a(h hVar, byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int i3 = 0;
        while (i3 < i2) {
            int iPeek = hVar.peek(bArr, i + i3, i2 - i3);
            if (iPeek == -1) {
                break;
            }
            i3 += iPeek;
        }
        return i3;
    }
}
