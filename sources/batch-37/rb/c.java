package rb;

import com.squareup.wire.FieldEncoding;
import java.io.IOException;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: compiled from: ProtoWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {
    public final BufferedSink a;

    public static int a(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long b(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int c(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long d(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int i(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int j(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int e(int i) {
        if (i >= 0) {
            return i(i);
        }
        return 10;
    }

    public static int f(int i, FieldEncoding fieldEncoding) {
        return (i << 3) | fieldEncoding.value;
    }

    public static int g(int i) {
        return i(f(i, FieldEncoding.VARINT));
    }

    public void k(ByteString byteString) throws IOException {
        this.a.write(byteString);
    }

    public void l(int i) throws IOException {
        this.a.writeIntLe(i);
    }

    public void m(long j) throws IOException {
        this.a.writeLongLe(j);
    }

    public void n(int i) throws IOException {
        if (i >= 0) {
            q(i);
        } else {
            r(i);
        }
    }

    public void o(String str) throws IOException {
        this.a.writeUtf8(str);
    }

    public void q(int i) throws IOException {
        while ((i & (-128)) != 0) {
            this.a.writeByte((i & 127) | 128);
            i >>>= 7;
        }
        this.a.writeByte(i);
    }

    public void r(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.writeByte((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.writeByte((int) j);
    }

    public c(BufferedSink bufferedSink) {
        this.a = bufferedSink;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010 */
    public static int h(String str) {
        int i;
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                i3++;
            } else if (cCharAt < 2048) {
                i3 += 2;
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                if (cCharAt > 56319 || (i = i2 + 1) >= length || str.charAt(i) < 56320 || str.charAt(i) > 57343) {
                    i3++;
                } else {
                    i3 += 4;
                    i2 = i;
                }
            } else {
                i3 += 3;
            }
            i2++;
        }
        return i3;
    }

    public void p(int i, FieldEncoding fieldEncoding) throws IOException {
        q(f(i, fieldEncoding));
    }
}
