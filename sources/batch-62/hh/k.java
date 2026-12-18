package hh;

import gh.n;
import java.io.IOException;
import java.text.MessageFormat;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: HttpServlet.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class k extends n {
    public static ResourceBundle c = ResourceBundle.getBundle("javax.servlet.http.LocalStrings");
    public int b = 0;

    @Override // java.io.OutputStream
    public void write(int i2) {
        this.b++;
    }

    public int d() {
        return this.b;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i4) throws IOException {
        if (bArr == null) {
            throw new NullPointerException(c.getString("err.io.nullArray"));
        }
        if (i2 < 0 || i4 < 0 || i2 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException(MessageFormat.format(c.getString("err.io.indexOutOfBounds"), Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(bArr.length)));
        }
        this.b += i4;
    }
}
