package io.bidmachine.media3.extractor;

import io.bidmachine.media3.common.DataReader;
import io.bidmachine.media3.common.MediaLibraryInfo;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public final class DefaultExtractorInput implements ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final DataReader dataReader;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final long streamLength;
    private byte[] peekBuffer = new byte[PEEK_MIN_FREE_SPACE_AFTER_RESIZE];
    private final byte[] scratchSpace = new byte[SCRATCH_SPACE_SIZE];

    private void commitBytesRead(int i2) {
        if (i2 != -1) {
            this.position += (long) i2;
        }
    }

    public boolean advancePeekPosition(int i2, boolean z) throws IOException {
        ensureSpaceForPeek(i2);
        int fromUpstream = this.peekBufferLength - this.peekBufferPosition;
        while (fromUpstream < i2) {
            fromUpstream = readFromUpstream(this.peekBuffer, this.peekBufferPosition, i2, fromUpstream, z);
            if (fromUpstream == -1) {
                return false;
            }
            this.peekBufferLength = this.peekBufferPosition + fromUpstream;
        }
        this.peekBufferPosition += i2;
        return true;
    }

    public boolean peekFully(byte[] bArr, int i2, int i4, boolean z) throws IOException {
        if (!advancePeekPosition(i4, z)) {
            return false;
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - i4, bArr, i2, i4);
        return true;
    }

    public boolean readFully(byte[] bArr, int i2, int i4, boolean z) throws IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i2, i4);
        while (fromPeekBuffer < i4 && fromPeekBuffer != -1) {
            fromPeekBuffer = readFromUpstream(bArr, i2, i4, fromPeekBuffer, z);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer != -1;
    }

    public void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    public boolean skipFully(int i2, boolean z) throws IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i2);
        while (iSkipFromPeekBuffer < i2 && iSkipFromPeekBuffer != -1) {
            iSkipFromPeekBuffer = readFromUpstream(this.scratchSpace, -iSkipFromPeekBuffer, Math.min(i2, this.scratchSpace.length + iSkipFromPeekBuffer), iSkipFromPeekBuffer, z);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer != -1;
    }

    static {
        MediaLibraryInfo.registerModule("media3.extractor");
    }

    private void ensureSpaceForPeek(int i2) {
        int i4 = this.peekBufferPosition + i2;
        byte[] bArr = this.peekBuffer;
        if (i4 > bArr.length) {
            this.peekBuffer = Arrays.copyOf(this.peekBuffer, Util.constrainValue(bArr.length * 2, PEEK_MIN_FREE_SPACE_AFTER_RESIZE + i4, i4 + PEEK_MAX_FREE_SPACE));
        }
    }

    private int readFromPeekBuffer(byte[] bArr, int i2, int i4) {
        int i5 = this.peekBufferLength;
        if (i5 == 0) {
            return 0;
        }
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.peekBuffer, 0, bArr, i2, iMin);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private int skipFromPeekBuffer(int i2) {
        int iMin = Math.min(this.peekBufferLength, i2);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private void updatePeekBuffer(int i2) {
        int i4 = this.peekBufferLength - i2;
        this.peekBufferLength = i4;
        this.peekBufferPosition = 0;
        byte[] bArr = this.peekBuffer;
        byte[] bArr2 = i4 < bArr.length - PEEK_MAX_FREE_SPACE ? new byte[PEEK_MIN_FREE_SPACE_AFTER_RESIZE + i4] : bArr;
        System.arraycopy(bArr, i2, bArr2, 0, i4);
        this.peekBuffer = bArr2;
    }

    public long getLength() {
        return this.streamLength;
    }

    public long getPeekPosition() {
        return this.position + ((long) this.peekBufferPosition);
    }

    public long getPosition() {
        return this.position;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    public <E extends Throwable> void setRetryPosition(long j, E e3) throws Throwable {
        Assertions.checkArgument(j >= 0);
        this.position = j;
        throw e3;
    }

    public DefaultExtractorInput(DataReader dataReader, long j, long j2) {
        this.dataReader = dataReader;
        this.position = j;
        this.streamLength = j2;
    }

    private int readFromUpstream(byte[] bArr, int i2, int i4, int i5, boolean z) throws IOException {
        if (!Thread.interrupted()) {
            int i7 = this.dataReader.read(bArr, i2 + i5, i4 - i5);
            if (i7 == -1) {
                if (i5 == 0 && z) {
                    return -1;
                }
                throw new EOFException();
            }
            return i5 + i7;
        }
        throw new InterruptedIOException();
    }

    public int peek(byte[] bArr, int i2, int i4) throws IOException {
        int iMin;
        ensureSpaceForPeek(i4);
        int i5 = this.peekBufferLength;
        int i7 = this.peekBufferPosition;
        int i8 = i5 - i7;
        if (i8 == 0) {
            iMin = readFromUpstream(this.peekBuffer, i7, i4, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.peekBufferLength += iMin;
        } else {
            iMin = Math.min(i4, i8);
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition, bArr, i2, iMin);
        this.peekBufferPosition += iMin;
        return iMin;
    }

    public void peekFully(byte[] bArr, int i2, int i4) throws IOException {
        peekFully(bArr, i2, i4, false);
    }

    @Override // io.bidmachine.media3.common.DataReader
    public int read(byte[] bArr, int i2, int i4) throws IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i2, i4);
        if (fromPeekBuffer == 0) {
            fromPeekBuffer = readFromUpstream(bArr, i2, i4, 0, true);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer;
    }

    public int skip(int i2) throws IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i2);
        if (iSkipFromPeekBuffer == 0) {
            byte[] bArr = this.scratchSpace;
            iSkipFromPeekBuffer = readFromUpstream(bArr, 0, Math.min(i2, bArr.length), 0, true);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer;
    }

    public void readFully(byte[] bArr, int i2, int i4) throws IOException {
        readFully(bArr, i2, i4, false);
    }

    public void skipFully(int i2) throws IOException {
        skipFully(i2, false);
    }

    public void advancePeekPosition(int i2) throws IOException {
        advancePeekPosition(i2, false);
    }
}
