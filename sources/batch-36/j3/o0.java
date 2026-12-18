package j3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import java.io.IOException;

/* JADX INFO: compiled from: Renderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface o0 extends n0.b {
    default void c(float f) throws ExoPlaybackException {
    }

    void d(Format[] formatArr, i4.i0 i0Var, long j2) throws ExoPlaybackException;

    void disable();

    void e(q0 q0Var, Format[] formatArr, i4.i0 i0Var, long j2, boolean z, long j4) throws ExoPlaybackException;

    p0 getCapabilities();

    @Nullable
    e5.m getMediaClock();

    long getReadingPositionUs();

    int getState();

    @Nullable
    i4.i0 getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError() throws IOException;

    void render(long j2, long j4) throws ExoPlaybackException;

    void reset();

    void resetPosition(long j2) throws ExoPlaybackException;

    void setCurrentStreamFinal();

    void setIndex(int i);

    void start() throws ExoPlaybackException;

    void stop() throws ExoPlaybackException;
}
