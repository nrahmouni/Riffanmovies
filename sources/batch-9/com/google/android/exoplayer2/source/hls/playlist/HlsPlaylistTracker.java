package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import c5.n;
import i4.b0;
import java.io.IOException;
import n4.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface HlsPlaylistTracker {

    public interface a {
        HlsPlaylistTracker a(e eVar, n nVar, o4.e eVar2);
    }

    public interface b {
        boolean b(Uri uri, long j);

        void onPlaylistChanged();
    }

    public interface c {
        void f(com.google.android.exoplayer2.source.hls.playlist.c cVar);
    }

    void a(b bVar);

    @Nullable
    com.google.android.exoplayer2.source.hls.playlist.b b();

    void c(Uri uri, b0.a aVar, c cVar);

    void d(b bVar);

    long getInitialStartTimeUs();

    @Nullable
    com.google.android.exoplayer2.source.hls.playlist.c getPlaylistSnapshot(Uri uri, boolean z);

    boolean isLive();

    boolean isSnapshotValid(Uri uri);

    void maybeThrowPlaylistRefreshError(Uri uri) throws IOException;

    void maybeThrowPrimaryPlaylistRefreshError() throws IOException;

    void refreshPlaylist(Uri uri);

    void stop();

    public static final class PlaylistResetException extends IOException {
        public final Uri url;

        public PlaylistResetException(Uri uri) {
            this.url = uri;
        }
    }

    public static final class PlaylistStuckException extends IOException {
        public final Uri url;

        public PlaylistStuckException(Uri uri) {
            this.url = uri;
        }
    }
}
