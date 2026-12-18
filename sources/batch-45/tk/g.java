package tk;

import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: ByteArrayOutputStream2.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g extends ByteArrayOutputStream {
    public g() {
    }

    public g(int i) {
        super(i);
    }

    public byte[] d() {
        return ((ByteArrayOutputStream) this).buf;
    }

    public void e(int i) {
        ((ByteArrayOutputStream) this).count = i;
    }

    public int getCount() {
        return ((ByteArrayOutputStream) this).count;
    }
}
