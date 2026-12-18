package ef;

import io.bidmachine.media3.extractor.metadata.id3.Id3Decoder;
import io.bidmachine.media3.extractor.mp3.Mp3Extractor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class e implements Id3Decoder.FramePredicate {
    public final boolean evaluate(int i, int i2, int i3, int i6, int i7) {
        return Mp3Extractor.b(i, i2, i3, i6, i7);
    }
}
