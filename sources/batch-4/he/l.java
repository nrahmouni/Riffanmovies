package he;

import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class l implements Comparator {
    public final /* synthetic */ MediaCodecUtil.f a;

    public /* synthetic */ l(MediaCodecUtil.f fVar) {
        this.a = fVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return MediaCodecUtil.c(this.a, obj, obj2);
    }
}
