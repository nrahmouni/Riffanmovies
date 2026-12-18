package o4;

import com.google.android.exoplayer2.offline.StreamKey;
import java.util.List;

/* JADX INFO: compiled from: FilteringHlsPlaylistParserFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c implements e {
    public final e a;
    public final List<StreamKey> b;

    @Override // o4.e
    public com.google.android.exoplayer2.upstream.e.a<d> a(com.google.android.exoplayer2.source.hls.playlist.b bVar) {
        return new f4.e(this.a.a(bVar), this.b);
    }

    @Override // o4.e
    public com.google.android.exoplayer2.upstream.e.a<d> createPlaylistParser() {
        return new f4.e(this.a.createPlaylistParser(), this.b);
    }

    public c(e eVar, List<StreamKey> list) {
        this.a = eVar;
        this.b = list;
    }
}
