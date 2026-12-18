package kk;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: RandomAccessFileBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class e extends ik.a {
    public final RandomAccessFile m;
    public final FileChannel n;
    public final int o;

    public byte[] S() {
        return null;
    }

    public void E(int i, byte b) {
        synchronized (this.m) {
            try {
                try {
                    this.m.seek(i);
                    this.m.writeByte(b);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int F(int i, byte[] bArr, int i2, int i3) {
        int i4;
        synchronized (this.m) {
            try {
                try {
                    this.m.seek(i);
                    i4 = this.m.read(bArr, i2, i3);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i4;
    }

    public int J(int i, byte[] bArr, int i2, int i3) {
        synchronized (this.m) {
            try {
                try {
                    this.m.seek(i);
                    this.m.write(bArr, i2, i3);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i3;
    }

    public byte N(int i) {
        byte b;
        synchronized (this.m) {
            try {
                try {
                    this.m.seek(i);
                    b = this.m.readByte();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    public int b0() {
        return this.o;
    }

    public void clear() {
        try {
            synchronized (this.m) {
                super.clear();
                this.m.setLength(0L);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public int d(WritableByteChannel writableByteChannel, int i, int i2) throws IOException {
        int iTransferTo;
        synchronized (this.m) {
            iTransferTo = (int) this.n.transferTo(i, i2, writableByteChannel);
        }
        return iTransferTo;
    }

    public byte peek() {
        byte b;
        synchronized (this.m) {
            try {
                try {
                    if (((ik.a) this).c != this.m.getFilePointer()) {
                        this.m.seek(((ik.a) this).c);
                    }
                    b = this.m.readByte();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }
}
