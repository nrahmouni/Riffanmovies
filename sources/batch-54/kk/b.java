package kk;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: DirectNIOBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b extends ik.a implements d {
    public static final vk.c r = vk.b.a(b.class);
    public final ByteBuffer m;
    public ReadableByteChannel n;
    public InputStream o;
    public WritableByteChannel p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public OutputStream f18q;

    public b(int i) {
        super(2, false);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        this.m = byteBufferAllocateDirect;
        byteBufferAllocateDirect.position(0);
        byteBufferAllocateDirect.limit(byteBufferAllocateDirect.capacity());
    }

    public byte[] S() {
        return null;
    }

    public int F(int i, byte[] bArr, int i2, int i3) {
        if ((i + i3 > b0() && (i3 = b0() - i) == 0) || i3 < 0) {
            return -1;
        }
        try {
            this.m.position(i);
            this.m.get(bArr, i2, i3);
            return i3;
        } finally {
            this.m.position(0);
        }
    }

    public int G(InputStream inputStream, int i) throws IOException {
        ReadableByteChannel readableByteChannel = this.n;
        if (readableByteChannel == null || !readableByteChannel.isOpen() || inputStream != this.o) {
            this.n = Channels.newChannel(inputStream);
            this.o = inputStream;
        }
        if (i < 0 || i > H()) {
            i = H();
        }
        int iP = P();
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        do {
            try {
                if (i3 >= i) {
                    break;
                }
                try {
                    this.m.position(iP);
                    this.m.limit(iP + i2);
                    i5 = this.n.read(this.m);
                    if (i5 < 0) {
                        this.n = null;
                        this.o = inputStream;
                        break;
                    }
                    if (i5 > 0) {
                        iP += i5;
                        i3 += i5;
                        i2 -= i5;
                        T(iP);
                        i4 = 0;
                    } else {
                        int i6 = i4 + 1;
                        if (i4 > 1) {
                            break;
                        }
                        i4 = i6;
                    }
                } catch (IOException e) {
                    this.n = null;
                    this.o = inputStream;
                    throw e;
                }
            } catch (Throwable th) {
                ReadableByteChannel readableByteChannel2 = this.n;
                if (readableByteChannel2 != null && !readableByteChannel2.isOpen()) {
                    this.n = null;
                    this.o = inputStream;
                }
                this.m.position(0);
                ByteBuffer byteBuffer = this.m;
                byteBuffer.limit(byteBuffer.capacity());
                throw th;
            }
        } while (inputStream.available() > 0);
        if (i5 >= 0 || i3 != 0) {
            ReadableByteChannel readableByteChannel3 = this.n;
            if (readableByteChannel3 != null && !readableByteChannel3.isOpen()) {
                this.n = null;
                this.o = inputStream;
            }
            this.m.position(0);
            ByteBuffer byteBuffer2 = this.m;
            byteBuffer2.limit(byteBuffer2.capacity());
            return i3;
        }
        ReadableByteChannel readableByteChannel4 = this.n;
        if (readableByteChannel4 != null && !readableByteChannel4.isOpen()) {
            this.n = null;
            this.o = inputStream;
        }
        this.m.position(0);
        ByteBuffer byteBuffer3 = this.m;
        byteBuffer3.limit(byteBuffer3.capacity());
        return -1;
    }

    public byte N(int i) {
        return this.m.get(i);
    }

    @Override // kk.d
    public ByteBuffer W() {
        return this.m;
    }

    public int b0() {
        return this.m.capacity();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        int iWrite;
        WritableByteChannel writableByteChannel2 = this.p;
        if (writableByteChannel2 == null || !writableByteChannel2.isOpen() || outputStream != this.f18q) {
            this.p = Channels.newChannel(outputStream);
            this.f18q = outputStream;
        }
        synchronized (this.m) {
            loop0: while (true) {
                int i = 0;
                while (true) {
                    try {
                        try {
                            if (!hasContent() || !this.p.isOpen()) {
                                break loop0;
                            }
                            this.m.position(getIndex());
                            this.m.limit(P());
                            iWrite = this.p.write(this.m);
                            if (iWrite < 0) {
                                break loop0;
                            }
                            if (iWrite > 0) {
                                break;
                            }
                            int i2 = i + 1;
                            if (i > 1) {
                                break loop0;
                            } else {
                                i = i2;
                            }
                            writableByteChannel = this.p;
                            if (writableByteChannel != null && !writableByteChannel.isOpen()) {
                                this.p = null;
                                this.f18q = null;
                            }
                            this.m.position(0);
                            ByteBuffer byteBuffer = this.m;
                            byteBuffer.limit(byteBuffer.capacity());
                            throw th;
                        } catch (IOException e) {
                            this.p = null;
                            this.f18q = null;
                            throw e;
                        }
                    } catch (Throwable th) {
                        writableByteChannel = this.p;
                        if (writableByteChannel != null) {
                            this.p = null;
                            this.f18q = null;
                        }
                        this.m.position(0);
                        ByteBuffer byteBuffer2 = this.m;
                        byteBuffer2.limit(byteBuffer2.capacity());
                        throw th;
                    }
                }
                skip(iWrite);
            }
            WritableByteChannel writableByteChannel3 = this.p;
            if (writableByteChannel3 != null && !writableByteChannel3.isOpen()) {
                this.p = null;
                this.f18q = null;
            }
            this.m.position(0);
            ByteBuffer byteBuffer3 = this.m;
            byteBuffer3.limit(byteBuffer3.capacity());
        }
    }

    public void E(int i, byte b) {
        if (!isReadOnly()) {
            if (i >= 0) {
                if (i <= b0()) {
                    this.m.put(i, b);
                    return;
                }
                throw new IllegalArgumentException("index>capacity(): " + i + ">" + b0());
            }
            throw new IllegalArgumentException("index<0: " + i + "<0");
        }
        throw new IllegalStateException("READONLY");
    }

    public int J(int i, byte[] bArr, int i2, int i3) {
        if (!isReadOnly()) {
            if (i >= 0) {
                if (i + i3 > b0() && (i3 = b0() - i) < 0) {
                    throw new IllegalArgumentException("index>capacity(): " + i + ">" + b0());
                }
                try {
                    this.m.position(i);
                    int iRemaining = this.m.remaining();
                    if (i3 > iRemaining) {
                        i3 = iRemaining;
                    }
                    if (i3 > 0) {
                        this.m.put(bArr, i2, i3);
                    }
                    return i3;
                } finally {
                    this.m.position(0);
                }
            }
            throw new IllegalArgumentException("index<0: " + i + "<0");
        }
        throw new IllegalStateException("READONLY");
    }

    public int a0(int i, ik.d dVar) {
        if (!isReadOnly()) {
            byte[] bArrS = dVar.S();
            if (bArrS != null) {
                return J(i, bArrS, dVar.getIndex(), dVar.length());
            }
            ik.d dVarBuffer = dVar.buffer();
            if (dVarBuffer instanceof b) {
                ByteBuffer byteBufferDuplicate = ((b) dVarBuffer).m;
                ByteBuffer byteBuffer = this.m;
                if (byteBufferDuplicate == byteBuffer) {
                    byteBufferDuplicate = byteBuffer.duplicate();
                }
                try {
                    this.m.position(i);
                    int iRemaining = this.m.remaining();
                    int length = dVar.length();
                    if (length <= iRemaining) {
                        iRemaining = length;
                    }
                    byteBufferDuplicate.position(dVar.getIndex());
                    byteBufferDuplicate.limit(dVar.getIndex() + iRemaining);
                    this.m.put(byteBufferDuplicate);
                    return iRemaining;
                } finally {
                    this.m.position(0);
                    byteBufferDuplicate.limit(byteBufferDuplicate.capacity());
                    byteBufferDuplicate.position(0);
                }
            }
            return super.a0(i, dVar);
        }
        throw new IllegalStateException("READONLY");
    }

    public b(ByteBuffer byteBuffer, boolean z) {
        super(z ? 0 : 2, false);
        if (byteBuffer.isDirect()) {
            this.m = byteBuffer;
            e0(byteBuffer.position());
            T(byteBuffer.limit());
            return;
        }
        throw new IllegalArgumentException();
    }
}
