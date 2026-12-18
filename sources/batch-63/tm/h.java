package tm;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Elf64Header.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class h extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f102j;

    @Override // tm.d
    public c a(long j2, int i) throws IOException {
        return new b(this.f102j, this, j2, i);
    }

    @Override // tm.d
    public e b(long j2) throws IOException {
        return new k(this.f102j, this, j2);
    }

    @Override // tm.d
    public f c(int i) throws IOException {
        return new m(this.f102j, this, i);
    }

    public h(boolean z, i iVar) throws IOException {
        ByteOrder byteOrder;
        this.a = z;
        this.f102j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (z) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.b = iVar.k(byteBufferAllocate, 16L);
        this.c = iVar.l(byteBufferAllocate, 32L);
        this.d = iVar.l(byteBufferAllocate, 40L);
        this.e = iVar.k(byteBufferAllocate, 54L);
        this.f = iVar.k(byteBufferAllocate, 56L);
        this.g = iVar.k(byteBufferAllocate, 58L);
        this.h = iVar.k(byteBufferAllocate, 60L);
        this.i = iVar.k(byteBufferAllocate, 62L);
    }
}
