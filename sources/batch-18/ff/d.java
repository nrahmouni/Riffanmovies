package ff;

import io.bidmachine.media3.extractor.Extractor;
import io.bidmachine.media3.extractor.ExtractorsFactory;
import io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor;
import io.bidmachine.media3.extractor.text.SubtitleParser;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d implements ExtractorsFactory {
    public final /* synthetic */ SubtitleParser.Factory a;

    public /* synthetic */ d(SubtitleParser.Factory factory) {
        this.a = factory;
    }

    public final Extractor[] createExtractors() {
        return FragmentedMp4Extractor.a(this.a);
    }
}
