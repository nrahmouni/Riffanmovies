package tm;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Program32Header.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class j extends e {
    public j(i iVar, d dVar, long j2) throws IOException {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (dVar.a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j4 = dVar.c + (j2 * ((long) dVar.e));
        this.a = iVar.n(byteBufferAllocate, j4);
        this.b = iVar.n(byteBufferAllocate, 4 + j4);
        this.c = iVar.n(byteBufferAllocate, 8 + j4);
        this.d = iVar.n(byteBufferAllocate, j4 + 20);
    }
}
