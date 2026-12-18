package ff;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.ParsableByteArray;
import io.bidmachine.media3.extractor.ExtractorInput;
import io.bidmachine.media3.extractor.SniffFailure;
import io.bidmachine.media3.extractor.mp4.AtomSizeTooSmallSniffFailure;
import io.bidmachine.media3.extractor.mp4.IncorrectFragmentationSniffFailure;
import io.bidmachine.media3.extractor.mp4.NoDeclaredBrandSniffFailure;
import io.bidmachine.media3.extractor.mp4.UnsupportedBrandsSniffFailure;
import java.io.IOException;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class j {
    public static final int BRAND_HEIC = 1751476579;
    public static final int BRAND_QUICKTIME = 1903435808;
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    @Nullable
    public static SniffFailure sniffFragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, true, false);
    }

    @Nullable
    public static SniffFailure sniffUnfragmented(ExtractorInput extractorInput, boolean z) throws IOException {
        return sniffInternal(extractorInput, false, z);
    }

    private static boolean isCompatibleBrand(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : COMPATIBLE_BRANDS) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    private static SniffFailure sniffInternal(ExtractorInput extractorInput, boolean z, boolean z2) throws IOException {
        int i;
        int i2;
        boolean z3;
        int[] iArr;
        long length = extractorInput.getLength();
        long j = -1;
        long j2 = 4096;
        if (length != -1 && length <= 4096) {
            j2 = length;
        }
        int i3 = (int) j2;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i6 = 0;
        int i7 = 0;
        boolean z4 = false;
        while (true) {
            if (i7 < i3) {
                parsableByteArray.reset(8);
                if (extractorInput.peekFully(parsableByteArray.getData(), i6, 8, true)) {
                    long unsignedInt = parsableByteArray.readUnsignedInt();
                    int i8 = parsableByteArray.readInt();
                    int i9 = 16;
                    if (unsignedInt == 1) {
                        extractorInput.peekFully(parsableByteArray.getData(), 8, 8);
                        parsableByteArray.setLimit(16);
                        unsignedInt = parsableByteArray.readLong();
                    } else {
                        if (unsignedInt == 0) {
                            long length2 = extractorInput.getLength();
                            if (length2 != j) {
                                unsignedInt = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i9 = 8;
                    }
                    long j3 = unsignedInt;
                    long j4 = i9;
                    if (j3 < j4) {
                        return new AtomSizeTooSmallSniffFailure(i8, j3, i9);
                    }
                    i7 += i9;
                    if (i8 == 1836019574) {
                        i3 += (int) j3;
                        if (length != -1 && i3 > length) {
                            i3 = (int) length;
                        }
                    } else {
                        if (i8 == 1836019558 || i8 == 1836475768) {
                            i = 1;
                            break;
                        }
                        long j5 = length;
                        if (i8 == 1835295092) {
                            z4 = true;
                        }
                        if ((((long) i7) + j3) - j4 >= i3) {
                            i = 0;
                            break;
                        }
                        int i10 = (int) (j3 - j4);
                        i7 += i10;
                        if (i8 != 1718909296) {
                            i2 = 0;
                            if (i10 != 0) {
                                extractorInput.advancePeekPosition(i10);
                            }
                        } else {
                            if (i10 < 8) {
                                return new AtomSizeTooSmallSniffFailure(i8, i10, 8);
                            }
                            parsableByteArray.reset(i10);
                            i2 = 0;
                            extractorInput.peekFully(parsableByteArray.getData(), 0, i10);
                            int i11 = parsableByteArray.readInt();
                            if (isCompatibleBrand(i11, z2)) {
                                z4 = true;
                            }
                            parsableByteArray.skipBytes(4);
                            int iBytesLeft = parsableByteArray.bytesLeft() / 4;
                            if (!z4 && iBytesLeft > 0) {
                                iArr = new int[iBytesLeft];
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= iBytesLeft) {
                                        z3 = z4;
                                        break;
                                    }
                                    int i13 = parsableByteArray.readInt();
                                    iArr[i12] = i13;
                                    if (isCompatibleBrand(i13, z2)) {
                                        z3 = true;
                                        break;
                                    }
                                    i12++;
                                }
                            } else {
                                z3 = z4;
                                iArr = null;
                            }
                            if (!z3) {
                                return new UnsupportedBrandsSniffFailure(i11, iArr);
                            }
                            z4 = z3;
                        }
                        i6 = i2;
                        length = j5;
                    }
                    j = -1;
                }
            }
            i = i6;
            break;
        }
        if (!z4) {
            return NoDeclaredBrandSniffFailure.INSTANCE;
        }
        if ((z ? 1 : 0) != i) {
            return i != 0 ? IncorrectFragmentationSniffFailure.FILE_FRAGMENTED : IncorrectFragmentationSniffFailure.FILE_NOT_FRAGMENTED;
        }
        return null;
    }

    private j() {
    }
}
