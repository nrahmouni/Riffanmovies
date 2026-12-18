package ke;

import io.bidmachine.media3.extractor.SeekMap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class v implements Runnable {
    public final /* synthetic */ io.bidmachine.media3.exoplayer.source.c a;
    public final /* synthetic */ SeekMap b;

    public /* synthetic */ v(io.bidmachine.media3.exoplayer.source.c cVar, SeekMap seekMap) {
        this.a = cVar;
        this.b = seekMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.bidmachine.media3.exoplayer.source.c.c(this.a, this.b);
    }
}
