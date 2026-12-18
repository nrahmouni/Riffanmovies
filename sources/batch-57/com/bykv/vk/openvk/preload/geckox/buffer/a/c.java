package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: RAFBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class c implements com.bykv.vk.openvk.preload.geckox.buffer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f250a;
    private long b;
    private RandomAccessFile c;
    private AtomicBoolean d = new AtomicBoolean(false);
    private File e;

    public final void a() throws IOException {
        if (this.d.get()) {
            throw new IOException("released!");
        }
    }

    public final long b() {
        return this.f250a;
    }

    public final int d() throws IOException {
        byte[] bArr = new byte[1];
        if (b(bArr) == 0) {
            return -1;
        }
        return bArr[0];
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e */
    public final void b(long j) throws IOException {
        if (this.d.get()) {
            throw new IOException("released!");
        }
        long j2 = 0;
        if (j < 0) {
            j = j2;
        } else {
            j2 = this.f250a;
            if (j > j2) {
                j = j2;
            }
        }
        this.b = j;
        this.c.seek(j);
    }

    public final long c() throws IOException {
        if (this.d.get()) {
            throw new IOException("released!");
        }
        return this.b;
    }

    public final void e() {
        if (this.d.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.c);
    }

    public final File f() {
        return this.e;
    }

    public c(long j, File file) throws IOException {
        this.f250a = j;
        this.e = file;
        file.getParentFile().mkdirs();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.c = randomAccessFile;
            randomAccessFile.setLength(j);
        } catch (Exception e) {
            CloseableUtils.close(this.c);
            throw new IOException("create raf swap failed! path: " + file.getAbsolutePath() + " caused by: " + e.getMessage(), e);
        }
    }

    public final void a(int i) throws IOException {
        a(new byte[]{(byte) i});
    }

    public final void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    public final synchronized long a(long j) throws IOException {
        int iSkipBytes;
        if (this.d.get()) {
            throw new IOException("released!");
        }
        int i = (int) j;
        if (i == j) {
            iSkipBytes = this.c.skipBytes(i);
            this.b = this.c.getFilePointer();
        } else {
            throw new IOException("too large:".concat(String.valueOf(j)));
        }
        return iSkipBytes;
    }

    public final int b(byte[] bArr) throws IOException {
        return b(bArr, 0, bArr.length);
    }

    public final int b(byte[] bArr, int i, int i2) throws IOException {
        if (!this.d.get()) {
            if (bArr == null || i2 <= 0 || i < 0 || i >= bArr.length) {
                return 0;
            }
            if (i + i2 > bArr.length) {
                i2 = bArr.length - i;
            }
            synchronized (this) {
                long j = this.b;
                long j2 = this.f250a;
                if (j == j2) {
                    return -1;
                }
                if (((long) i2) + j > j2) {
                    i2 = (int) (j2 - j);
                }
                int i3 = this.c.read(bArr, i, i2);
                if (i3 == -1) {
                    return -1;
                }
                this.b += (long) i3;
                return i3;
            }
        }
        throw new IOException("released!");
    }

    public final int a(byte[] bArr, int i, int i2) throws IOException {
        if (!this.d.get()) {
            if (bArr == null || bArr.length == 0 || i2 <= 0 || i < 0 || i >= bArr.length) {
                return 0;
            }
            if (i + i2 > bArr.length) {
                i2 = bArr.length - i;
            }
            synchronized (this) {
                long j = this.b;
                long j2 = this.f250a;
                if (j == j2) {
                    return 0;
                }
                if (((long) i2) + j > j2) {
                    i2 = (int) (j2 - j);
                }
                this.c.write(bArr, i, i2);
                this.b += (long) i2;
                return i2;
            }
        }
        throw new IOException("released!");
    }
}
