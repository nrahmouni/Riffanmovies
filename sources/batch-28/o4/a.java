package o4;

/* JADX INFO: compiled from: DefaultHlsPlaylistParserFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a implements e {
    @Override // o4.e
    public com.google.android.exoplayer2.upstream.e.a<d> a(com.google.android.exoplayer2.source.hls.playlist.b bVar) {
        return new com.google.android.exoplayer2.source.hls.playlist.d(bVar);
    }

    @Override // o4.e
    public com.google.android.exoplayer2.upstream.e.a<d> createPlaylistParser() {
        return new com.google.android.exoplayer2.source.hls.playlist.d();
    }
}
