package ke;

import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.exoplayer.source.CompositeMediaSource;
import io.bidmachine.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class b implements MediaSource.MediaSourceCaller {
    public final /* synthetic */ CompositeMediaSource a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(CompositeMediaSource compositeMediaSource, Object obj) {
        this.a = compositeMediaSource;
        this.b = obj;
    }

    public final void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
        CompositeMediaSource.a(this.a, this.b, mediaSource, timeline);
    }
}
