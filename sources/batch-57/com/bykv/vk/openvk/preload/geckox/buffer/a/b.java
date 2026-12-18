package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: FileBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class b implements com.bykv.vk.openvk.preload.geckox.buffer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f249a;
    private AtomicBoolean b = new AtomicBoolean(false);
    private File c;

    public final void a() throws IOException {
        if (this.b.get()) {
            throw new IOException("released!");
        }
    }

    public final long b() throws IOException {
        return this.f249a.length();
    }

    public final int d() throws IOException {
        byte[] bArr = new byte[1];
        if (b(bArr) <= 0) {
            return -1;
        }
        return bArr[0];
    }

    public final void b(long j) throws IOException {
        if (this.b.get()) {
            throw new IOException("released!");
        }
        if (j < 0) {
            j = 0;
        }
        this.f249a.seek(j);
    }

    public final long c() throws IOException {
        if (this.b.get()) {
            throw new IOException("released!");
        }
        return this.f249a.getFilePointer();
    }

    public final void e() {
        if (this.b.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f249a);
    }

    public final File f() {
        return this.c;
    }

    public b(File file) throws IOException {
        this.c = file;
        file.getParentFile().mkdirs();
        try {
            this.f249a = new RandomAccessFile(file, "rw");
        } catch (Exception e) {
            CloseableUtils.close(this.f249a);
            throw new IOException("create raf mSwap failed! path: " + file.getAbsolutePath() + " caused by: " + e.getMessage(), e);
        }
    }

    public final void a(int i) throws IOException {
        a(new byte[]{(byte) i});
    }

    public final void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    public final synchronized long a(long j) throws IOException {
        int i;
        if (this.b.get()) {
            throw new IOException("released!");
        }
        i = (int) j;
        if (i == j) {
        } else {
            throw new IOException("too large:".concat(String.valueOf(j)));
        }
        return this.f249a.skipBytes(i);
    }

    public final int b(byte[] bArr) throws IOException {
        return b(bArr, 0, bArr.length);
    }

    public final int b(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (!this.b.get()) {
            if (bArr == null || i2 <= 0 || i < 0 || i >= bArr.length) {
                return 0;
            }
            if (i + i2 > bArr.length) {
                i2 = bArr.length - i;
            }
            synchronized (this) {
                i3 = this.f249a.read(bArr, i, i2);
            }
            return i3;
        }
        throw new IOException("released!");
    }

    public final int a(byte[] bArr, int i, int i2) throws IOException {
        if (!this.b.get()) {
            if (bArr == null || bArr.length == 0 || i2 <= 0 || i < 0 || i >= bArr.length) {
                return 0;
            }
            if (i + i2 > bArr.length) {
                i2 = bArr.length - i;
            }
            synchronized (this) {
                this.f249a.write(bArr, i, i2);
            }
            return i2;
        }
        throw new IOException("released!");
    }
}
