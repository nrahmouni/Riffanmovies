package kk;

import ik.h;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: IndirectNIOBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c extends h implements d {
    public final ByteBuffer o;

    public c(int i) {
        super(i, 2, false);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(((h) this).m);
        this.o = byteBufferWrap;
        byteBufferWrap.position(0);
        byteBufferWrap.limit(byteBufferWrap.capacity());
    }

    @Override // kk.d
    public ByteBuffer W() {
        return this.o;
    }

    public c(ByteBuffer byteBuffer, boolean z) {
        super(byteBuffer.array(), 0, 0, z ? 0 : 2, false);
        if (!byteBuffer.isDirect()) {
            this.o = byteBuffer;
            ((ik.a) this).c = byteBuffer.position();
            ((ik.a) this).d = byteBuffer.limit();
            byteBuffer.position(0);
            byteBuffer.limit(byteBuffer.capacity());
            return;
        }
        throw new IllegalArgumentException();
    }
}
