package z3;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class f implements Comparator {
    public final /* synthetic */ MediaCodecUtil.f a;

    public /* synthetic */ f(MediaCodecUtil.f fVar) {
        this.a = fVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return MediaCodecUtil.d(this.a, obj, obj2);
    }
}
