package okhttp3.internal.http2;

import fi.y;
import okhttp3.internal.Util;
import okio.ByteString;
import wh.p;

/* JADX INFO: compiled from: Http2.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class Http2 {
    private static final String[] BINARY;
    public static final int FLAG_ACK = 1;
    public static final int FLAG_COMPRESSED = 32;
    public static final int FLAG_END_HEADERS = 4;
    public static final int FLAG_END_PUSH_PROMISE = 4;
    public static final int FLAG_END_STREAM = 1;
    public static final int FLAG_NONE = 0;
    public static final int FLAG_PADDED = 8;
    public static final int FLAG_PRIORITY = 32;
    public static final int INITIAL_MAX_FRAME_SIZE = 16384;
    public static final int TYPE_CONTINUATION = 9;
    public static final int TYPE_DATA = 0;
    public static final int TYPE_GOAWAY = 7;
    public static final int TYPE_HEADERS = 1;
    public static final int TYPE_PING = 6;
    public static final int TYPE_PRIORITY = 2;
    public static final int TYPE_PUSH_PROMISE = 5;
    public static final int TYPE_RST_STREAM = 3;
    public static final int TYPE_SETTINGS = 4;
    public static final int TYPE_WINDOW_UPDATE = 8;
    public static final Http2 INSTANCE = new Http2();
    public static final ByteString CONNECTION_PREFACE = ByteString.Companion.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    private static final String[] FRAME_NAMES = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    private static final String[] FLAGS = new String[64];

    private Http2() {
    }

    static {
        String[] strArr = new String[256];
        int i = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            String binaryString = Integer.toBinaryString(i3);
            p.f(binaryString, "toBinaryString(it)");
            strArr[i3] = y.J(Util.format("%8s", new Object[]{binaryString}), ' ', '0', false, 4, null);
        }
        BINARY = strArr;
        String[] strArr2 = FLAGS;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i4 = 0;
        while (i4 < 1) {
            int i5 = iArr[i4];
            i4++;
            String[] strArr3 = FLAGS;
            strArr3[i5 | 8] = p.p(strArr3[i5], "|PADDED");
        }
        String[] strArr4 = FLAGS;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i6 = 0;
        while (i6 < 3) {
            int i7 = iArr2[i6];
            i6++;
            int i8 = 0;
            while (i8 < 1) {
                int i9 = iArr[i8];
                i8++;
                String[] strArr5 = FLAGS;
                int i10 = i9 | i7;
                StringBuilder sb = new StringBuilder();
                sb.append((Object) strArr5[i9]);
                sb.append('|');
                sb.append((Object) strArr5[i7]);
                strArr5[i10] = sb.toString();
                strArr5[i10 | 8] = ((Object) strArr5[i9]) + '|' + ((Object) strArr5[i7]) + "|PADDED";
            }
        }
        int length = FLAGS.length;
        while (i < length) {
            int i11 = i + 1;
            String[] strArr6 = FLAGS;
            if (strArr6[i] == null) {
                strArr6[i] = BINARY[i];
            }
            i = i11;
        }
    }

    public final String formatFlags(int i, int i3) {
        String str;
        if (i3 == 0) {
            return "";
        }
        if (i != 2 && i != 3) {
            if (i == 4 || i == 6) {
                return i3 == 1 ? "ACK" : BINARY[i3];
            }
            if (i != 7 && i != 8) {
                String[] strArr = FLAGS;
                if (i3 < strArr.length) {
                    str = strArr[i3];
                    p.d(str);
                } else {
                    str = BINARY[i3];
                }
                String str2 = str;
                if (i != 5 || (i3 & 4) == 0) {
                    return (i != 0 || (i3 & 32) == 0) ? str2 : y.K(str2, "PRIORITY", "COMPRESSED", false, 4, null);
                }
                return y.K(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return BINARY[i3];
    }

    public final String formattedType$okhttp(int i) {
        String[] strArr = FRAME_NAMES;
        return i < strArr.length ? strArr[i] : Util.format("0x%02x", new Object[]{Integer.valueOf(i)});
    }

    public final String frameLog(boolean z, int i, int i3, int i4, int i5) {
        String str;
        String str2 = formattedType$okhttp(i4);
        String flags = formatFlags(i4, i5);
        if (z) {
            str = "<<";
        } else {
            str = ">>";
        }
        return Util.format("%s 0x%08x %5d %-13s %s", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i3), str2, flags});
    }
}
