package s7;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import t7.c;

/* JADX INFO: compiled from: FileDownloadRandomAccessFile.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b implements s7.a {
    public final BufferedOutputStream a;
    public final FileDescriptor b;
    public final RandomAccessFile c;

    /* JADX INFO: compiled from: FileDownloadRandomAccessFile.java */
    public static class a implements c.e {
        public boolean a() {
            return true;
        }

        public s7.a b(File file) throws IOException {
            return new b(file);
        }
    }

    @Override // s7.a
    public void close() throws IOException {
        this.a.close();
        this.c.close();
    }

    @Override // s7.a
    public void flushAndSync() throws IOException {
        this.a.flush();
        this.b.sync();
    }

    @Override // s7.a
    public void seek(long j2) throws IOException {
        this.c.seek(j2);
    }

    @Override // s7.a
    public void setLength(long j2) throws IOException {
        this.c.setLength(j2);
    }

    @Override // s7.a
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.a.write(bArr, i, i2);
    }

    public b(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.c = randomAccessFile;
        this.b = randomAccessFile.getFD();
        this.a = new BufferedOutputStream(new FileOutputStream(randomAccessFile.getFD()));
    }
}
