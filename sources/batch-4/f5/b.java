package f5;

import androidx.annotation.Nullable;
import e5.r;

/* JADX INFO: compiled from: DolbyVisionConfig.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public final int a;
    public final int b;
    public final String c;

    @Nullable
    public static b a(r rVar) {
        String str;
        rVar.M(2);
        int iY = rVar.y();
        int i = iY >> 1;
        int iY2 = ((rVar.y() >> 3) & 31) | ((iY & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        return new b(i, iY2, str + ".0" + i + ".0" + iY2);
    }

    public b(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }
}
