package com.inmobi.media;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Yb implements Closeable {
    public final FileInputStream a;
    public final Charset b;
    public byte[] c;
    public int d;
    public int e;

    /* JADX WARN: Code duplicated, block: B:23:0x003e */
    public final String a() {
        int i;
        synchronized (this.a) {
            byte[] bArr = this.c;
            if (bArr == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.d >= this.e) {
                int i2 = this.a.read(bArr, 0, bArr.length);
                if (i2 == -1) {
                    throw new EOFException();
                }
                this.d = 0;
                this.e = i2;
            }
            for (int i3 = this.d; i3 != this.e; i3++) {
                byte[] bArr2 = this.c;
                if (bArr2[i3] == 10) {
                    int i4 = this.d;
                    if (i3 != i4) {
                        i = i3 - 1;
                        if (bArr2[i] != 13) {
                            i = i3;
                        }
                    } else {
                        i = i3;
                    }
                    String str = new String(bArr2, i4, i - i4, this.b.name());
                    this.d = i3 + 1;
                    return str;
                }
            }
            Xb xb = new Xb(this, (this.e - this.d) + 80);
            while (true) {
                byte[] bArr3 = this.c;
                int i5 = this.d;
                xb.write(bArr3, i5, this.e - i5);
                this.e = -1;
                FileInputStream fileInputStream = this.a;
                byte[] bArr4 = this.c;
                int i6 = fileInputStream.read(bArr4, 0, bArr4.length);
                if (i6 == -1) {
                    throw new EOFException();
                }
                this.d = 0;
                this.e = i6;
                for (int i7 = 0; i7 != this.e; i7++) {
                    byte[] bArr5 = this.c;
                    if (bArr5[i7] == 10) {
                        int i9 = this.d;
                        if (i7 != i9) {
                            xb.write(bArr5, i9, i7 - i9);
                        }
                        this.d = i7 + 1;
                        return xb.toString();
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            if (this.c != null) {
                this.c = null;
                this.a.close();
            }
        }
    }

    public Yb(FileInputStream fileInputStream, Charset charset) {
        charset.getClass();
        if (charset.equals(Wc.a)) {
            this.a = fileInputStream;
            this.b = charset;
            this.c = new byte[8192];
            return;
        }
        throw new IllegalArgumentException("Unsupported encoding");
    }
}
