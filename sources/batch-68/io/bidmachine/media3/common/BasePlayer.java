package io.bidmachine.media3.common;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Size;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@UnstableApi
public abstract class BasePlayer implements Player {
    public final Timeline.Window window = new Timeline.Window();

    private void ignoreSeek(int i) {
        seekTo(-1, -9223372036854775807L, i, false);
    }

    public abstract /* synthetic */ void addListener(Player.Listener listener);

    public final void addMediaItem(int i, MediaItem mediaItem) {
        addMediaItems(i, ImmutableList.of((Object) mediaItem));
    }

    public abstract /* synthetic */ void addMediaItems(int i, List<MediaItem> list);

    public final void addMediaItems(List<MediaItem> list) {
        addMediaItems(Integer.MAX_VALUE, list);
    }

    public final boolean canAdvertiseSession() {
        return true;
    }

    public final void clearMediaItems() {
        removeMediaItems(0, Integer.MAX_VALUE);
    }

    public abstract /* synthetic */ void clearVideoSurface();

    public abstract /* synthetic */ void clearVideoSurface(@Nullable Surface surface);

    public abstract /* synthetic */ void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    public abstract /* synthetic */ void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

    public abstract /* synthetic */ void clearVideoTextureView(@Nullable TextureView textureView);

    @Deprecated
    public abstract /* synthetic */ void decreaseDeviceVolume();

    public abstract /* synthetic */ void decreaseDeviceVolume(int i);

    public abstract /* synthetic */ Looper getApplicationLooper();

    public abstract /* synthetic */ AudioAttributes getAudioAttributes();

    public abstract /* synthetic */ Player.Commands getAvailableCommands();

    public abstract /* synthetic */ long getBufferedPosition();

    public abstract /* synthetic */ long getContentBufferedPosition();

    public abstract /* synthetic */ long getContentPosition();

    public abstract /* synthetic */ int getCurrentAdGroupIndex();

    public abstract /* synthetic */ int getCurrentAdIndexInAdGroup();

    public abstract /* synthetic */ CueGroup getCurrentCues();

    public abstract /* synthetic */ int getCurrentMediaItemIndex();

    public abstract /* synthetic */ int getCurrentPeriodIndex();

    public abstract /* synthetic */ long getCurrentPosition();

    public abstract /* synthetic */ Timeline getCurrentTimeline();

    public abstract /* synthetic */ Tracks getCurrentTracks();

    public abstract /* synthetic */ DeviceInfo getDeviceInfo();

    @IntRange(from = 0)
    public abstract /* synthetic */ int getDeviceVolume();

    public abstract /* synthetic */ long getDuration();

    public abstract /* synthetic */ long getMaxSeekToPreviousPosition();

    public abstract /* synthetic */ MediaMetadata getMediaMetadata();

    public abstract /* synthetic */ boolean getPlayWhenReady();

    public abstract /* synthetic */ PlaybackParameters getPlaybackParameters();

    public abstract /* synthetic */ int getPlaybackState();

    public abstract /* synthetic */ int getPlaybackSuppressionReason();

    @Nullable
    public abstract /* synthetic */ PlaybackException getPlayerError();

    public abstract /* synthetic */ MediaMetadata getPlaylistMetadata();

    public abstract /* synthetic */ int getRepeatMode();

    public abstract /* synthetic */ long getSeekBackIncrement();

    public abstract /* synthetic */ long getSeekForwardIncrement();

    public abstract /* synthetic */ boolean getShuffleModeEnabled();

    @UnstableApi
    public abstract /* synthetic */ Size getSurfaceSize();

    public abstract /* synthetic */ long getTotalBufferedDuration();

    public abstract /* synthetic */ TrackSelectionParameters getTrackSelectionParameters();

    public abstract /* synthetic */ VideoSize getVideoSize();

    @FloatRange(from = 0.0d, to = 1.0d)
    public abstract /* synthetic */ float getVolume();

    @Deprecated
    public abstract /* synthetic */ void increaseDeviceVolume();

    public abstract /* synthetic */ void increaseDeviceVolume(int i);

    public abstract /* synthetic */ boolean isDeviceMuted();

    public abstract /* synthetic */ boolean isLoading();

    public abstract /* synthetic */ boolean isPlayingAd();

    public abstract /* synthetic */ void moveMediaItems(int i, int i3, int i4);

    public final void pause() {
        setPlayWhenReady(false);
    }

    public final void play() {
        setPlayWhenReady(true);
    }

    public abstract /* synthetic */ void prepare();

    public abstract /* synthetic */ void release();

    public abstract /* synthetic */ void removeListener(Player.Listener listener);

    public abstract /* synthetic */ void removeMediaItems(int i, int i3);

    public abstract /* synthetic */ void replaceMediaItems(int i, int i3, List<MediaItem> list);

    @VisibleForTesting(otherwise = 4)
    public abstract void seekTo(int i, long j2, int i3, boolean z);

    public final void seekTo(long j2) {
        seekToCurrentItem(j2, 5);
    }

    public final void seekToDefaultPosition() {
        seekToDefaultPositionInternal(getCurrentMediaItemIndex(), 4);
    }

    public final void seekToPreviousMediaItem() {
        seekToPreviousMediaItemInternal(6);
    }

    public abstract /* synthetic */ void setAudioAttributes(AudioAttributes audioAttributes, boolean z);

    @Deprecated
    public abstract /* synthetic */ void setDeviceMuted(boolean z);

    public abstract /* synthetic */ void setDeviceMuted(boolean z, int i);

    @Deprecated
    public abstract /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i);

    public abstract /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i, int i3);

    public final void setMediaItem(MediaItem mediaItem) {
        setMediaItems(ImmutableList.of((Object) mediaItem));
    }

    public final void setMediaItems(List<MediaItem> list) {
        setMediaItems(list, true);
    }

    public abstract /* synthetic */ void setMediaItems(List<MediaItem> list, int i, long j2);

    public abstract /* synthetic */ void setMediaItems(List<MediaItem> list, boolean z);

    public abstract /* synthetic */ void setPlayWhenReady(boolean z);

    public abstract /* synthetic */ void setPlaybackParameters(PlaybackParameters playbackParameters);

    public abstract /* synthetic */ void setPlaylistMetadata(MediaMetadata mediaMetadata);

    public abstract /* synthetic */ void setRepeatMode(int i);

    public abstract /* synthetic */ void setShuffleModeEnabled(boolean z);

    public abstract /* synthetic */ void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

    public abstract /* synthetic */ void setVideoSurface(@Nullable Surface surface);

    public abstract /* synthetic */ void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    public abstract /* synthetic */ void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    public abstract /* synthetic */ void setVideoTextureView(@Nullable TextureView textureView);

    public abstract /* synthetic */ void setVolume(@FloatRange(from = 0.0d, to = 1.0d) float f);

    public abstract /* synthetic */ void stop();

    public final void addMediaItem(MediaItem mediaItem) {
        addMediaItems(ImmutableList.of((Object) mediaItem));
    }

    public final void moveMediaItem(int i, int i3) {
        if (i != i3) {
            moveMediaItems(i, i + 1, i3);
        }
    }

    public final void removeMediaItem(int i) {
        removeMediaItems(i, i + 1);
    }

    public final void replaceMediaItem(int i, MediaItem mediaItem) {
        replaceMediaItems(i, i + 1, ImmutableList.of((Object) mediaItem));
    }

    public final void seekTo(int i, long j2) {
        seekTo(i, j2, 10, false);
    }

    public final void seekToNextMediaItem() {
        seekToNextMediaItemInternal(8);
    }

    public final void setMediaItem(MediaItem mediaItem, long j2) {
        setMediaItems(ImmutableList.of((Object) mediaItem), 0, j2);
    }

    private int getRepeatModeForNavigation() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    private void repeatCurrentMediaItem(int i) {
        seekTo(getCurrentMediaItemIndex(), -9223372036854775807L, i, true);
    }

    private void seekToCurrentItem(long j2, int i) {
        seekTo(getCurrentMediaItemIndex(), j2, i, false);
    }

    private void seekToNextMediaItemInternal(int i) {
        int nextMediaItemIndex = getNextMediaItemIndex();
        if (nextMediaItemIndex == -1) {
            ignoreSeek(i);
        } else if (nextMediaItemIndex == getCurrentMediaItemIndex()) {
            repeatCurrentMediaItem(i);
        } else {
            seekToDefaultPositionInternal(nextMediaItemIndex, i);
        }
    }

    private void seekToOffset(long j2, int i) {
        long currentPosition = getCurrentPosition() + j2;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        seekToCurrentItem(Math.max(currentPosition, 0L), i);
    }

    private void seekToPreviousMediaItemInternal(int i) {
        int previousMediaItemIndex = getPreviousMediaItemIndex();
        if (previousMediaItemIndex == -1) {
            ignoreSeek(i);
        } else if (previousMediaItemIndex == getCurrentMediaItemIndex()) {
            repeatCurrentMediaItem(i);
        } else {
            seekToDefaultPositionInternal(previousMediaItemIndex, i);
        }
    }

    public final int getBufferedPercentage() {
        long bufferedPosition = getBufferedPosition();
        long duration = getDuration();
        if (bufferedPosition == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return Util.constrainValue((int) ((bufferedPosition * 100) / duration), 0, 100);
    }

    public final long getContentDuration() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -9223372036854775807L;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).getDurationMs();
    }

    public final long getCurrentLiveOffset() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty() || currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).windowStartTimeMs == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (this.window.getCurrentUnixTimeMs() - this.window.windowStartTimeMs) - getContentPosition();
    }

    @Nullable
    public final Object getCurrentManifest() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).manifest;
    }

    @Nullable
    public final MediaItem getCurrentMediaItem() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).mediaItem;
    }

    @Deprecated
    public final int getCurrentWindowIndex() {
        return getCurrentMediaItemIndex();
    }

    public final MediaItem getMediaItemAt(int i) {
        return getCurrentTimeline().getWindow(i, this.window).mediaItem;
    }

    public final int getMediaItemCount() {
        return getCurrentTimeline().getWindowCount();
    }

    public final int getNextMediaItemIndex() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -1;
        }
        return currentTimeline.getNextWindowIndex(getCurrentMediaItemIndex(), getRepeatModeForNavigation(), getShuffleModeEnabled());
    }

    @Deprecated
    public final int getNextWindowIndex() {
        return getNextMediaItemIndex();
    }

    public final int getPreviousMediaItemIndex() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -1;
        }
        return currentTimeline.getPreviousWindowIndex(getCurrentMediaItemIndex(), getRepeatModeForNavigation(), getShuffleModeEnabled());
    }

    @Deprecated
    public final int getPreviousWindowIndex() {
        return getPreviousMediaItemIndex();
    }

    @Deprecated
    public final boolean hasNext() {
        return hasNextMediaItem();
    }

    public final boolean hasNextMediaItem() {
        if (getNextMediaItemIndex() != -1) {
            return true;
        }
        return false;
    }

    @Deprecated
    public final boolean hasNextWindow() {
        return hasNextMediaItem();
    }

    @Deprecated
    public final boolean hasPrevious() {
        return hasPreviousMediaItem();
    }

    public final boolean hasPreviousMediaItem() {
        if (getPreviousMediaItemIndex() != -1) {
            return true;
        }
        return false;
    }

    @Deprecated
    public final boolean hasPreviousWindow() {
        return hasPreviousMediaItem();
    }

    public final boolean isCommandAvailable(int i) {
        return getAvailableCommands().contains(i);
    }

    public final boolean isCurrentMediaItemDynamic() {
        Timeline currentTimeline = getCurrentTimeline();
        if (!currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).isDynamic) {
            return true;
        }
        return false;
    }

    public final boolean isCurrentMediaItemLive() {
        Timeline currentTimeline = getCurrentTimeline();
        if (!currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).isLive()) {
            return true;
        }
        return false;
    }

    public final boolean isCurrentMediaItemSeekable() {
        Timeline currentTimeline = getCurrentTimeline();
        if (!currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).isSeekable) {
            return true;
        }
        return false;
    }

    @Deprecated
    public final boolean isCurrentWindowDynamic() {
        return isCurrentMediaItemDynamic();
    }

    @Deprecated
    public final boolean isCurrentWindowLive() {
        return isCurrentMediaItemLive();
    }

    @Deprecated
    public final boolean isCurrentWindowSeekable() {
        return isCurrentMediaItemSeekable();
    }

    public final boolean isPlaying() {
        if (getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0) {
            return true;
        }
        return false;
    }

    @Deprecated
    public final void next() {
        seekToNextMediaItem();
    }

    @Deprecated
    public final void previous() {
        seekToPreviousMediaItem();
    }

    public final void seekBack() {
        seekToOffset(-getSeekBackIncrement(), 11);
    }

    public final void seekForward() {
        seekToOffset(getSeekForwardIncrement(), 12);
    }

    public final void seekToDefaultPosition(int i) {
        seekToDefaultPositionInternal(i, 10);
    }

    public final void seekToNext() {
        if (!getCurrentTimeline().isEmpty() && !isPlayingAd()) {
            if (hasNextMediaItem()) {
                seekToNextMediaItemInternal(9);
                return;
            } else if (isCurrentMediaItemLive() && isCurrentMediaItemDynamic()) {
                seekToDefaultPositionInternal(getCurrentMediaItemIndex(), 9);
                return;
            } else {
                ignoreSeek(9);
                return;
            }
        }
        ignoreSeek(9);
    }

    @Deprecated
    public final void seekToNextWindow() {
        seekToNextMediaItem();
    }

    public final void seekToPrevious() {
        if (!getCurrentTimeline().isEmpty() && !isPlayingAd()) {
            boolean zHasPreviousMediaItem = hasPreviousMediaItem();
            if (isCurrentMediaItemLive() && !isCurrentMediaItemSeekable()) {
                if (zHasPreviousMediaItem) {
                    seekToPreviousMediaItemInternal(7);
                    return;
                } else {
                    ignoreSeek(7);
                    return;
                }
            }
            if (zHasPreviousMediaItem && getCurrentPosition() <= getMaxSeekToPreviousPosition()) {
                seekToPreviousMediaItemInternal(7);
                return;
            } else {
                seekToCurrentItem(0L, 7);
                return;
            }
        }
        ignoreSeek(7);
    }

    @Deprecated
    public final void seekToPreviousWindow() {
        seekToPreviousMediaItem();
    }

    public final void setMediaItem(MediaItem mediaItem, boolean z) {
        setMediaItems(ImmutableList.of((Object) mediaItem), z);
    }

    public final void setPlaybackSpeed(float f) {
        setPlaybackParameters(getPlaybackParameters().withSpeed(f));
    }

    private void seekToDefaultPositionInternal(int i, int i3) {
        seekTo(i, -9223372036854775807L, i3, false);
    }
}
