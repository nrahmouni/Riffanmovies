package io.bidmachine.media3.common;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Size;
import io.bidmachine.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public class ForwardingPlayer implements Player {
    private final Player player;

    public static final class a implements Player.Listener {
        private final ForwardingPlayer forwardingPlayer;
        private final Player.Listener listener;

        public void onCues(List<Cue> list) {
            this.listener.onCues(list);
        }

        public void onPositionDiscontinuity(int i2) {
            this.listener.onPositionDiscontinuity(i2);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.forwardingPlayer.equals(aVar.forwardingPlayer)) {
                return this.listener.equals(aVar.listener);
            }
            return false;
        }

        public int hashCode() {
            return (this.forwardingPlayer.hashCode() * 31) + this.listener.hashCode();
        }

        public void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            this.listener.onAudioAttributesChanged(audioAttributes);
        }

        public void onAudioSessionIdChanged(int i2) {
            this.listener.onAudioSessionIdChanged(i2);
        }

        public void onAvailableCommandsChanged(Player.Commands commands) {
            this.listener.onAvailableCommandsChanged(commands);
        }

        public void onCues(CueGroup cueGroup) {
            this.listener.onCues(cueGroup);
        }

        public void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            this.listener.onDeviceInfoChanged(deviceInfo);
        }

        public void onDeviceVolumeChanged(int i2, boolean z) {
            this.listener.onDeviceVolumeChanged(i2, z);
        }

        public void onEvents(Player player, Player.Events events) {
            this.listener.onEvents(this.forwardingPlayer, events);
        }

        public void onIsLoadingChanged(boolean z) {
            this.listener.onIsLoadingChanged(z);
        }

        public void onIsPlayingChanged(boolean z) {
            this.listener.onIsPlayingChanged(z);
        }

        public void onLoadingChanged(boolean z) {
            this.listener.onIsLoadingChanged(z);
        }

        public void onMaxSeekToPreviousPositionChanged(long j) {
            this.listener.onMaxSeekToPreviousPositionChanged(j);
        }

        public void onMediaItemTransition(@Nullable MediaItem mediaItem, int i2) {
            this.listener.onMediaItemTransition(mediaItem, i2);
        }

        public void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            this.listener.onMediaMetadataChanged(mediaMetadata);
        }

        public void onMetadata(Metadata metadata) {
            this.listener.onMetadata(metadata);
        }

        public void onPlayWhenReadyChanged(boolean z, int i2) {
            this.listener.onPlayWhenReadyChanged(z, i2);
        }

        public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            this.listener.onPlaybackParametersChanged(playbackParameters);
        }

        public void onPlaybackStateChanged(int i2) {
            this.listener.onPlaybackStateChanged(i2);
        }

        public void onPlaybackSuppressionReasonChanged(int i2) {
            this.listener.onPlaybackSuppressionReasonChanged(i2);
        }

        public void onPlayerError(PlaybackException playbackException) {
            this.listener.onPlayerError(playbackException);
        }

        public void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
            this.listener.onPlayerErrorChanged(playbackException);
        }

        public void onPlayerStateChanged(boolean z, int i2) {
            this.listener.onPlayerStateChanged(z, i2);
        }

        public void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            this.listener.onPlaylistMetadataChanged(mediaMetadata);
        }

        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i2) {
            this.listener.onPositionDiscontinuity(positionInfo, positionInfo2, i2);
        }

        public void onRenderedFirstFrame() {
            this.listener.onRenderedFirstFrame();
        }

        public void onRepeatModeChanged(int i2) {
            this.listener.onRepeatModeChanged(i2);
        }

        public void onSeekBackIncrementChanged(long j) {
            this.listener.onSeekBackIncrementChanged(j);
        }

        public void onSeekForwardIncrementChanged(long j) {
            this.listener.onSeekForwardIncrementChanged(j);
        }

        public void onShuffleModeEnabledChanged(boolean z) {
            this.listener.onShuffleModeEnabledChanged(z);
        }

        public void onSkipSilenceEnabledChanged(boolean z) {
            this.listener.onSkipSilenceEnabledChanged(z);
        }

        public void onSurfaceSizeChanged(int i2, int i4) {
            this.listener.onSurfaceSizeChanged(i2, i4);
        }

        public void onTimelineChanged(Timeline timeline, int i2) {
            this.listener.onTimelineChanged(timeline, i2);
        }

        public void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            this.listener.onTrackSelectionParametersChanged(trackSelectionParameters);
        }

        public void onTracksChanged(Tracks tracks) {
            this.listener.onTracksChanged(tracks);
        }

        public void onVideoSizeChanged(VideoSize videoSize) {
            this.listener.onVideoSizeChanged(videoSize);
        }

        public void onVolumeChanged(float f) {
            this.listener.onVolumeChanged(f);
        }

        public a(ForwardingPlayer forwardingPlayer, Player.Listener listener) {
            this.forwardingPlayer = forwardingPlayer;
            this.listener = listener;
        }
    }

    public void addMediaItem(MediaItem mediaItem) {
        this.player.addMediaItem(mediaItem);
    }

    public void addMediaItems(List<MediaItem> list) {
        this.player.addMediaItems(list);
    }

    public void clearVideoSurface() {
        this.player.clearVideoSurface();
    }

    @Deprecated
    public void decreaseDeviceVolume() {
        this.player.decreaseDeviceVolume();
    }

    @Deprecated
    public void increaseDeviceVolume() {
        this.player.increaseDeviceVolume();
    }

    public void seekTo(long j) {
        this.player.seekTo(j);
    }

    public void seekToDefaultPosition() {
        this.player.seekToDefaultPosition();
    }

    @Deprecated
    public void setDeviceMuted(boolean z) {
        this.player.setDeviceMuted(z);
    }

    @Deprecated
    public void setDeviceVolume(int i2) {
        this.player.setDeviceVolume(i2);
    }

    public void setMediaItem(MediaItem mediaItem) {
        this.player.setMediaItem(mediaItem);
    }

    public void setMediaItems(List<MediaItem> list) {
        this.player.setMediaItems(list);
    }

    public void addListener(Player.Listener listener) {
        this.player.addListener(new a(this, listener));
    }

    public void addMediaItem(int i2, MediaItem mediaItem) {
        this.player.addMediaItem(i2, mediaItem);
    }

    public void addMediaItems(int i2, List<MediaItem> list) {
        this.player.addMediaItems(i2, list);
    }

    public boolean canAdvertiseSession() {
        return this.player.canAdvertiseSession();
    }

    public void clearMediaItems() {
        this.player.clearMediaItems();
    }

    public void clearVideoSurface(@Nullable Surface surface) {
        this.player.clearVideoSurface(surface);
    }

    public void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        this.player.clearVideoSurfaceHolder(surfaceHolder);
    }

    public void clearVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        this.player.clearVideoSurfaceView(surfaceView);
    }

    public void clearVideoTextureView(@Nullable TextureView textureView) {
        this.player.clearVideoTextureView(textureView);
    }

    public void decreaseDeviceVolume(int i2) {
        this.player.decreaseDeviceVolume(i2);
    }

    public Looper getApplicationLooper() {
        return this.player.getApplicationLooper();
    }

    public AudioAttributes getAudioAttributes() {
        return this.player.getAudioAttributes();
    }

    public Player.Commands getAvailableCommands() {
        return this.player.getAvailableCommands();
    }

    public int getBufferedPercentage() {
        return this.player.getBufferedPercentage();
    }

    public long getBufferedPosition() {
        return this.player.getBufferedPosition();
    }

    public long getContentBufferedPosition() {
        return this.player.getContentBufferedPosition();
    }

    public long getContentDuration() {
        return this.player.getContentDuration();
    }

    public long getContentPosition() {
        return this.player.getContentPosition();
    }

    public int getCurrentAdGroupIndex() {
        return this.player.getCurrentAdGroupIndex();
    }

    public int getCurrentAdIndexInAdGroup() {
        return this.player.getCurrentAdIndexInAdGroup();
    }

    public CueGroup getCurrentCues() {
        return this.player.getCurrentCues();
    }

    public long getCurrentLiveOffset() {
        return this.player.getCurrentLiveOffset();
    }

    @Nullable
    public Object getCurrentManifest() {
        return this.player.getCurrentManifest();
    }

    @Nullable
    public MediaItem getCurrentMediaItem() {
        return this.player.getCurrentMediaItem();
    }

    public int getCurrentMediaItemIndex() {
        return this.player.getCurrentMediaItemIndex();
    }

    public int getCurrentPeriodIndex() {
        return this.player.getCurrentPeriodIndex();
    }

    public long getCurrentPosition() {
        return this.player.getCurrentPosition();
    }

    public Timeline getCurrentTimeline() {
        return this.player.getCurrentTimeline();
    }

    public Tracks getCurrentTracks() {
        return this.player.getCurrentTracks();
    }

    @Deprecated
    public int getCurrentWindowIndex() {
        return this.player.getCurrentWindowIndex();
    }

    public DeviceInfo getDeviceInfo() {
        return this.player.getDeviceInfo();
    }

    public int getDeviceVolume() {
        return this.player.getDeviceVolume();
    }

    public long getDuration() {
        return this.player.getDuration();
    }

    public long getMaxSeekToPreviousPosition() {
        return this.player.getMaxSeekToPreviousPosition();
    }

    public MediaItem getMediaItemAt(int i2) {
        return this.player.getMediaItemAt(i2);
    }

    public int getMediaItemCount() {
        return this.player.getMediaItemCount();
    }

    public MediaMetadata getMediaMetadata() {
        return this.player.getMediaMetadata();
    }

    public int getNextMediaItemIndex() {
        return this.player.getNextMediaItemIndex();
    }

    @Deprecated
    public int getNextWindowIndex() {
        return this.player.getNextWindowIndex();
    }

    public boolean getPlayWhenReady() {
        return this.player.getPlayWhenReady();
    }

    public PlaybackParameters getPlaybackParameters() {
        return this.player.getPlaybackParameters();
    }

    public int getPlaybackState() {
        return this.player.getPlaybackState();
    }

    public int getPlaybackSuppressionReason() {
        return this.player.getPlaybackSuppressionReason();
    }

    @Nullable
    public PlaybackException getPlayerError() {
        return this.player.getPlayerError();
    }

    public MediaMetadata getPlaylistMetadata() {
        return this.player.getPlaylistMetadata();
    }

    public int getPreviousMediaItemIndex() {
        return this.player.getPreviousMediaItemIndex();
    }

    @Deprecated
    public int getPreviousWindowIndex() {
        return this.player.getPreviousWindowIndex();
    }

    public int getRepeatMode() {
        return this.player.getRepeatMode();
    }

    public long getSeekBackIncrement() {
        return this.player.getSeekBackIncrement();
    }

    public long getSeekForwardIncrement() {
        return this.player.getSeekForwardIncrement();
    }

    public boolean getShuffleModeEnabled() {
        return this.player.getShuffleModeEnabled();
    }

    public Size getSurfaceSize() {
        return this.player.getSurfaceSize();
    }

    public long getTotalBufferedDuration() {
        return this.player.getTotalBufferedDuration();
    }

    public TrackSelectionParameters getTrackSelectionParameters() {
        return this.player.getTrackSelectionParameters();
    }

    public VideoSize getVideoSize() {
        return this.player.getVideoSize();
    }

    public float getVolume() {
        return this.player.getVolume();
    }

    public Player getWrappedPlayer() {
        return this.player;
    }

    @Deprecated
    public boolean hasNext() {
        return this.player.hasNext();
    }

    public boolean hasNextMediaItem() {
        return this.player.hasNextMediaItem();
    }

    @Deprecated
    public boolean hasNextWindow() {
        return this.player.hasNextWindow();
    }

    @Deprecated
    public boolean hasPrevious() {
        return this.player.hasPrevious();
    }

    public boolean hasPreviousMediaItem() {
        return this.player.hasPreviousMediaItem();
    }

    @Deprecated
    public boolean hasPreviousWindow() {
        return this.player.hasPreviousWindow();
    }

    public void increaseDeviceVolume(int i2) {
        this.player.increaseDeviceVolume(i2);
    }

    public boolean isCommandAvailable(int i2) {
        return this.player.isCommandAvailable(i2);
    }

    public boolean isCurrentMediaItemDynamic() {
        return this.player.isCurrentMediaItemDynamic();
    }

    public boolean isCurrentMediaItemLive() {
        return this.player.isCurrentMediaItemLive();
    }

    public boolean isCurrentMediaItemSeekable() {
        return this.player.isCurrentMediaItemSeekable();
    }

    @Deprecated
    public boolean isCurrentWindowDynamic() {
        return this.player.isCurrentWindowDynamic();
    }

    @Deprecated
    public boolean isCurrentWindowLive() {
        return this.player.isCurrentWindowLive();
    }

    @Deprecated
    public boolean isCurrentWindowSeekable() {
        return this.player.isCurrentWindowSeekable();
    }

    public boolean isDeviceMuted() {
        return this.player.isDeviceMuted();
    }

    public boolean isLoading() {
        return this.player.isLoading();
    }

    public boolean isPlaying() {
        return this.player.isPlaying();
    }

    public boolean isPlayingAd() {
        return this.player.isPlayingAd();
    }

    public void moveMediaItem(int i2, int i4) {
        this.player.moveMediaItem(i2, i4);
    }

    public void moveMediaItems(int i2, int i4, int i5) {
        this.player.moveMediaItems(i2, i4, i5);
    }

    @Deprecated
    public void next() {
        this.player.next();
    }

    public void pause() {
        this.player.pause();
    }

    public void play() {
        this.player.play();
    }

    public void prepare() {
        this.player.prepare();
    }

    @Deprecated
    public void previous() {
        this.player.previous();
    }

    public void release() {
        this.player.release();
    }

    public void removeListener(Player.Listener listener) {
        this.player.removeListener(new a(this, listener));
    }

    public void removeMediaItem(int i2) {
        this.player.removeMediaItem(i2);
    }

    public void removeMediaItems(int i2, int i4) {
        this.player.removeMediaItems(i2, i4);
    }

    public void replaceMediaItem(int i2, MediaItem mediaItem) {
        this.player.replaceMediaItem(i2, mediaItem);
    }

    public void replaceMediaItems(int i2, int i4, List<MediaItem> list) {
        this.player.replaceMediaItems(i2, i4, list);
    }

    public void seekBack() {
        this.player.seekBack();
    }

    public void seekForward() {
        this.player.seekForward();
    }

    public void seekTo(int i2, long j) {
        this.player.seekTo(i2, j);
    }

    public void seekToDefaultPosition(int i2) {
        this.player.seekToDefaultPosition(i2);
    }

    public void seekToNext() {
        this.player.seekToNext();
    }

    public void seekToNextMediaItem() {
        this.player.seekToNextMediaItem();
    }

    @Deprecated
    public void seekToNextWindow() {
        this.player.seekToNextWindow();
    }

    public void seekToPrevious() {
        this.player.seekToPrevious();
    }

    public void seekToPreviousMediaItem() {
        this.player.seekToPreviousMediaItem();
    }

    @Deprecated
    public void seekToPreviousWindow() {
        this.player.seekToPreviousWindow();
    }

    public void setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
        this.player.setAudioAttributes(audioAttributes, z);
    }

    public void setDeviceMuted(boolean z, int i2) {
        this.player.setDeviceMuted(z, i2);
    }

    public void setDeviceVolume(int i2, int i4) {
        this.player.setDeviceVolume(i2, i4);
    }

    public void setMediaItem(MediaItem mediaItem, long j) {
        this.player.setMediaItem(mediaItem, j);
    }

    public void setMediaItems(List<MediaItem> list, boolean z) {
        this.player.setMediaItems(list, z);
    }

    public void setPlayWhenReady(boolean z) {
        this.player.setPlayWhenReady(z);
    }

    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.player.setPlaybackParameters(playbackParameters);
    }

    public void setPlaybackSpeed(float f) {
        this.player.setPlaybackSpeed(f);
    }

    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        this.player.setPlaylistMetadata(mediaMetadata);
    }

    public void setRepeatMode(int i2) {
        this.player.setRepeatMode(i2);
    }

    public void setShuffleModeEnabled(boolean z) {
        this.player.setShuffleModeEnabled(z);
    }

    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        this.player.setTrackSelectionParameters(trackSelectionParameters);
    }

    public void setVideoSurface(@Nullable Surface surface) {
        this.player.setVideoSurface(surface);
    }

    public void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        this.player.setVideoSurfaceHolder(surfaceHolder);
    }

    public void setVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        this.player.setVideoSurfaceView(surfaceView);
    }

    public void setVideoTextureView(@Nullable TextureView textureView) {
        this.player.setVideoTextureView(textureView);
    }

    public void setVolume(float f) {
        this.player.setVolume(f);
    }

    public void stop() {
        this.player.stop();
    }

    public ForwardingPlayer(Player player) {
        this.player = player;
    }

    public void setMediaItem(MediaItem mediaItem, boolean z) {
        this.player.setMediaItem(mediaItem, z);
    }

    public void setMediaItems(List<MediaItem> list, int i2, long j) {
        this.player.setMediaItems(list, i2, j);
    }
}
