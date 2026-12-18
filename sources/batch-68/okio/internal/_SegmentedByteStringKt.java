package okio.internal;

import ih.s;
import jh.l;
import okio.Buffer;
import okio.ByteString;
import okio.Segment;
import okio.SegmentedByteString;
import okio._UtilKt;
import vh.q;
import wh.p;

/* JADX INFO: compiled from: -SegmentedByteString.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class _SegmentedByteStringKt {
    public static final boolean commonRangeEquals(SegmentedByteString segmentedByteString, int i, ByteString byteString, int i3, int i4) {
        p.g(segmentedByteString, "<this>");
        p.g(byteString, "other");
        if (i < 0 || i > segmentedByteString.size() - i4) {
            return false;
        }
        int i5 = i4 + i;
        int iSegment = segment(segmentedByteString, i);
        while (i < i5) {
            int i6 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i7 = segmentedByteString.getDirectory$okio()[iSegment] - i6;
            int i8 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i7 + i6) - i;
            if (!byteString.rangeEquals(i3, segmentedByteString.getSegments$okio()[iSegment], i8 + (i - i6), iMin)) {
                return false;
            }
            i3 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    public static final void forEachSegment(SegmentedByteString segmentedByteString, q<? super byte[], ? super Integer, ? super Integer, s> qVar) {
        p.g(segmentedByteString, "<this>");
        p.g(qVar, "action");
        int length = segmentedByteString.getSegments$okio().length;
        int i = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = segmentedByteString.getDirectory$okio()[length + i];
            int i5 = segmentedByteString.getDirectory$okio()[i];
            qVar.invoke(segmentedByteString.getSegments$okio()[i], Integer.valueOf(i4), Integer.valueOf(i5 - i3));
            i++;
            i3 = i5;
        }
    }

    public static final int binarySearch(int[] iArr, int i, int i3, int i4) {
        p.g(iArr, "<this>");
        int i5 = i4 - 1;
        while (i3 <= i5) {
            int i6 = (i3 + i5) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i) {
                i3 = i6 + 1;
            } else {
                if (i7 <= i) {
                    return i6;
                }
                i5 = i6 - 1;
            }
        }
        return (-i3) - 1;
    }

    public static final void commonCopyInto(SegmentedByteString segmentedByteString, int i, byte[] bArr, int i3, int i4) {
        p.g(segmentedByteString, "<this>");
        p.g(bArr, "target");
        long j2 = i4;
        _UtilKt.checkOffsetAndCount(segmentedByteString.size(), i, j2);
        _UtilKt.checkOffsetAndCount(bArr.length, i3, j2);
        int i5 = i4 + i;
        int iSegment = segment(segmentedByteString, i);
        while (i < i5) {
            int i6 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i7 = segmentedByteString.getDirectory$okio()[iSegment] - i6;
            int i8 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i7 + i6) - i;
            int i9 = i8 + (i - i6);
            l.e(segmentedByteString.getSegments$okio()[iSegment], bArr, i3, i9, i9 + iMin);
            i3 += iMin;
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(SegmentedByteString segmentedByteString, Object obj) {
        p.g(segmentedByteString, "<this>");
        if (obj == segmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == segmentedByteString.size() && segmentedByteString.rangeEquals(0, byteString, 0, segmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(SegmentedByteString segmentedByteString) {
        p.g(segmentedByteString, "<this>");
        return segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(SegmentedByteString segmentedByteString) {
        p.g(segmentedByteString, "<this>");
        int hashCode$okio = segmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = segmentedByteString.getSegments$okio().length;
        int i = 0;
        int i3 = 1;
        int i4 = 0;
        while (i < length) {
            int i5 = segmentedByteString.getDirectory$okio()[length + i];
            int i6 = segmentedByteString.getDirectory$okio()[i];
            byte[] bArr = segmentedByteString.getSegments$okio()[i];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i++;
            i4 = i6;
        }
        segmentedByteString.setHashCode$okio(i3);
        return i3;
    }

    public static final byte commonInternalGet(SegmentedByteString segmentedByteString, int i) {
        p.g(segmentedByteString, "<this>");
        _UtilKt.checkOffsetAndCount(segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length - 1], i, 1L);
        int iSegment = segment(segmentedByteString, i);
        return segmentedByteString.getSegments$okio()[iSegment][(i - (iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1])) + segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final ByteString commonSubstring(SegmentedByteString segmentedByteString, int i, int i3) {
        p.g(segmentedByteString, "<this>");
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(segmentedByteString, i3);
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex=" + i + " < 0").toString());
        }
        if (!(iResolveDefaultParameter <= segmentedByteString.size())) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + segmentedByteString.size() + ')').toString());
        }
        int i4 = iResolveDefaultParameter - i;
        if (!(i4 >= 0)) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i).toString());
        }
        if (i == 0 && iResolveDefaultParameter == segmentedByteString.size()) {
            return segmentedByteString;
        }
        if (i == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(segmentedByteString, i);
        int iSegment2 = segment(segmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) l.j(segmentedByteString.getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i5 = 0;
            int i6 = iSegment;
            while (true) {
                int i7 = i6 + 1;
                iArr[i5] = Math.min(segmentedByteString.getDirectory$okio()[i6] - i, i4);
                int i8 = i5 + 1;
                iArr[i5 + bArr.length] = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + i6];
                if (i6 == iSegment2) {
                    break;
                }
                i6 = i7;
                i5 = i8;
            }
        }
        int i9 = iSegment != 0 ? segmentedByteString.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i - i9);
        return new SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(SegmentedByteString segmentedByteString) {
        p.g(segmentedByteString, "<this>");
        byte[] bArr = new byte[segmentedByteString.size()];
        int length = segmentedByteString.getSegments$okio().length;
        int i = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            int i5 = segmentedByteString.getDirectory$okio()[length + i];
            int i6 = segmentedByteString.getDirectory$okio()[i];
            int i7 = i6 - i3;
            l.e(segmentedByteString.getSegments$okio()[i], bArr, i4, i5, i5 + i7);
            i4 += i7;
            i++;
            i3 = i6;
        }
        return bArr;
    }

    public static final void commonWrite(SegmentedByteString segmentedByteString, Buffer buffer, int i, int i3) {
        p.g(segmentedByteString, "<this>");
        p.g(buffer, "buffer");
        int i4 = i + i3;
        int iSegment = segment(segmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i6 = segmentedByteString.getDirectory$okio()[iSegment] - i5;
            int i7 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            int i8 = i7 + (i - i5);
            Segment segment = new Segment(segmentedByteString.getSegments$okio()[iSegment], i8, i8 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                p.d(segment2);
                Segment segment3 = segment2.prev;
                p.d(segment3);
                segment3.push(segment);
            }
            i += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i3));
    }

    public static final int segment(SegmentedByteString segmentedByteString, int i) {
        p.g(segmentedByteString, "<this>");
        int iBinarySearch = binarySearch(segmentedByteString.getDirectory$okio(), i + 1, 0, segmentedByteString.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(SegmentedByteString segmentedByteString, int i, int i3, q<? super byte[], ? super Integer, ? super Integer, s> qVar) {
        int iSegment = segment(segmentedByteString, i);
        while (i < i3) {
            int i4 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i5 = segmentedByteString.getDirectory$okio()[iSegment] - i4;
            int i6 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i3, i5 + i4) - i;
            qVar.invoke(segmentedByteString.getSegments$okio()[iSegment], Integer.valueOf(i6 + (i - i4)), Integer.valueOf(iMin));
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(SegmentedByteString segmentedByteString, int i, byte[] bArr, int i3, int i4) {
        p.g(segmentedByteString, "<this>");
        p.g(bArr, "other");
        if (i < 0 || i > segmentedByteString.size() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int i5 = i4 + i;
        int iSegment = segment(segmentedByteString, i);
        while (i < i5) {
            int i6 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i7 = segmentedByteString.getDirectory$okio()[iSegment] - i6;
            int i8 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i7 + i6) - i;
            if (!_UtilKt.arrayRangeEquals(segmentedByteString.getSegments$okio()[iSegment], i8 + (i - i6), bArr, i3, iMin)) {
                return false;
            }
            i3 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }
}
