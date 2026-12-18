package yd;

import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.exoplayer.MediaSourceList;
import io.bidmachine.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class u1 implements MediaSource.MediaSourceCaller {
    public final /* synthetic */ MediaSourceList a;

    public /* synthetic */ u1(MediaSourceList mediaSourceList) {
        this.a = mediaSourceList;
    }

    public final void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
        MediaSourceList.a(this.a, mediaSource, timeline);
    }
}
