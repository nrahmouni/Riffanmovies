package ff;

import io.bidmachine.media3.extractor.Extractor;
import io.bidmachine.media3.extractor.ExtractorsFactory;
import io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b implements ExtractorsFactory {
    public final Extractor[] createExtractors() {
        return FragmentedMp4Extractor.b();
    }
}
