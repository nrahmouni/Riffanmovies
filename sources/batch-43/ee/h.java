package ee;

import android.net.Uri;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.exoplayer.analytics.PlayerId;
import io.bidmachine.media3.exoplayer.hls.HlsExtractorFactory;
import io.bidmachine.media3.exoplayer.hls.HlsMediaChunkExtractor;
import io.bidmachine.media3.exoplayer.hls.MediaParserHlsMediaChunkExtractor;
import io.bidmachine.media3.extractor.ExtractorInput;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class h implements HlsExtractorFactory {
    public final HlsMediaChunkExtractor createExtractor(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) {
        return MediaParserHlsMediaChunkExtractor.a(uri, format, list, timestampAdjuster, map, extractorInput, playerId);
    }
}
