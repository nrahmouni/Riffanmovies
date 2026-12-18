package tk;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

/* JADX INFO: compiled from: ByteArrayISO8859Writer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f extends Writer {
    public byte[] a;
    public int b;
    public g c = null;
    public OutputStreamWriter d = null;
    public boolean e = false;

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public void d() {
        this.a = null;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public void i(char c) throws IOException {
        e(1);
        if (c < 0 || c > 127) {
            j(new char[]{c}, 0, 1);
            return;
        }
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = (byte) c;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        e(cArr.length);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 0 || c > 127) {
                j(cArr, i, cArr.length - i);
                return;
            }
            byte[] bArr = this.a;
            int i2 = this.b;
            this.b = i2 + 1;
            bArr[i2] = (byte) c;
        }
    }

    public void e(int i) throws IOException {
        int i2 = this.b;
        int i3 = i2 + i;
        byte[] bArr = this.a;
        if (i3 > bArr.length) {
            if (this.e) {
                throw new IOException("Buffer overflow: " + this.a.length);
            }
            byte[] bArr2 = new byte[((bArr.length + i) * 4) / 3];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.a = bArr2;
        }
    }

    public int h() {
        return this.b;
    }

    public final void j(char[] cArr, int i, int i2) throws IOException {
        g gVar = this.c;
        if (gVar == null) {
            this.c = new g(i2 * 2);
            this.d = new OutputStreamWriter(this.c, "ISO-8859-1");
        } else {
            gVar.reset();
        }
        this.d.write(cArr, i, i2);
        this.d.flush();
        e(this.c.getCount());
        System.arraycopy(this.c.d(), 0, this.a, this.b, this.c.getCount());
        this.b += this.c.getCount();
    }

    public void k(OutputStream outputStream) throws IOException {
        outputStream.write(this.a, 0, this.b);
    }

    public f(int i) {
        this.a = new byte[i];
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        e(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            char c = cArr[i4];
            if (c >= 0 && c <= 127) {
                byte[] bArr = this.a;
                int i5 = this.b;
                this.b = i5 + 1;
                bArr[i5] = (byte) c;
            } else {
                j(cArr, i4, i2 - i3);
                return;
            }
        }
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        if (str == null) {
            write("null", 0, 4);
            return;
        }
        int length = str.length();
        e(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 0 && cCharAt <= 127) {
                byte[] bArr = this.a;
                int i2 = this.b;
                this.b = i2 + 1;
                bArr[i2] = (byte) cCharAt;
            } else {
                j(str.toCharArray(), i, length - i);
                return;
            }
        }
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        e(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            char cCharAt = str.charAt(i4);
            if (cCharAt >= 0 && cCharAt <= 127) {
                byte[] bArr = this.a;
                int i5 = this.b;
                this.b = i5 + 1;
                bArr[i5] = (byte) cCharAt;
            } else {
                j(str.toCharArray(), i4, i2 - i3);
                return;
            }
        }
    }
}
