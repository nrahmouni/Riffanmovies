package tk;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ReadLineInputStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class n extends BufferedInputStream {
    public boolean a;
    public boolean b;

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i;
        i = super.read();
        if (this.b) {
            this.b = false;
            if (this.a && i == 10) {
                i = super.read();
            }
        }
        return i;
    }

    public String d() throws IOException {
        mark(((BufferedInputStream) this).buf.length);
        while (true) {
            int i = super.read();
            int i2 = ((BufferedInputStream) this).markpos;
            if (i2 < 0) {
                throw new IOException("Buffer size exceeded: no line terminator");
            }
            if (i == -1) {
                ((BufferedInputStream) this).markpos = -1;
                if (((BufferedInputStream) this).pos > i2) {
                    return new String(((BufferedInputStream) this).buf, i2, ((BufferedInputStream) this).pos - i2, o.c);
                }
                return null;
            }
            if (i == 13) {
                int i3 = ((BufferedInputStream) this).pos;
                if (!this.a || i3 >= ((BufferedInputStream) this).count) {
                    this.b = true;
                } else {
                    byte[] bArr = ((BufferedInputStream) this).buf;
                    int i4 = ((BufferedInputStream) this).pos;
                    if (bArr[i4] == 10) {
                        ((BufferedInputStream) this).pos = i4 + 1;
                    }
                }
                int i5 = ((BufferedInputStream) this).markpos;
                ((BufferedInputStream) this).markpos = -1;
                return new String(((BufferedInputStream) this).buf, i5, (i3 - i5) - 1, o.c);
            }
            if (i == 10) {
                if (!this.b) {
                    ((BufferedInputStream) this).markpos = -1;
                    return new String(((BufferedInputStream) this).buf, i2, (((BufferedInputStream) this).pos - i2) - 1, o.c);
                }
                this.b = false;
                this.a = true;
                ((BufferedInputStream) this).markpos = i2 + 1;
            }
        }
    }

    public n(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.b && i2 > 0) {
            this.b = false;
            if (this.a) {
                int i3 = super.read();
                if (i3 == -1) {
                    return -1;
                }
                if (i3 != 10) {
                    bArr[i] = (byte) (i3 & 255);
                    return super.read(bArr, i + 1, i2 - 1) + 1;
                }
            }
        }
        return super.read(bArr, i, i2);
    }
}
