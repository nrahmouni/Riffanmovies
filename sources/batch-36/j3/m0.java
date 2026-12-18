package j3;

import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;

/* JADX INFO: compiled from: Player.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface m0 {

    /* JADX INFO: compiled from: Player.java */
    public interface c {
        void c(r4.j jVar);

        void f(r4.j jVar);
    }

    /* JADX INFO: compiled from: Player.java */
    public interface d {
        void b(f5.i iVar);

        void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

        void clearVideoTextureView(@Nullable TextureView textureView);

        void d(f5.i iVar);

        void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

        void setVideoTextureView(@Nullable TextureView textureView);
    }

    void a(b bVar);

    void e(b bVar);

    long getBufferedPosition();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    long getCurrentPosition();

    u0 getCurrentTimeline();

    TrackGroupArray getCurrentTrackGroups();

    a5.c getCurrentTrackSelections();

    int getCurrentWindowIndex();

    long getDuration();

    int getNextWindowIndex();

    boolean getPlayWhenReady();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    int getPreviousWindowIndex();

    int getRendererType(int i);

    int getRepeatMode();

    boolean getShuffleModeEnabled();

    @Nullable
    c getTextComponent();

    long getTotalBufferedDuration();

    @Nullable
    d getVideoComponent();

    boolean isPlayingAd();

    void next();

    void previous();

    void seekTo(int i, long j2);

    void setPlayWhenReady(boolean z);

    void setRepeatMode(int i);

    void setShuffleModeEnabled(boolean z);

    void stop(boolean z);

    /* JADX INFO: compiled from: Player.java */
    @Deprecated
    public static abstract class a implements b {
        @Deprecated
        public void f(u0 u0Var, @Nullable Object obj) {
        }

        @Override // j3.m0.b
        public void j(u0 u0Var, int i) {
            Object obj;
            if (u0Var.p() == 1) {
                obj = u0Var.n(0, new u0.c()).c;
            } else {
                obj = null;
            }
            n(u0Var, obj, i);
        }

        @Override // j3.m0.b
        public void n(u0 u0Var, @Nullable Object obj, int i) {
            f(u0Var, obj);
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public interface b {
        default void a(ExoPlaybackException exoPlaybackException) {
        }

        default void b(k0 k0Var) {
        }

        @Deprecated
        default void n(u0 u0Var, @Nullable Object obj, int i) {
        }

        default void onIsPlayingChanged(boolean z) {
        }

        default void onLoadingChanged(boolean z) {
        }

        default void onPlaybackSuppressionReasonChanged(int i) {
        }

        default void onPlayerStateChanged(boolean z, int i) {
        }

        default void onPositionDiscontinuity(int i) {
        }

        default void onRepeatModeChanged(int i) {
        }

        default void onSeekProcessed() {
        }

        default void onShuffleModeEnabledChanged(boolean z) {
        }

        default void u(TrackGroupArray trackGroupArray, a5.c cVar) {
        }

        default void j(u0 u0Var, int i) {
            Object obj;
            if (u0Var.p() == 1) {
                obj = u0Var.n(0, new u0.c()).c;
            } else {
                obj = null;
            }
            n(u0Var, obj, i);
        }
    }
}
