package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.TransferListener;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.FormatHolder;
import io.bidmachine.media3.exoplayer.LoadingInfo;
import io.bidmachine.media3.exoplayer.SeekParameters;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.trackselection.ExoTrackSelection;
import io.bidmachine.media3.exoplayer.upstream.Allocator;
import java.util.ArrayList;
import java.util.List;
import te.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@UnstableApi
public final class SilenceMediaSource extends BaseMediaSource {
    private static final int CHANNEL_COUNT = 2;
    private static final Format FORMAT;
    public static final String MEDIA_ID = "SilenceMediaSource";
    private static final MediaItem MEDIA_ITEM;
    private static final int PCM_ENCODING = 2;
    private static final int SAMPLE_RATE_HZ = 44100;
    private static final byte[] SILENCE_SAMPLE;
    private final long durationUs;

    @GuardedBy("this")
    private MediaItem mediaItem;

    public static final class Factory {
        private long durationUs;

        @Nullable
        private Object tag;

        public SilenceMediaSource createMediaSource() {
            Assertions.checkState(this.durationUs > 0);
            return new SilenceMediaSource(this.durationUs, SilenceMediaSource.MEDIA_ITEM.buildUpon().setTag(this.tag).build());
        }

        public Factory setDurationUs(@IntRange(from = 1) long j2) {
            this.durationUs = j2;
            return this;
        }

        public Factory setTag(@Nullable Object obj) {
            this.tag = obj;
            return this;
        }
    }

    public static final class b implements MediaPeriod {
        private static final TrackGroupArray TRACKS = new TrackGroupArray(new TrackGroup(new Format[]{SilenceMediaSource.FORMAT}));
        private final long durationUs;
        private final ArrayList<SampleStream> sampleStreams = new ArrayList<>();

        public boolean continueLoading(LoadingInfo loadingInfo) {
            return false;
        }

        public void discardBuffer(long j2, boolean z) {
        }

        public long getBufferedPositionUs() {
            return Long.MIN_VALUE;
        }

        public long getNextLoadPositionUs() {
            return Long.MIN_VALUE;
        }

        public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
            return super.getStreamKeys(list);
        }

        public boolean isLoading() {
            return false;
        }

        public void maybeThrowPrepareError() {
        }

        public long readDiscontinuity() {
            return -9223372036854775807L;
        }

        public void reevaluateBuffer(long j2) {
        }

        private long constrainSeekPosition(long j2) {
            return Util.constrainValue(j2, 0L, this.durationUs);
        }

        public TrackGroupArray getTrackGroups() {
            return TRACKS;
        }

        public b(long j2) {
            this.durationUs = j2;
        }

        public long getAdjustedSeekPositionUs(long j2, SeekParameters seekParameters) {
            return constrainSeekPosition(j2);
        }

        public void prepare(MediaPeriod.Callback callback, long j2) {
            callback.onPrepared(this);
        }

        public long seekToUs(long j2) {
            long jConstrainSeekPosition = constrainSeekPosition(j2);
            for (int i = 0; i < this.sampleStreams.size(); i++) {
                ((c) this.sampleStreams.get(i)).seekTo(jConstrainSeekPosition);
            }
            return jConstrainSeekPosition;
        }

        public long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j2) {
            long jConstrainSeekPosition = constrainSeekPosition(j2);
            for (int i = 0; i < exoTrackSelectionArr.length; i++) {
                SampleStream sampleStream = sampleStreamArr[i];
                if (sampleStream != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                    this.sampleStreams.remove(sampleStream);
                    sampleStreamArr[i] = null;
                }
                if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                    c cVar = new c(this.durationUs);
                    cVar.seekTo(jConstrainSeekPosition);
                    this.sampleStreams.add(cVar);
                    sampleStreamArr[i] = cVar;
                    zArr2[i] = true;
                }
            }
            return jConstrainSeekPosition;
        }
    }

    public static final class c implements SampleStream {
        private final long durationBytes;
        private long positionBytes;
        private boolean sentFormat;

        public boolean isReady() {
            return true;
        }

        public void maybeThrowError() {
        }

        public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (!this.sentFormat || (i & 2) != 0) {
                formatHolder.format = SilenceMediaSource.FORMAT;
                this.sentFormat = true;
                return -5;
            }
            long j2 = this.durationBytes;
            long j4 = this.positionBytes;
            long j5 = j2 - j4;
            if (j5 == 0) {
                decoderInputBuffer.addFlag(4);
                return -4;
            }
            decoderInputBuffer.timeUs = SilenceMediaSource.getAudioPositionUs(j4);
            decoderInputBuffer.addFlag(1);
            int iMin = (int) Math.min(SilenceMediaSource.SILENCE_SAMPLE.length, j5);
            if ((i & 4) == 0) {
                decoderInputBuffer.ensureSpaceForWrite(iMin);
                decoderInputBuffer.data.put(SilenceMediaSource.SILENCE_SAMPLE, 0, iMin);
            }
            if ((i & 1) == 0) {
                this.positionBytes += (long) iMin;
            }
            return -4;
        }

        public int skipData(long j2) {
            long j4 = this.positionBytes;
            seekTo(j2);
            return (int) ((this.positionBytes - j4) / ((long) SilenceMediaSource.SILENCE_SAMPLE.length));
        }

        public c(long j2) {
            this.durationBytes = SilenceMediaSource.getAudioByteCount(j2);
            seekTo(0L);
        }

        public void seekTo(long j2) {
            this.positionBytes = Util.constrainValue(SilenceMediaSource.getAudioByteCount(j2), 0L, this.durationBytes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getAudioPositionUs(long j2) {
        return ((j2 / ((long) Util.getPcmFrameSize(2, 2))) * i.MAX_MATCHING_FRAME_DIFFERENCE_NS) / 44100;
    }

    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        return true;
    }

    @Nullable
    @UnstableApi
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    public synchronized MediaItem getMediaItem() {
        return this.mediaItem;
    }

    @UnstableApi
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    public void maybeThrowSourceInfoRefreshError() {
    }

    public void releasePeriod(MediaPeriod mediaPeriod) {
    }

    public void releaseSourceInternal() {
    }

    public synchronized void updateMediaItem(MediaItem mediaItem) {
        this.mediaItem = mediaItem;
    }

    static {
        Format formatBuild = new Format.Builder().setSampleMimeType("audio/raw").setChannelCount(2).setSampleRate(SAMPLE_RATE_HZ).setPcmEncoding(2).build();
        FORMAT = formatBuild;
        MEDIA_ITEM = new MediaItem.Builder().setMediaId(MEDIA_ID).setUri(Uri.EMPTY).setMimeType(formatBuild.sampleMimeType).build();
        SILENCE_SAMPLE = new byte[Util.getPcmFrameSize(2, 2) * AnalyticsListener.EVENT_DRM_SESSION_MANAGER_ERROR];
    }

    public SilenceMediaSource(long j2) {
        this(j2, MEDIA_ITEM);
    }

    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j2) {
        return new b(this.durationUs);
    }

    public void prepareSourceInternal(@Nullable TransferListener transferListener) {
        refreshSourceInfo(new SinglePeriodTimeline(this.durationUs, true, false, false, null, getMediaItem()));
    }

    private SilenceMediaSource(long j2, MediaItem mediaItem) {
        Assertions.checkArgument(j2 >= 0);
        this.durationUs = j2;
        this.mediaItem = mediaItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getAudioByteCount(long j2) {
        return ((long) Util.getPcmFrameSize(2, 2)) * ((j2 * 44100) / i.MAX_MATCHING_FRAME_DIFFERENCE_NS);
    }
}
