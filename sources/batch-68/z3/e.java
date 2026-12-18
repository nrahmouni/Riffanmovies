package z3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class e implements MediaCodecUtil.f {
    public final /* synthetic */ Format a;

    public /* synthetic */ e(Format format) {
        this.a = format;
    }

    public final int getScore(Object obj) {
        return MediaCodecUtil.c(this.a, (com.google.android.exoplayer2.mediacodec.a) obj);
    }
}
