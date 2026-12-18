package ke;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.exoplayer.source.DefaultMediaSourceFactory;
import io.bidmachine.media3.extractor.Extractor;
import io.bidmachine.media3.extractor.ExtractorsFactory;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class e implements ExtractorsFactory {
    public final /* synthetic */ DefaultMediaSourceFactory a;
    public final /* synthetic */ Format b;

    public /* synthetic */ e(DefaultMediaSourceFactory defaultMediaSourceFactory, Format format) {
        this.a = defaultMediaSourceFactory;
        this.b = format;
    }

    public final Extractor[] createExtractors() {
        return DefaultMediaSourceFactory.a(this.a, this.b);
    }
}
