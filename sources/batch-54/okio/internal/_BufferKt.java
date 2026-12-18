package okio.internal;

import java.io.EOFException;
import jh.l;
import okhttp3.internal.connection.RealConnection;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio._JvmPlatformKt;
import okio._UtilKt;
import wh.p;

/* JADX INFO: compiled from: -Buffer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class _BufferKt {
    private static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    public static final long commonIndexOf(Buffer buffer, byte b, long j4, long j5) {
        Segment segment;
        int i;
        p.g(buffer, "<this>");
        long size = 0;
        boolean z = false;
        if (0 <= j4 && j4 <= j5) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException(("size=" + buffer.size() + " fromIndex=" + j4 + " toIndex=" + j5).toString());
        }
        if (j5 > buffer.size()) {
            j5 = buffer.size();
        }
        long j6 = j5;
        if (j4 == j6 || (segment = buffer.head) == null) {
            return -1L;
        }
        if (buffer.size() - j4 < j4) {
            size = buffer.size();
            while (size > j4) {
                segment = segment.prev;
                p.d(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            loop1: while (true) {
                if (size >= j6) {
                    return -1L;
                }
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j6) - size);
                i = (int) ((((long) segment.pos) + j4) - size);
                while (i < iMin) {
                    if (bArr[i] == b) {
                        break loop1;
                    }
                    i++;
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                p.d(segment);
                j4 = size;
            }
        } else {
            while (true) {
                long j8 = ((long) (segment.limit - segment.pos)) + size;
                if (j8 > j4) {
                    break;
                }
                segment = segment.next;
                p.d(segment);
                size = j8;
            }
            loop4: while (true) {
                if (size >= j6) {
                    return -1L;
                }
                byte[] bArr2 = segment.data;
                int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j6) - size);
                i = (int) ((((long) segment.pos) + j4) - size);
                while (i < iMin2) {
                    if (bArr2[i] == b) {
                        break loop4;
                    }
                    i++;
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                p.d(segment);
                j4 = size;
            }
        }
        return ((long) (i - segment.pos)) + size;
    }

    public static final int commonRead(Buffer buffer, byte[] bArr) {
        p.g(buffer, "<this>");
        p.g(bArr, "sink");
        return buffer.read(bArr, 0, bArr.length);
    }

    public static final byte[] commonReadByteArray(Buffer buffer) {
        p.g(buffer, "<this>");
        return buffer.readByteArray(buffer.size());
    }

    public static final ByteString commonReadByteString(Buffer buffer) {
        p.g(buffer, "<this>");
        return buffer.readByteString(buffer.size());
    }

    public static final void commonReadFully(Buffer buffer, byte[] bArr) throws EOFException {
        p.g(buffer, "<this>");
        p.g(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int i2 = buffer.read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    public static final ByteString commonSnapshot(Buffer buffer) {
        p.g(buffer, "<this>");
        if (buffer.size() <= 2147483647L) {
            return buffer.snapshot((int) buffer.size());
        }
        throw new IllegalStateException(p.p("size > Int.MAX_VALUE: ", Long.valueOf(buffer.size())).toString());
    }

    public static final Buffer commonWrite(Buffer buffer, ByteString byteString, int i, int i2) {
        p.g(buffer, "<this>");
        p.g(byteString, "byteString");
        byteString.write$okio(buffer, i, i2);
        return buffer;
    }

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final void commonClear(Buffer buffer) {
        p.g(buffer, "<this>");
        buffer.skip(buffer.size());
    }

    public static final void commonClose(Buffer.UnsafeCursor unsafeCursor) {
        p.g(unsafeCursor, "<this>");
        if (!(unsafeCursor.buffer != null)) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        unsafeCursor.buffer = null;
        unsafeCursor.setSegment$okio(null);
        unsafeCursor.offset = -1L;
        unsafeCursor.data = null;
        unsafeCursor.start = -1;
        unsafeCursor.end = -1;
    }

    public static final long commonCompleteSegmentByteCount(Buffer buffer) {
        p.g(buffer, "<this>");
        long size = buffer.size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = buffer.head;
        p.d(segment);
        Segment segment2 = segment.prev;
        p.d(segment2);
        int i = segment2.limit;
        return (i >= 8192 || !segment2.owner) ? size : size - ((long) (i - segment2.pos));
    }

    public static final Buffer commonCopy(Buffer buffer) {
        p.g(buffer, "<this>");
        Buffer buffer2 = new Buffer();
        if (buffer.size() == 0) {
            return buffer2;
        }
        Segment segment = buffer.head;
        p.d(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer2.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            p.d(segment3);
            p.d(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer2.setSize$okio(buffer.size());
        return buffer2;
    }

    public static final Buffer commonCopyTo(Buffer buffer, Buffer buffer2, long j4, long j5) {
        p.g(buffer, "<this>");
        p.g(buffer2, "out");
        _UtilKt.checkOffsetAndCount(buffer.size(), j4, j5);
        if (j5 == 0) {
            return buffer;
        }
        buffer2.setSize$okio(buffer2.size() + j5);
        Segment segment = buffer.head;
        while (true) {
            p.d(segment);
            int i = segment.limit;
            int i2 = segment.pos;
            if (j4 < i - i2) {
                break;
            }
            j4 -= (long) (i - i2);
            segment = segment.next;
        }
        while (j5 > 0) {
            p.d(segment);
            Segment segmentSharedCopy = segment.sharedCopy();
            int i3 = segmentSharedCopy.pos + ((int) j4);
            segmentSharedCopy.pos = i3;
            segmentSharedCopy.limit = Math.min(i3 + ((int) j5), segmentSharedCopy.limit);
            Segment segment2 = buffer2.head;
            if (segment2 == null) {
                segmentSharedCopy.prev = segmentSharedCopy;
                segmentSharedCopy.next = segmentSharedCopy;
                buffer2.head = segmentSharedCopy;
            } else {
                p.d(segment2);
                Segment segment3 = segment2.prev;
                p.d(segment3);
                segment3.push(segmentSharedCopy);
            }
            j5 -= (long) (segmentSharedCopy.limit - segmentSharedCopy.pos);
            segment = segment.next;
            j4 = 0;
        }
        return buffer;
    }

    public static final boolean commonEquals(Buffer buffer, Object obj) {
        p.g(buffer, "<this>");
        if (buffer == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer2 = (Buffer) obj;
        if (buffer.size() != buffer2.size()) {
            return false;
        }
        if (buffer.size() == 0) {
            return true;
        }
        Segment segment = buffer.head;
        p.d(segment);
        Segment segment2 = buffer2.head;
        p.d(segment2);
        int i = segment.pos;
        int i2 = segment2.pos;
        long j4 = 0;
        while (j4 < buffer.size()) {
            long jMin = Math.min(segment.limit - i, segment2.limit - i2);
            if (0 < jMin) {
                long j5 = 0;
                while (true) {
                    j5++;
                    int i3 = i + 1;
                    int i4 = i2 + 1;
                    if (segment.data[i] != segment2.data[i2]) {
                        return false;
                    }
                    if (j5 >= jMin) {
                        i = i3;
                        i2 = i4;
                        break;
                    }
                    i = i3;
                    i2 = i4;
                }
            }
            if (i == segment.limit) {
                segment = segment.next;
                p.d(segment);
                i = segment.pos;
            }
            if (i2 == segment2.limit) {
                segment2 = segment2.next;
                p.d(segment2);
                i2 = segment2.pos;
            }
            j4 += jMin;
        }
        return true;
    }

    public static final long commonExpandBuffer(Buffer.UnsafeCursor unsafeCursor, int i) {
        p.g(unsafeCursor, "<this>");
        if (!(i > 0)) {
            throw new IllegalArgumentException(p.p("minByteCount <= 0: ", Integer.valueOf(i)).toString());
        }
        if (!(i <= 8192)) {
            throw new IllegalArgumentException(p.p("minByteCount > Segment.SIZE: ", Integer.valueOf(i)).toString());
        }
        Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString());
        }
        long size = buffer.size();
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
        int i2 = 8192 - segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = 8192;
        long j4 = i2;
        buffer.setSize$okio(size + j4);
        unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
        unsafeCursor.offset = size;
        unsafeCursor.data = segmentWritableSegment$okio.data;
        unsafeCursor.start = 8192 - i2;
        unsafeCursor.end = 8192;
        return j4;
    }

    public static final byte commonGet(Buffer buffer, long j4) {
        p.g(buffer, "<this>");
        _UtilKt.checkOffsetAndCount(buffer.size(), j4, 1L);
        Segment segment = buffer.head;
        if (segment == null) {
            p.d(null);
            throw null;
        }
        if (buffer.size() - j4 < j4) {
            long size = buffer.size();
            while (size > j4) {
                segment = segment.prev;
                p.d(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            p.d(segment);
            return segment.data[(int) ((((long) segment.pos) + j4) - size)];
        }
        long j5 = 0;
        while (true) {
            long j6 = ((long) (segment.limit - segment.pos)) + j5;
            if (j6 > j4) {
                p.d(segment);
                return segment.data[(int) ((((long) segment.pos) + j4) - j5)];
            }
            segment = segment.next;
            p.d(segment);
            j5 = j6;
        }
    }

    public static final int commonHashCode(Buffer buffer) {
        p.g(buffer, "<this>");
        Segment segment = buffer.head;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.limit;
            for (int i3 = segment.pos; i3 < i2; i3++) {
                i = (i * 31) + segment.data[i3];
            }
            segment = segment.next;
            p.d(segment);
        } while (segment != buffer.head);
        return i;
    }

    public static final long commonIndexOfElement(Buffer buffer, ByteString byteString, long j4) {
        int i;
        int i2;
        p.g(buffer, "<this>");
        p.g(byteString, "targetBytes");
        long size = 0;
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(p.p("fromIndex < 0: ", Long.valueOf(j4)).toString());
        }
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        if (buffer.size() - j4 < j4) {
            size = buffer.size();
            while (size > j4) {
                segment = segment.prev;
                p.d(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            if (byteString.size() == 2) {
                byte b = byteString.getByte(0);
                byte b2 = byteString.getByte(1);
                loop1: while (true) {
                    if (size < buffer.size()) {
                        byte[] bArr = segment.data;
                        i = (int) ((((long) segment.pos) + j4) - size);
                        int i3 = segment.limit;
                        while (i < i3) {
                            byte b3 = bArr[i];
                            if (b3 == b || b3 == b2) {
                                break loop1;
                            }
                            i++;
                        }
                        size += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        p.d(segment);
                        j4 = size;
                    }
                }
                i2 = segment.pos;
            } else {
                byte[] bArrInternalArray$okio = byteString.internalArray$okio();
                loop3: while (true) {
                    if (size < buffer.size()) {
                        byte[] bArr2 = segment.data;
                        i = (int) ((((long) segment.pos) + j4) - size);
                        int i4 = segment.limit;
                        while (i < i4) {
                            byte b4 = bArr2[i];
                            int length = bArrInternalArray$okio.length;
                            int i5 = 0;
                            while (i5 < length) {
                                byte b5 = bArrInternalArray$okio[i5];
                                i5++;
                                if (b4 == b5) {
                                    break loop3;
                                }
                            }
                            i++;
                        }
                        size += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        p.d(segment);
                        j4 = size;
                    }
                }
                i2 = segment.pos;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (segment.limit - segment.pos)) + size;
            if (j5 > j4) {
                break;
            }
            segment = segment.next;
            p.d(segment);
            size = j5;
        }
        if (byteString.size() == 2) {
            byte b6 = byteString.getByte(0);
            byte b7 = byteString.getByte(1);
            loop7: while (true) {
                if (size < buffer.size()) {
                    byte[] bArr3 = segment.data;
                    i = (int) ((((long) segment.pos) + j4) - size);
                    int i6 = segment.limit;
                    while (i < i6) {
                        byte b8 = bArr3[i];
                        if (b8 == b6 || b8 == b7) {
                            break loop7;
                        }
                        i++;
                    }
                    size += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    p.d(segment);
                    j4 = size;
                }
            }
            i2 = segment.pos;
        } else {
            byte[] bArrInternalArray$okio2 = byteString.internalArray$okio();
            loop9: while (true) {
                if (size < buffer.size()) {
                    byte[] bArr4 = segment.data;
                    i = (int) ((((long) segment.pos) + j4) - size);
                    int i7 = segment.limit;
                    while (i < i7) {
                        byte b9 = bArr4[i];
                        int length2 = bArrInternalArray$okio2.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            byte b10 = bArrInternalArray$okio2[i8];
                            i8++;
                            if (b9 == b10) {
                                break loop9;
                            }
                        }
                        i++;
                    }
                    size += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    p.d(segment);
                    j4 = size;
                }
            }
            i2 = segment.pos;
        }
        return -1L;
        return ((long) (i - i2)) + size;
    }

    public static final int commonNext(Buffer.UnsafeCursor unsafeCursor) {
        p.g(unsafeCursor, "<this>");
        long j4 = unsafeCursor.offset;
        Buffer buffer = unsafeCursor.buffer;
        p.d(buffer);
        if (!(j4 != buffer.size())) {
            throw new IllegalStateException("no more bytes".toString());
        }
        long j5 = unsafeCursor.offset;
        return unsafeCursor.seek(j5 == -1 ? 0L : j5 + ((long) (unsafeCursor.end - unsafeCursor.start)));
    }

    public static final boolean commonRangeEquals(Buffer buffer, long j4, ByteString byteString, int i, int i2) {
        p.g(buffer, "<this>");
        p.g(byteString, "bytes");
        if (j4 < 0 || i < 0 || i2 < 0 || buffer.size() - j4 < i2 || byteString.size() - i < i2) {
            return false;
        }
        if (i2 <= 0) {
            return true;
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (buffer.getByte(((long) i3) + j4) != byteString.getByte(i3 + i)) {
                return false;
            }
            if (i4 >= i2) {
                return true;
            }
            i3 = i4;
        }
    }

    public static final int commonRead(Buffer buffer, byte[] bArr, int i, int i2) {
        p.g(buffer, "<this>");
        p.g(bArr, "sink");
        _UtilKt.checkOffsetAndCount(bArr.length, i, i2);
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.limit - segment.pos);
        byte[] bArr2 = segment.data;
        int i3 = segment.pos;
        l.e(bArr2, bArr, i, i3, i3 + iMin);
        segment.pos += iMin;
        buffer.setSize$okio(buffer.size() - ((long) iMin));
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public static final long commonReadAll(Buffer buffer, Sink sink) {
        p.g(buffer, "<this>");
        p.g(sink, "sink");
        long size = buffer.size();
        if (size > 0) {
            sink.write(buffer, size);
        }
        return size;
    }

    public static final Buffer.UnsafeCursor commonReadAndWriteUnsafe(Buffer buffer, Buffer.UnsafeCursor unsafeCursor) {
        p.g(buffer, "<this>");
        p.g(unsafeCursor, "unsafeCursor");
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = _UtilKt.resolveDefaultParameter(unsafeCursor);
        if (!(unsafeCursorResolveDefaultParameter.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = true;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final byte commonReadByte(Buffer buffer) throws EOFException {
        p.g(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        p.d(segment);
        int i = segment.pos;
        int i2 = segment.limit;
        int i3 = i + 1;
        byte b = segment.data[i];
        buffer.setSize$okio(buffer.size() - 1);
        if (i3 == i2) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i3;
        }
        return b;
    }

    public static final byte[] commonReadByteArray(Buffer buffer, long j4) throws EOFException {
        p.g(buffer, "<this>");
        if (!(j4 >= 0 && j4 <= 2147483647L)) {
            throw new IllegalArgumentException(p.p("byteCount: ", Long.valueOf(j4)).toString());
        }
        if (buffer.size() < j4) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j4];
        buffer.readFully(bArr);
        return bArr;
    }

    public static final ByteString commonReadByteString(Buffer buffer, long j4) throws EOFException {
        p.g(buffer, "<this>");
        if (!(j4 >= 0 && j4 <= 2147483647L)) {
            throw new IllegalArgumentException(p.p("byteCount: ", Long.valueOf(j4)).toString());
        }
        if (buffer.size() < j4) {
            throw new EOFException();
        }
        if (j4 < 4096) {
            return new ByteString(buffer.readByteArray(j4));
        }
        ByteString byteStringSnapshot = buffer.snapshot((int) j4);
        buffer.skip(j4);
        return byteStringSnapshot;
    }

    public static final long commonReadDecimalLong(Buffer buffer) throws EOFException {
        p.g(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        long j4 = -7;
        int i = 0;
        long j5 = 0;
        boolean z = false;
        boolean z2 = false;
        do {
            Segment segment = buffer.head;
            p.d(segment);
            byte[] bArr = segment.data;
            int i2 = segment.pos;
            int i3 = segment.limit;
            while (i2 < i3) {
                byte b = bArr[i2];
                byte b2 = (byte) 48;
                if (b >= b2 && b <= ((byte) 57)) {
                    int i4 = b2 - b;
                    if (j5 < OVERFLOW_ZONE || (j5 == OVERFLOW_ZONE && i4 < j4)) {
                        Buffer bufferWriteByte = new Buffer().writeDecimalLong(j5).writeByte(b);
                        if (!z) {
                            bufferWriteByte.readByte();
                        }
                        throw new NumberFormatException(p.p("Number too large: ", bufferWriteByte.readUtf8()));
                    }
                    j5 = (j5 * 10) + ((long) i4);
                } else {
                    if (b != ((byte) 45) || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
            }
            if (i2 == i3) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i2;
            }
            if (z2) {
                break;
            }
        } while (buffer.head != null);
        buffer.setSize$okio(buffer.size() - ((long) i));
        if (i >= (z ? 2 : 1)) {
            return z ? j5 : -j5;
        }
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + _UtilKt.toHexString(buffer.getByte(0L)));
    }

    public static final long commonReadHexadecimalUnsignedLong(Buffer buffer) throws EOFException {
        int i;
        p.g(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j4 = 0;
        do {
            Segment segment = buffer.head;
            p.d(segment);
            byte[] bArr = segment.data;
            int i3 = segment.pos;
            int i4 = segment.limit;
            while (i3 < i4) {
                byte b = bArr[i3];
                byte b2 = (byte) 48;
                if (b < b2 || b > ((byte) 57)) {
                    byte b3 = (byte) 97;
                    if ((b < b3 || b > ((byte) 102)) && (b < (b3 = (byte) 65) || b > ((byte) 70))) {
                        if (i2 == 0) {
                            throw new NumberFormatException(p.p("Expected leading [0-9a-fA-F] character but was 0x", _UtilKt.toHexString(b)));
                        }
                        z = true;
                        break;
                    }
                    i = (b - b3) + 10;
                } else {
                    i = b - b2;
                }
                if (((-1152921504606846976L) & j4) != 0) {
                    throw new NumberFormatException(p.p("Number too large: ", new Buffer().writeHexadecimalUnsignedLong(j4).writeByte(b).readUtf8()));
                }
                j4 = (j4 << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i3;
            }
            if (z) {
                break;
            }
        } while (buffer.head != null);
        buffer.setSize$okio(buffer.size() - ((long) i2));
        return j4;
    }

    public static final int commonReadInt(Buffer buffer) throws EOFException {
        p.g(buffer, "<this>");
        if (buffer.size() < 4) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        p.d(segment);
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 4) {
            return (buffer.readByte() & 255) | ((buffer.readByte() & 255) << 24) | ((buffer.readByte() & 255) << 16) | ((buffer.readByte() & 255) << 8);
        }
        byte[] bArr = segment.data;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        buffer.setSize$okio(buffer.size() - 4);
        if (i8 == i2) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i8;
        }
        return i9;
    }

    public static final long commonReadLong(Buffer buffer) throws EOFException {
        p.g(buffer, "<this>");
        if (buffer.size() < 8) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        p.d(segment);
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 8) {
            return ((((long) buffer.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) buffer.readInt()));
        }
        byte[] bArr = segment.data;
        int i3 = i + 1;
        long j4 = (((long) bArr[i]) & 255) << 56;
        int i4 = i3 + 1;
        int i5 = i4 + 1;
        long j5 = j4 | ((((long) bArr[i3]) & 255) << 48) | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        int i7 = i6 + 1;
        long j6 = j5 | ((((long) bArr[i5]) & 255) << 32) | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j8 = j6 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        long j10 = j8 | ((((long) bArr[i8]) & 255) << 8);
        int i10 = i9 + 1;
        long j11 = j10 | (((long) bArr[i9]) & 255);
        buffer.setSize$okio(buffer.size() - 8);
        if (i10 == i2) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i10;
        }
        return j11;
    }

    public static final short commonReadShort(Buffer buffer) throws EOFException {
        p.g(buffer, "<this>");
        if (buffer.size() < 2) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        p.d(segment);
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 2) {
            return (short) ((buffer.readByte() & 255) | ((buffer.readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        buffer.setSize$okio(buffer.size() - 2);
        if (i4 == i2) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i4;
        }
        return (short) i5;
    }

    public static final Buffer.UnsafeCursor commonReadUnsafe(Buffer buffer, Buffer.UnsafeCursor unsafeCursor) {
        p.g(buffer, "<this>");
        p.g(unsafeCursor, "unsafeCursor");
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = _UtilKt.resolveDefaultParameter(unsafeCursor);
        if (!(unsafeCursorResolveDefaultParameter.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = false;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final String commonReadUtf8(Buffer buffer, long j4) throws EOFException {
        p.g(buffer, "<this>");
        if (!(j4 >= 0 && j4 <= 2147483647L)) {
            throw new IllegalArgumentException(p.p("byteCount: ", Long.valueOf(j4)).toString());
        }
        if (buffer.size() < j4) {
            throw new EOFException();
        }
        if (j4 == 0) {
            return "";
        }
        Segment segment = buffer.head;
        p.d(segment);
        int i = segment.pos;
        if (((long) i) + j4 > segment.limit) {
            return _Utf8Kt.commonToUtf8String$default(buffer.readByteArray(j4), 0, 0, 3, null);
        }
        int i2 = (int) j4;
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i, i + i2);
        segment.pos += i2;
        buffer.setSize$okio(buffer.size() - j4);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return strCommonToUtf8String;
    }

    public static final int commonReadUtf8CodePoint(Buffer buffer) throws EOFException {
        int i;
        int i2;
        int i3;
        p.g(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        byte b = buffer.getByte(0L);
        boolean z = false;
        if ((b & 128) == 0) {
            i = b & 127;
            i3 = 0;
            i2 = 1;
        } else if ((b & 224) == 192) {
            i = b & 31;
            i2 = 2;
            i3 = 128;
        } else if ((b & 240) == 224) {
            i = b & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((b & 248) != 240) {
                buffer.skip(1L);
                return 65533;
            }
            i = b & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j4 = i2;
        if (buffer.size() < j4) {
            throw new EOFException("size < " + i2 + ": " + buffer.size() + " (to read code point prefixed 0x" + _UtilKt.toHexString(b) + ')');
        }
        if (1 < i2) {
            int i4 = 1;
            while (true) {
                int i5 = i4 + 1;
                long j5 = i4;
                byte b2 = buffer.getByte(j5);
                if ((b2 & 192) != 128) {
                    buffer.skip(j5);
                    return 65533;
                }
                i = (i << 6) | (b2 & 63);
                if (i5 >= i2) {
                    break;
                }
                i4 = i5;
            }
        }
        buffer.skip(j4);
        if (i > 1114111) {
            return 65533;
        }
        if (55296 <= i && i <= 57343) {
            z = true;
        }
        if (!z && i >= i3) {
            return i;
        }
        return 65533;
    }

    public static final String commonReadUtf8Line(Buffer buffer) {
        p.g(buffer, "<this>");
        long jIndexOf = buffer.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (buffer.size() != 0) {
            return buffer.readUtf8(buffer.size());
        }
        return null;
    }

    public static final String commonReadUtf8LineStrict(Buffer buffer, long j4) throws EOFException {
        p.g(buffer, "<this>");
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(p.p("limit < 0: ", Long.valueOf(j4)).toString());
        }
        long j5 = j4 != Long.MAX_VALUE ? j4 + 1 : Long.MAX_VALUE;
        byte b = (byte) 10;
        long jIndexOf = buffer.indexOf(b, 0L, j5);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (j5 < buffer.size() && buffer.getByte(j5 - 1) == ((byte) 13) && buffer.getByte(j5) == b) {
            return readUtf8Line(buffer, j5);
        }
        Buffer buffer2 = new Buffer();
        buffer.copyTo(buffer2, 0L, Math.min(32, buffer.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.size(), j4) + " content=" + buffer2.readByteString().hex() + (char) 8230);
    }

    public static final long commonResizeBuffer(Buffer.UnsafeCursor unsafeCursor, long j4) {
        p.g(unsafeCursor, "<this>");
        Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
        long size = buffer.size();
        int i = 1;
        if (j4 <= size) {
            if (!(j4 >= 0)) {
                throw new IllegalArgumentException(p.p("newSize < 0: ", Long.valueOf(j4)).toString());
            }
            long j5 = size - j4;
            while (j5 > 0) {
                Segment segment = buffer.head;
                p.d(segment);
                Segment segment2 = segment.prev;
                p.d(segment2);
                int i2 = segment2.limit;
                long j6 = i2 - segment2.pos;
                if (j6 > j5) {
                    segment2.limit = i2 - ((int) j5);
                    break;
                }
                buffer.head = segment2.pop();
                SegmentPool.recycle(segment2);
                j5 -= j6;
            }
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j4;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
        } else if (j4 > size) {
            long j8 = j4 - size;
            boolean z = true;
            while (j8 > 0) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
                int iMin = (int) Math.min(j8, 8192 - segmentWritableSegment$okio.limit);
                segmentWritableSegment$okio.limit += iMin;
                j8 -= (long) iMin;
                if (z) {
                    unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
                    unsafeCursor.offset = size;
                    unsafeCursor.data = segmentWritableSegment$okio.data;
                    int i3 = segmentWritableSegment$okio.limit;
                    unsafeCursor.start = i3 - iMin;
                    unsafeCursor.end = i3;
                    z = false;
                }
                i = 1;
            }
        }
        buffer.setSize$okio(j4);
        return size;
    }

    public static final int commonSeek(Buffer.UnsafeCursor unsafeCursor, long j4) {
        Segment segmentPush;
        p.g(unsafeCursor, "<this>");
        Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (j4 < -1 || j4 > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + j4 + " > size=" + buffer.size());
        }
        if (j4 == -1 || j4 == buffer.size()) {
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j4;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
            return -1;
        }
        long j5 = 0;
        long size = buffer.size();
        Segment segment$okio = buffer.head;
        if (unsafeCursor.getSegment$okio() != null) {
            long j6 = unsafeCursor.offset;
            int i = unsafeCursor.start;
            Segment segment$okio2 = unsafeCursor.getSegment$okio();
            p.d(segment$okio2);
            long j8 = j6 - ((long) (i - segment$okio2.pos));
            if (j8 > j4) {
                segment$okio = unsafeCursor.getSegment$okio();
                size = j8;
                segmentPush = segment$okio;
            } else {
                segmentPush = unsafeCursor.getSegment$okio();
                j5 = j8;
            }
        } else {
            segmentPush = segment$okio;
        }
        if (size - j4 > j4 - j5) {
            while (true) {
                p.d(segmentPush);
                int i2 = segmentPush.limit;
                int i3 = segmentPush.pos;
                if (j4 < ((long) (i2 - i3)) + j5) {
                    break;
                }
                j5 += (long) (i2 - i3);
                segmentPush = segmentPush.next;
            }
        } else {
            while (size > j4) {
                p.d(segment$okio);
                segment$okio = segment$okio.prev;
                p.d(segment$okio);
                size -= (long) (segment$okio.limit - segment$okio.pos);
            }
            j5 = size;
            segmentPush = segment$okio;
        }
        if (unsafeCursor.readWrite) {
            p.d(segmentPush);
            if (segmentPush.shared) {
                Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                if (buffer.head == segmentPush) {
                    buffer.head = segmentUnsharedCopy;
                }
                segmentPush = segmentPush.push(segmentUnsharedCopy);
                Segment segment = segmentPush.prev;
                p.d(segment);
                segment.pop();
            }
        }
        unsafeCursor.setSegment$okio(segmentPush);
        unsafeCursor.offset = j4;
        p.d(segmentPush);
        unsafeCursor.data = segmentPush.data;
        int i4 = segmentPush.pos + ((int) (j4 - j5));
        unsafeCursor.start = i4;
        int i5 = segmentPush.limit;
        unsafeCursor.end = i5;
        return i5 - i4;
    }

    public static final int commonSelect(Buffer buffer, Options options) {
        p.g(buffer, "<this>");
        p.g(options, "options");
        int iSelectPrefix$default = selectPrefix$default(buffer, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        buffer.skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public static final void commonSkip(Buffer buffer, long j4) throws EOFException {
        p.g(buffer, "<this>");
        while (j4 > 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j4, segment.limit - segment.pos);
            long j5 = iMin;
            buffer.setSize$okio(buffer.size() - j5);
            j4 -= j5;
            int i = segment.pos + iMin;
            segment.pos = i;
            if (i == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public static final Segment commonWritableSegment(Buffer buffer, int i) {
        p.g(buffer, "<this>");
        if (!(i >= 1 && i <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        Segment segment = buffer.head;
        if (segment != null) {
            p.d(segment);
            Segment segment2 = segment.prev;
            p.d(segment2);
            return (segment2.limit + i > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        buffer.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    public static final Buffer commonWrite(Buffer buffer, byte[] bArr) {
        p.g(buffer, "<this>");
        p.g(bArr, "source");
        return buffer.write(bArr, 0, bArr.length);
    }

    public static /* synthetic */ Buffer commonWrite$default(Buffer buffer, ByteString byteString, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = byteString.size();
        }
        p.g(buffer, "<this>");
        p.g(byteString, "byteString");
        byteString.write$okio(buffer, i, i2);
        return buffer;
    }

    public static final long commonWriteAll(Buffer buffer, Source source) {
        p.g(buffer, "<this>");
        p.g(source, "source");
        long j4 = 0;
        while (true) {
            long j5 = source.read(buffer, 8192L);
            if (j5 == -1) {
                return j4;
            }
            j4 += j5;
        }
    }

    public static final Buffer commonWriteByte(Buffer buffer, int i) {
        p.g(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i2 + 1;
        bArr[i2] = (byte) i;
        buffer.setSize$okio(buffer.size() + 1);
        return buffer;
    }

    public static final Buffer commonWriteDecimalLong(Buffer buffer, long j4) {
        p.g(buffer, "<this>");
        if (j4 == 0) {
            return buffer.writeByte(48);
        }
        boolean z = false;
        int i = 1;
        if (j4 < 0) {
            j4 = -j4;
            if (j4 < 0) {
                return buffer.writeUtf8("-9223372036854775808");
            }
            z = true;
        }
        if (j4 < 100000000) {
            if (j4 < 10000) {
                if (j4 >= 100) {
                    i = j4 < 1000 ? 3 : 4;
                } else if (j4 >= 10) {
                    i = 2;
                }
            } else if (j4 < 1000000) {
                i = j4 < 100000 ? 5 : 6;
            } else {
                i = j4 < 10000000 ? 7 : 8;
            }
        } else if (j4 < 1000000000000L) {
            if (j4 < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                i = j4 < 1000000000 ? 9 : 10;
            } else {
                i = j4 < 100000000000L ? 11 : 12;
            }
        } else if (j4 < 1000000000000000L) {
            if (j4 < 10000000000000L) {
                i = 13;
            } else {
                i = j4 < 100000000000000L ? 14 : 15;
            }
        } else if (j4 < 100000000000000000L) {
            i = j4 < 10000000000000000L ? 16 : 17;
        } else {
            i = j4 < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit + i;
        while (j4 != 0) {
            long j5 = 10;
            i2--;
            bArr[i2] = getHEX_DIGIT_BYTES()[(int) (j4 % j5)];
            j4 /= j5;
        }
        if (z) {
            bArr[i2 - 1] = (byte) 45;
        }
        segmentWritableSegment$okio.limit += i;
        buffer.setSize$okio(buffer.size() + ((long) i));
        return buffer;
    }

    public static final Buffer commonWriteHexadecimalUnsignedLong(Buffer buffer, long j4) {
        p.g(buffer, "<this>");
        if (j4 == 0) {
            return buffer.writeByte(48);
        }
        long j5 = (j4 >>> 1) | j4;
        long j6 = j5 | (j5 >>> 2);
        long j8 = j6 | (j6 >>> 4);
        long j10 = j8 | (j8 >>> 8);
        long j11 = j10 | (j10 >>> 16);
        long j12 = j11 | (j11 >>> 32);
        long j13 = j12 - ((j12 >>> 1) & 6148914691236517205L);
        long j14 = ((j13 >>> 2) & 3689348814741910323L) + (j13 & 3689348814741910323L);
        long j15 = ((j14 >>> 4) + j14) & 1085102592571150095L;
        long j16 = j15 + (j15 >>> 8);
        long j17 = j16 + (j16 >>> 16);
        int i = (int) ((((j17 & 63) + ((j17 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = getHEX_DIGIT_BYTES()[(int) (15 & j4)];
            j4 >>>= 4;
        }
        segmentWritableSegment$okio.limit += i;
        buffer.setSize$okio(buffer.size() + ((long) i));
        return buffer;
    }

    public static final Buffer commonWriteInt(Buffer buffer, int i) {
        p.g(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        segmentWritableSegment$okio.limit = i5 + 1;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    public static final Buffer commonWriteLong(Buffer buffer, long j4) {
        p.g(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(8);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i = segmentWritableSegment$okio.limit;
        int i2 = i + 1;
        bArr[i] = (byte) ((j4 >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j4 >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j4 >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j4 >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j4 >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j4 >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j4 >>> 8) & 255);
        bArr[i8] = (byte) (j4 & 255);
        segmentWritableSegment$okio.limit = i8 + 1;
        buffer.setSize$okio(buffer.size() + 8);
        return buffer;
    }

    public static final Buffer commonWriteShort(Buffer buffer, int i) {
        p.g(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        segmentWritableSegment$okio.limit = i3 + 1;
        buffer.setSize$okio(buffer.size() + 2);
        return buffer;
    }

    public static final Buffer commonWriteUtf8(Buffer buffer, String str, int i, int i2) {
        char cCharAt;
        p.g(buffer, "<this>");
        p.g(str, "string");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(p.p("beginIndex < 0: ", Integer.valueOf(i)).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                byte[] bArr = segmentWritableSegment$okio.data;
                int i3 = segmentWritableSegment$okio.limit - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = segmentWritableSegment$okio.limit;
                int i6 = (i3 + i) - i5;
                segmentWritableSegment$okio.limit = i5 + i6;
                buffer.setSize$okio(buffer.size() + ((long) i6));
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(2);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i7 = segmentWritableSegment$okio2.limit;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio2.limit = i7 + 2;
                    buffer.setSize$okio(buffer.size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(3);
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    int i8 = segmentWritableSegment$okio3.limit;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio3.limit = i8 + 3;
                    buffer.setSize$okio(buffer.size() + 3);
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 <= 56319) {
                        if (56320 <= cCharAt3 && cCharAt3 <= 57343) {
                            int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                            Segment segmentWritableSegment$okio4 = buffer.writableSegment$okio(4);
                            byte[] bArr4 = segmentWritableSegment$okio4.data;
                            int i11 = segmentWritableSegment$okio4.limit;
                            bArr4[i11] = (byte) ((i10 >> 18) | 240);
                            bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                            bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                            bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                            segmentWritableSegment$okio4.limit = i11 + 4;
                            buffer.setSize$okio(buffer.size() + 4);
                            i += 2;
                        }
                    }
                    buffer.writeByte(63);
                    i = i9;
                }
                i++;
            }
        }
        return buffer;
    }

    public static final Buffer commonWriteUtf8CodePoint(Buffer buffer, int i) {
        p.g(buffer, "<this>");
        if (i < 128) {
            buffer.writeByte(i);
        } else if (i < 2048) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i2 = segmentWritableSegment$okio.limit;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            segmentWritableSegment$okio.limit = i2 + 2;
            buffer.setSize$okio(buffer.size() + 2);
        } else {
            boolean z = false;
            if (55296 <= i && i <= 57343) {
                z = true;
            }
            if (z) {
                buffer.writeByte(63);
            } else if (i < 65536) {
                Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(3);
                byte[] bArr2 = segmentWritableSegment$okio2.data;
                int i3 = segmentWritableSegment$okio2.limit;
                bArr2[i3] = (byte) ((i >> 12) | 224);
                bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
                bArr2[i3 + 2] = (byte) ((i & 63) | 128);
                segmentWritableSegment$okio2.limit = i3 + 3;
                buffer.setSize$okio(buffer.size() + 3);
            } else {
                if (i > 1114111) {
                    throw new IllegalArgumentException(p.p("Unexpected code point: 0x", _UtilKt.toHexString(i)));
                }
                Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(4);
                byte[] bArr3 = segmentWritableSegment$okio3.data;
                int i4 = segmentWritableSegment$okio3.limit;
                bArr3[i4] = (byte) ((i >> 18) | 240);
                bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
                bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
                bArr3[i4 + 3] = (byte) ((i & 63) | 128);
                segmentWritableSegment$okio3.limit = i4 + 4;
                buffer.setSize$okio(buffer.size() + 4);
            }
        }
        return buffer;
    }

    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static final boolean rangeEquals(Segment segment, int i, byte[] bArr, int i2, int i3) {
        p.g(segment, "segment");
        p.g(bArr, "bytes");
        int i4 = segment.limit;
        byte[] bArr2 = segment.data;
        while (i2 < i3) {
            if (i == i4) {
                segment = segment.next;
                p.d(segment);
                byte[] bArr3 = segment.data;
                bArr2 = bArr3;
                i = segment.pos;
                i4 = segment.limit;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String readUtf8Line(Buffer buffer, long j4) {
        p.g(buffer, "<this>");
        if (j4 > 0) {
            long j5 = j4 - 1;
            if (buffer.getByte(j5) == ((byte) 13)) {
                String utf8 = buffer.readUtf8(j5);
                buffer.skip(2L);
                return utf8;
            }
        }
        String utf9 = buffer.readUtf8(j4);
        buffer.skip(1L);
        return utf9;
    }

    public static final <T> T seek(Buffer buffer, long j4, vh.p<? super Segment, ? super Long, ? extends T> pVar) {
        p.g(buffer, "<this>");
        p.g(pVar, "lambda");
        Segment segment = buffer.head;
        if (segment == null) {
            return (T) pVar.invoke(null, -1L);
        }
        if (buffer.size() - j4 < j4) {
            long size = buffer.size();
            while (size > j4) {
                segment = segment.prev;
                p.d(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            return (T) pVar.invoke(segment, Long.valueOf(size));
        }
        long j5 = 0;
        while (true) {
            long j6 = ((long) (segment.limit - segment.pos)) + j5;
            if (j6 > j4) {
                return (T) pVar.invoke(segment, Long.valueOf(j5));
            }
            segment = segment.next;
            p.d(segment);
            j5 = j6;
        }
    }

    public static final int selectPrefix(Buffer buffer, Options options, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        Segment segment;
        p.g(buffer, "<this>");
        p.g(options, "options");
        Segment segment2 = buffer.head;
        if (segment2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = segment2.data;
        int i5 = segment2.pos;
        int i6 = segment2.limit;
        int[] trie$okio = options.getTrie$okio();
        Segment segment3 = segment2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = trie$okio[i8];
            int i11 = i9 + 1;
            int i12 = trie$okio[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (segment3 == null) {
                break;
            }
            if (i10 >= 0) {
                i = i5 + 1;
                int i13 = bArr[i5] & 255;
                int i14 = i11 + i10;
                while (i11 != i14) {
                    if (i13 == trie$okio[i11]) {
                        i2 = trie$okio[i11 + i10];
                        if (i == i6) {
                            segment3 = segment3.next;
                            p.d(segment3);
                            i = segment3.pos;
                            bArr = segment3.data;
                            i6 = segment3.limit;
                            if (segment3 == segment2) {
                                segment3 = null;
                            }
                        }
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i15 = i11 + (i10 * (-1));
            while (true) {
                int i16 = i5 + 1;
                int i17 = i11 + 1;
                if ((bArr[i5] & 255) != trie$okio[i11]) {
                    return i7;
                }
                boolean z2 = i17 == i15;
                if (i16 == i6) {
                    p.d(segment3);
                    Segment segment4 = segment3.next;
                    p.d(segment4);
                    i4 = segment4.pos;
                    byte[] bArr2 = segment4.data;
                    i3 = segment4.limit;
                    if (segment4 != segment2) {
                        segment = segment4;
                        bArr = bArr2;
                    } else {
                        if (!z2) {
                            break loop0;
                        }
                        bArr = bArr2;
                        segment = null;
                    }
                } else {
                    Segment segment5 = segment3;
                    i3 = i6;
                    i4 = i16;
                    segment = segment5;
                }
                if (z2) {
                    i2 = trie$okio[i17];
                    i = i4;
                    i6 = i3;
                    segment3 = segment;
                    break;
                }
                i5 = i4;
                i6 = i3;
                i11 = i17;
                segment3 = segment;
            }
            if (i2 >= 0) {
                return i2;
            }
            i8 = -i2;
            i5 = i;
        }
        if (z) {
            return -2;
        }
        return i7;
    }

    public static /* synthetic */ int selectPrefix$default(Buffer buffer, Options options, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return selectPrefix(buffer, options, z);
    }

    public static final Buffer commonWrite(Buffer buffer, byte[] bArr, int i, int i2) {
        p.g(buffer, "<this>");
        p.g(bArr, "source");
        long j4 = i2;
        _UtilKt.checkOffsetAndCount(bArr.length, i, j4);
        int i3 = i2 + i;
        while (i < i3) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            int iMin = Math.min(i3 - i, 8192 - segmentWritableSegment$okio.limit);
            int i4 = i + iMin;
            l.e(bArr, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i, i4);
            segmentWritableSegment$okio.limit += iMin;
            i = i4;
        }
        buffer.setSize$okio(buffer.size() + j4);
        return buffer;
    }

    public static final void commonReadFully(Buffer buffer, Buffer buffer2, long j4) throws EOFException {
        p.g(buffer, "<this>");
        p.g(buffer2, "sink");
        if (buffer.size() >= j4) {
            buffer2.write(buffer, j4);
        } else {
            buffer2.write(buffer, buffer.size());
            throw new EOFException();
        }
    }

    public static final ByteString commonSnapshot(Buffer buffer, int i) {
        p.g(buffer, "<this>");
        if (i == 0) {
            return ByteString.EMPTY;
        }
        _UtilKt.checkOffsetAndCount(buffer.size(), 0L, i);
        Segment segment = buffer.head;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            p.d(segment);
            int i5 = segment.limit;
            int i6 = segment.pos;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                segment = segment.next;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        Segment segment2 = buffer.head;
        int i7 = 0;
        while (i2 < i) {
            p.d(segment2);
            bArr[i7] = segment2.data;
            i2 += segment2.limit - segment2.pos;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = segment2.pos;
            segment2.shared = true;
            i7++;
            segment2 = segment2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public static final Buffer commonWrite(Buffer buffer, Source source, long j4) throws EOFException {
        p.g(buffer, "<this>");
        p.g(source, "source");
        while (j4 > 0) {
            long j5 = source.read(buffer, j4);
            if (j5 == -1) {
                throw new EOFException();
            }
            j4 -= j5;
        }
        return buffer;
    }

    public static final long commonRead(Buffer buffer, Buffer buffer2, long j4) {
        p.g(buffer, "<this>");
        p.g(buffer2, "sink");
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(p.p("byteCount < 0: ", Long.valueOf(j4)).toString());
        }
        if (buffer.size() == 0) {
            return -1L;
        }
        if (j4 > buffer.size()) {
            j4 = buffer.size();
        }
        buffer2.write(buffer, j4);
        return j4;
    }

    public static final void commonWrite(Buffer buffer, Buffer buffer2, long j4) {
        Segment segment;
        p.g(buffer, "<this>");
        p.g(buffer2, "source");
        if (buffer2 != buffer) {
            _UtilKt.checkOffsetAndCount(buffer2.size(), 0L, j4);
            while (j4 > 0) {
                Segment segment2 = buffer2.head;
                p.d(segment2);
                int i = segment2.limit;
                Segment segment3 = buffer2.head;
                p.d(segment3);
                if (j4 < i - segment3.pos) {
                    Segment segment4 = buffer.head;
                    if (segment4 != null) {
                        p.d(segment4);
                        segment = segment4.prev;
                    } else {
                        segment = null;
                    }
                    if (segment != null && segment.owner) {
                        if ((((long) segment.limit) + j4) - ((long) (segment.shared ? 0 : segment.pos)) <= 8192) {
                            Segment segment5 = buffer2.head;
                            p.d(segment5);
                            segment5.writeTo(segment, (int) j4);
                            buffer2.setSize$okio(buffer2.size() - j4);
                            buffer.setSize$okio(buffer.size() + j4);
                            return;
                        }
                    }
                    Segment segment6 = buffer2.head;
                    p.d(segment6);
                    buffer2.head = segment6.split((int) j4);
                }
                Segment segment7 = buffer2.head;
                p.d(segment7);
                long j5 = segment7.limit - segment7.pos;
                buffer2.head = segment7.pop();
                Segment segment8 = buffer.head;
                if (segment8 == null) {
                    buffer.head = segment7;
                    segment7.prev = segment7;
                    segment7.next = segment7;
                } else {
                    p.d(segment8);
                    Segment segment9 = segment8.prev;
                    p.d(segment9);
                    segment9.push(segment7).compact();
                }
                buffer2.setSize$okio(buffer2.size() - j5);
                buffer.setSize$okio(buffer.size() + j5);
                j4 -= j5;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    public static final long commonIndexOf(Buffer buffer, ByteString byteString, long j4) {
        long j5;
        Segment segment;
        int i;
        boolean z;
        p.g(buffer, "<this>");
        p.g(byteString, "bytes");
        boolean z2 = true;
        if (!(byteString.size() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        long j6 = 0;
        if (j4 >= 0) {
            Segment segment2 = buffer.head;
            long j8 = -1;
            if (segment2 == null) {
                return -1L;
            }
            if (buffer.size() - j4 < j4) {
                long size = buffer.size();
                while (size > j4) {
                    segment2 = segment2.prev;
                    p.d(segment2);
                    size -= (long) (segment2.limit - segment2.pos);
                }
                byte[] bArrInternalArray$okio = byteString.internalArray$okio();
                byte b = bArrInternalArray$okio[0];
                int size2 = byteString.size();
                long size3 = (buffer.size() - ((long) size2)) + 1;
                j5 = size;
                segment = segment2;
                long j10 = j4;
                loop1: while (true) {
                    if (j5 >= size3) {
                        return j8;
                    }
                    byte[] bArr = segment.data;
                    int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + size3) - j5);
                    i = (int) ((((long) segment.pos) + j10) - j5);
                    if (i < iMin) {
                        while (true) {
                            int i2 = i + 1;
                            if (bArr[i] == b && rangeEquals(segment, i2, bArrInternalArray$okio, 1, size2)) {
                                break loop1;
                            }
                            if (i2 >= iMin) {
                                break;
                            }
                            i = i2;
                        }
                    }
                    j5 += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    p.d(segment);
                    j10 = j5;
                    j8 = -1;
                }
            } else {
                while (true) {
                    long j11 = ((long) (segment2.limit - segment2.pos)) + j6;
                    if (j11 > j4) {
                        break;
                    }
                    segment2 = segment2.next;
                    p.d(segment2);
                    j6 = j11;
                    z2 = z2;
                }
                byte[] bArrInternalArray$okio2 = byteString.internalArray$okio();
                byte b2 = bArrInternalArray$okio2[0];
                int size4 = byteString.size();
                long size5 = (buffer.size() - ((long) size4)) + 1;
                j5 = j6;
                Segment segment3 = segment2;
                long j12 = j4;
                loop4: while (true) {
                    if (j5 >= size5) {
                        return -1L;
                    }
                    byte[] bArr2 = segment3.data;
                    int iMin2 = (int) Math.min(segment3.limit, (((long) segment3.pos) + size5) - j5);
                    segment = segment3;
                    i = (int) ((((long) segment.pos) + j12) - j5);
                    if (i < iMin2) {
                        while (true) {
                            int i3 = i + 1;
                            if (bArr2[i] == b2) {
                                z = true;
                                if (rangeEquals(segment, i3, bArrInternalArray$okio2, 1, size4)) {
                                    break loop4;
                                }
                            } else {
                                z = true;
                            }
                            if (i3 >= iMin2) {
                                break;
                            }
                            i = i3;
                        }
                    } else {
                        z = true;
                    }
                    j5 += (long) (segment.limit - segment.pos);
                    segment3 = segment.next;
                    p.d(segment3);
                    j12 = j5;
                }
            }
            return ((long) (i - segment.pos)) + j5;
        }
        throw new IllegalArgumentException(p.p("fromIndex < 0: ", Long.valueOf(j4)).toString());
    }
}
