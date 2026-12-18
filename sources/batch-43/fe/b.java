package fe;

import android.net.Uri;
import io.bidmachine.media3.exoplayer.hls.playlist.DefaultHlsPlaylistTracker;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ DefaultHlsPlaylistTracker.c a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ b(DefaultHlsPlaylistTracker.c cVar, Uri uri) {
        this.a = cVar;
        this.b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultHlsPlaylistTracker.c.a(this.a, this.b);
    }
}
