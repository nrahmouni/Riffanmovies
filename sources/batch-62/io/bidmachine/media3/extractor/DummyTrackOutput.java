package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.DataReader;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.ParsableByteArray;
import io.bidmachine.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
@Deprecated
public final class DummyTrackOutput implements TrackOutput {
    private final DiscardingTrackOutput discardingTrackOutput = new DiscardingTrackOutput();

    public int sampleData(DataReader dataReader, int i2, boolean z) throws IOException {
        return this.discardingTrackOutput.sampleData(dataReader, i2, z);
    }

    public void format(Format format) {
        this.discardingTrackOutput.format(format);
    }

    public void sampleData(ParsableByteArray parsableByteArray, int i2) {
        this.discardingTrackOutput.sampleData(parsableByteArray, i2);
    }

    public void sampleMetadata(long j, int i2, int i4, int i5, @Nullable TrackOutput.CryptoData cryptoData) {
        this.discardingTrackOutput.sampleMetadata(j, i2, i4, i5, cryptoData);
    }

    public int sampleData(DataReader dataReader, int i2, boolean z, int i4) throws IOException {
        return this.discardingTrackOutput.sampleData(dataReader, i2, z, i4);
    }

    public void sampleData(ParsableByteArray parsableByteArray, int i2, int i4) {
        this.discardingTrackOutput.sampleData(parsableByteArray, i2, i4);
    }
}
