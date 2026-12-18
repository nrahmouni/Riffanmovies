package ff;

import io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor;
import io.bidmachine.media3.extractor.mp4.Track;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class c implements k5.e {
    public final /* synthetic */ FragmentedMp4Extractor a;

    public /* synthetic */ c(FragmentedMp4Extractor fragmentedMp4Extractor) {
        this.a = fragmentedMp4Extractor;
    }

    public final Object apply(Object obj) {
        return this.a.modifyTrack((Track) obj);
    }
}
