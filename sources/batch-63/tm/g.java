package tm;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Elf32Header.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f101j;

    @Override // tm.d
    public c a(long j2, int i) throws IOException {
        return new a(this.f101j, this, j2, i);
    }

    @Override // tm.d
    public e b(long j2) throws IOException {
        return new j(this.f101j, this, j2);
    }

    @Override // tm.d
    public f c(int i) throws IOException {
        return new l(this.f101j, this, i);
    }

    public g(boolean z, i iVar) throws IOException {
        ByteOrder byteOrder;
        this.a = z;
        this.f101j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (z) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.b = iVar.k(byteBufferAllocate, 16L);
        this.c = iVar.n(byteBufferAllocate, 28L);
        this.d = iVar.n(byteBufferAllocate, 32L);
        this.e = iVar.k(byteBufferAllocate, 42L);
        this.f = iVar.k(byteBufferAllocate, 44L);
        this.g = iVar.k(byteBufferAllocate, 46L);
        this.h = iVar.k(byteBufferAllocate, 48L);
        this.i = iVar.k(byteBufferAllocate, 50L);
    }
}
