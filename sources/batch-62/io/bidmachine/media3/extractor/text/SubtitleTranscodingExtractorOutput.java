package io.bidmachine.media3.extractor.text;

import android.util.SparseArray;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.extractor.ExtractorOutput;
import io.bidmachine.media3.extractor.SeekMap;
import io.bidmachine.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public final class SubtitleTranscodingExtractorOutput implements ExtractorOutput {
    private final ExtractorOutput delegate;
    private final SubtitleParser.Factory subtitleParserFactory;
    private final SparseArray<a> textTrackOutputs = new SparseArray<>();

    public void resetSubtitleParsers() {
        for (int i2 = 0; i2 < this.textTrackOutputs.size(); i2++) {
            this.textTrackOutputs.valueAt(i2).resetSubtitleParser();
        }
    }

    @Override // io.bidmachine.media3.extractor.ExtractorOutput
    public TrackOutput track(int i2, int i4) {
        if (i4 != 3) {
            return this.delegate.track(i2, i4);
        }
        a aVar = this.textTrackOutputs.get(i2);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this.delegate.track(i2, i4), this.subtitleParserFactory);
        this.textTrackOutputs.put(i2, aVar2);
        return aVar2;
    }

    @Override // io.bidmachine.media3.extractor.ExtractorOutput
    public void endTracks() {
        this.delegate.endTracks();
    }

    @Override // io.bidmachine.media3.extractor.ExtractorOutput
    public void seekMap(SeekMap seekMap) {
        this.delegate.seekMap(seekMap);
    }

    public SubtitleTranscodingExtractorOutput(ExtractorOutput extractorOutput, SubtitleParser.Factory factory) {
        this.delegate = extractorOutput;
        this.subtitleParserFactory = factory;
    }
}
