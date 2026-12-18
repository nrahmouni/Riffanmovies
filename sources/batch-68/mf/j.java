package mf;

import io.bidmachine.media3.extractor.Extractor;
import io.bidmachine.media3.extractor.ExtractorsFactory;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.ts.TsExtractor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class j implements ExtractorsFactory {
    public final /* synthetic */ SubtitleParser.Factory a;

    public /* synthetic */ j(SubtitleParser.Factory factory) {
        this.a = factory;
    }

    public final Extractor[] createExtractors() {
        return TsExtractor.b(this.a);
    }
}
