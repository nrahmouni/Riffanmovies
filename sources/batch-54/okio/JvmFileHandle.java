package okio;

import java.io.RandomAccessFile;
import wh.p;

/* JADX INFO: compiled from: JvmFileHandle.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class JvmFileHandle extends FileHandle {
    private final RandomAccessFile randomAccessFile;

    public synchronized void protectedClose() {
        this.randomAccessFile.close();
    }

    public synchronized void protectedFlush() {
        this.randomAccessFile.getFD().sync();
    }

    public synchronized int protectedRead(long j4, byte[] bArr, int i, int i2) {
        p.g(bArr, "array");
        this.randomAccessFile.seek(j4);
        int i3 = 0;
        while (i3 < i2) {
            int i4 = this.randomAccessFile.read(bArr, i, i2 - i3);
            if (i4 == -1) {
                if (i3 != 0) {
                    break;
                }
                return -1;
            }
            i3 += i4;
        }
        return i3;
    }

    public synchronized void protectedResize(long j4) {
        long size = size();
        long j5 = j4 - size;
        if (j5 > 0) {
            int i = (int) j5;
            protectedWrite(size, new byte[i], 0, i);
        } else {
            this.randomAccessFile.setLength(j4);
        }
    }

    public synchronized long protectedSize() {
        return this.randomAccessFile.length();
    }

    public synchronized void protectedWrite(long j4, byte[] bArr, int i, int i2) {
        p.g(bArr, "array");
        this.randomAccessFile.seek(j4);
        this.randomAccessFile.write(bArr, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmFileHandle(boolean z, RandomAccessFile randomAccessFile) {
        super(z);
        p.g(randomAccessFile, "randomAccessFile");
        this.randomAccessFile = randomAccessFile;
    }
}
