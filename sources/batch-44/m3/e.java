package m3;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: DecoderInputBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e extends a {
    public final b a = new b();

    @Nullable
    public ByteBuffer b;
    public boolean c;
    public long d;

    @Nullable
    public ByteBuffer e;
    public final int f;

    public static e f() {
        return new e(0);
    }

    public final ByteBuffer a(int i) {
        int i2 = this.f;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.b;
        throw new IllegalStateException("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i + ")");
    }

    public void b(int i) {
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer == null) {
            this.b = a(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = this.b.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            return;
        }
        ByteBuffer byteBufferA = a(i2);
        byteBufferA.order(this.b.order());
        if (iPosition > 0) {
            this.b.flip();
            byteBufferA.put(this.b);
        }
        this.b = byteBufferA;
    }

    public final void c() {
        this.b.flip();
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
    }

    public final boolean d() {
        return getFlag(1073741824);
    }

    public final boolean e() {
        return this.b == null && this.f == 0;
    }

    public void g(int i) {
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.e = ByteBuffer.allocate(i);
        } else {
            this.e.clear();
        }
    }

    public e(int i) {
        this.f = i;
    }

    @Override // m3.a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.e;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.c = false;
    }
}
