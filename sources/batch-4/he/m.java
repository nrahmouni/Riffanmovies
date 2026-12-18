package he;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecInfo;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class m implements MediaCodecUtil.f {
    public final /* synthetic */ Format a;

    public /* synthetic */ m(Format format) {
        this.a = format;
    }

    public final int getScore(Object obj) {
        return MediaCodecUtil.d(this.a, (MediaCodecInfo) obj);
    }
}
