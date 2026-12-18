package u3;

import androidx.annotation.Nullable;
import o3.u;

/* JADX INFO: compiled from: TrackEncryptionBox.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m {
    public final boolean a;

    @Nullable
    public final String b;
    public final u.a c;
    public final int d;

    @Nullable
    public final byte[] e;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b = 3;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return 2;
            default:
                e5.k.h("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }

    public m(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        boolean z3;
        if (i == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        e5.a.a((bArr2 == null) ^ z3);
        this.a = z;
        this.b = str;
        this.d = i;
        this.e = bArr2;
        this.c = new u.a(a(str), bArr, i2, i3);
    }
}
