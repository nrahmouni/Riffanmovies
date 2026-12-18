package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class DefaultExtractorInput implements ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final DataSource dataSource;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final long streamLength;
    private byte[] peekBuffer = new byte[PEEK_MIN_FREE_SPACE_AFTER_RESIZE];
    private final byte[] scratchSpace = new byte[SCRATCH_SPACE_SIZE];

    private void commitBytesRead(int i) {
        if (i != -1) {
            this.position += (long) i;
        }
    }

    public boolean advancePeekPosition(int i, boolean z) throws InterruptedException, IOException {
        ensureSpaceForPeek(i);
        int iMin = Math.min(this.peekBufferLength - this.peekBufferPosition, i);
        while (iMin < i) {
            iMin = readFromDataSource(this.peekBuffer, this.peekBufferPosition, i, iMin, z);
            if (iMin == -1) {
                return false;
            }
        }
        int i3 = this.peekBufferPosition + i;
        this.peekBufferPosition = i3;
        this.peekBufferLength = Math.max(this.peekBufferLength, i3);
        return true;
    }

    public boolean peekFully(byte[] bArr, int i, int i3, boolean z) throws InterruptedException, IOException {
        if (!advancePeekPosition(i3, z)) {
            return false;
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - i3, bArr, i, i3);
        return true;
    }

    public boolean readFully(byte[] bArr, int i, int i3, boolean z) throws InterruptedException, IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i, i3);
        while (fromPeekBuffer < i3 && fromPeekBuffer != -1) {
            fromPeekBuffer = readFromDataSource(bArr, i, i3, fromPeekBuffer, z);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer != -1;
    }

    public void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    public boolean skipFully(int i, boolean z) throws InterruptedException, IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i);
        while (iSkipFromPeekBuffer < i && iSkipFromPeekBuffer != -1) {
            iSkipFromPeekBuffer = readFromDataSource(this.scratchSpace, -iSkipFromPeekBuffer, Math.min(i, this.scratchSpace.length + iSkipFromPeekBuffer), iSkipFromPeekBuffer, z);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer != -1;
    }

    private void ensureSpaceForPeek(int i) {
        int i3 = this.peekBufferPosition + i;
        byte[] bArr = this.peekBuffer;
        if (i3 > bArr.length) {
            this.peekBuffer = Arrays.copyOf(this.peekBuffer, Util.constrainValue(bArr.length * 2, PEEK_MIN_FREE_SPACE_AFTER_RESIZE + i3, i3 + PEEK_MAX_FREE_SPACE));
        }
    }

    private int readFromPeekBuffer(byte[] bArr, int i, int i3) {
        int i4 = this.peekBufferLength;
        if (i4 == 0) {
            return 0;
        }
        int iMin = Math.min(i4, i3);
        System.arraycopy(this.peekBuffer, 0, bArr, i, iMin);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private int skipFromPeekBuffer(int i) {
        int iMin = Math.min(this.peekBufferLength, i);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private void updatePeekBuffer(int i) {
        int i3 = this.peekBufferLength - i;
        this.peekBufferLength = i3;
        this.peekBufferPosition = 0;
        byte[] bArr = this.peekBuffer;
        byte[] bArr2 = i3 < bArr.length - PEEK_MAX_FREE_SPACE ? new byte[PEEK_MIN_FREE_SPACE_AFTER_RESIZE + i3] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i3);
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
    public <E extends Throwable> void setRetryPosition(long j2, E e) throws Throwable {
        Assertions.checkArgument(j2 >= 0);
        this.position = j2;
        throw e;
    }

    public DefaultExtractorInput(DataSource dataSource, long j2, long j3) {
        this.dataSource = dataSource;
        this.position = j2;
        this.streamLength = j3;
    }

    private int readFromDataSource(byte[] bArr, int i, int i3, int i4, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int i5 = this.dataSource.read(bArr, i + i4, i3 - i4);
            if (i5 == -1) {
                if (i4 == 0 && z) {
                    return -1;
                }
                throw new EOFException();
            }
            return i4 + i5;
        }
        throw new InterruptedException();
    }

    public void peekFully(byte[] bArr, int i, int i3) throws InterruptedException, IOException {
        peekFully(bArr, i, i3, false);
    }

    public int read(byte[] bArr, int i, int i3) throws InterruptedException, IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i, i3);
        if (fromPeekBuffer == 0) {
            fromPeekBuffer = readFromDataSource(bArr, i, i3, 0, true);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer;
    }

    public int skip(int i) throws InterruptedException, IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i);
        if (iSkipFromPeekBuffer == 0) {
            byte[] bArr = this.scratchSpace;
            iSkipFromPeekBuffer = readFromDataSource(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer;
    }

    public void readFully(byte[] bArr, int i, int i3) throws InterruptedException, IOException {
        readFully(bArr, i, i3, false);
    }

    public void advancePeekPosition(int i) throws InterruptedException, IOException {
        advancePeekPosition(i, false);
    }

    public void skipFully(int i) throws InterruptedException, IOException {
        skipFully(i, false);
    }
}
