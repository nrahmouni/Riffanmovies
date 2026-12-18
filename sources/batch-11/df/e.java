package df;

import io.bidmachine.media3.common.util.ParsableByteArray;
import io.bidmachine.media3.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final ParsableByteArray scratch = new ParsableByteArray(8);

    private long readUint(ExtractorInput extractorInput) throws IOException {
        int i = 0;
        extractorInput.peekFully(this.scratch.getData(), 0, 1);
        int i2 = this.scratch.getData()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i5 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i5++;
        }
        int i6 = i2 & (~i3);
        extractorInput.peekFully(this.scratch.getData(), 1, i5);
        while (i < i5) {
            i++;
            i6 = (this.scratch.getData()[i] & 255) + (i6 << 8);
        }
        this.peekLength += i5 + 1;
        return i6;
    }

    public boolean sniff(ExtractorInput extractorInput) throws IOException {
        long length = extractorInput.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i = (int) j;
        extractorInput.peekFully(this.scratch.getData(), 0, 4);
        long unsignedInt = this.scratch.readUnsignedInt();
        this.peekLength = 4;
        while (unsignedInt != 440786851) {
            int i2 = this.peekLength + 1;
            this.peekLength = i2;
            if (i2 == i) {
                return false;
            }
            extractorInput.peekFully(this.scratch.getData(), 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.scratch.getData()[0] & 255));
        }
        long uint = readUint(extractorInput);
        long j2 = this.peekLength;
        if (uint == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j2 + uint >= length) {
            return false;
        }
        while (true) {
            int i3 = this.peekLength;
            long j3 = j2 + uint;
            if (i3 < j3) {
                if (readUint(extractorInput) == Long.MIN_VALUE) {
                    return false;
                }
                long uint2 = readUint(extractorInput);
                if (uint2 < 0 || uint2 > 2147483647L) {
                    return false;
                }
                if (uint2 != 0) {
                    int i5 = (int) uint2;
                    extractorInput.advancePeekPosition(i5);
                    this.peekLength += i5;
                }
            } else {
                if (i3 != j3) {
                    return false;
                }
                return true;
            }
        }
    }
}
