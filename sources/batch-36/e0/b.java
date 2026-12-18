package e0;

import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: FileCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b implements d0.a {
    public final a a;
    public File b;
    public RandomAccessFile c;

    public synchronized long available() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.b, e);
        }
        return (int) this.c.length();
    }

    public synchronized void close() throws ProxyCacheException {
        try {
            this.c.close();
            this.a.a(this.b);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.b, e);
        }
    }

    public synchronized void complete() throws ProxyCacheException {
        if (d()) {
            return;
        }
        close();
        File file = new File(this.b.getParentFile(), this.b.getName().substring(0, this.b.getName().length() - 9));
        if (!this.b.renameTo(file)) {
            throw new ProxyCacheException("Error renaming file " + this.b + " to " + file + " for completion!");
        }
        this.b = file;
        try {
            this.c = new RandomAccessFile(this.b, "r");
            this.a.a(this.b);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening " + this.b + " as disc cache", e);
        }
    }

    public synchronized boolean d() {
        return !a(this.b);
    }

    public synchronized void e(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (d()) {
                throw new ProxyCacheException("Error append cache: cache file " + this.b + " is completed!");
            }
            this.c.seek(available());
            this.c.write(bArr, 0, i);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.c, Integer.valueOf(bArr.length)), e);
        }
    }

    public synchronized int f(byte[] bArr, long j2, int i) throws ProxyCacheException {
        try {
            this.c.seek(j2);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j2), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.c.read(bArr, 0, i);
    }

    public b(File file, a aVar) throws ProxyCacheException {
        File file2;
        String str;
        try {
            if (aVar != null) {
                this.a = aVar;
                d.b(file.getParentFile());
                boolean zExists = file.exists();
                if (zExists) {
                    file2 = file;
                } else {
                    file2 = new File(file.getParentFile(), file.getName() + ".download");
                }
                this.b = file2;
                File file3 = this.b;
                if (zExists) {
                    str = "r";
                } else {
                    str = "rw";
                }
                this.c = new RandomAccessFile(file3, str);
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    public final boolean a(File file) {
        return file.getName().endsWith(".download");
    }
}
