package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.upstream.Allocator;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@UnstableApi
public final class ClippingMediaSource extends WrappingMediaSource {
    private final boolean allowDynamicClippingUpdates;

    @Nullable
    private IllegalClippingException clippingError;

    @Nullable
    private a clippingTimeline;
    private final boolean enableInitialDiscontinuity;
    private final long endUs;
    private final ArrayList<ClippingMediaPeriod> mediaPeriods;
    private long periodEndUs;
    private long periodStartUs;
    private final boolean relativeToDefaultPosition;
    private final long startUs;
    private final Timeline.Window window;

    public static final class IllegalClippingException extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        private static String getReasonDescription(int i) {
            if (i == 0) {
                return "invalid period count";
            }
            if (i != 1) {
                return i != 2 ? "unknown" : "start exceeds end";
            }
            return "not seekable to start";
        }

        public IllegalClippingException(int i) {
            super("Illegal clipping: " + getReasonDescription(i));
            this.reason = i;
        }
    }

    public static final class a extends ForwardingTimeline {
        private final long durationUs;
        private final long endUs;
        private final boolean isDynamic;
        private final long startUs;

        public Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
            ((ForwardingTimeline) this).timeline.getPeriod(0, period, z);
            long positionInWindowUs = period.getPositionInWindowUs() - this.startUs;
            long j2 = this.durationUs;
            return period.set(period.id, period.uid, 0, j2 == -9223372036854775807L ? -9223372036854775807L : j2 - positionInWindowUs, positionInWindowUs);
        }

        public Timeline.Window getWindow(int i, Timeline.Window window, long j2) {
            ((ForwardingTimeline) this).timeline.getWindow(0, window, 0L);
            long j4 = window.positionInFirstPeriodUs;
            long j5 = this.startUs;
            window.positionInFirstPeriodUs = j4 + j5;
            window.durationUs = this.durationUs;
            window.isDynamic = this.isDynamic;
            long j6 = window.defaultPositionUs;
            if (j6 != -9223372036854775807L) {
                long jMax = Math.max(j6, j5);
                window.defaultPositionUs = jMax;
                long j8 = this.endUs;
                if (j8 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j8);
                }
                window.defaultPositionUs = jMax - this.startUs;
            }
            long jUsToMs = Util.usToMs(this.startUs);
            long j10 = window.presentationStartTimeMs;
            if (j10 != -9223372036854775807L) {
                window.presentationStartTimeMs = j10 + jUsToMs;
            }
            long j11 = window.windowStartTimeMs;
            if (j11 != -9223372036854775807L) {
                window.windowStartTimeMs = j11 + jUsToMs;
            }
            return window;
        }

        public a(Timeline timeline, long j2, long j4) throws IllegalClippingException {
            long jMax;
            long j5;
            super(timeline);
            boolean z = false;
            if (timeline.getPeriodCount() == 1) {
                Timeline.Window window = timeline.getWindow(0, new Timeline.Window());
                long jMax2 = Math.max(0L, j2);
                if (!window.isPlaceholder && jMax2 != 0 && !window.isSeekable) {
                    throw new IllegalClippingException(1);
                }
                if (j4 == Long.MIN_VALUE) {
                    jMax = window.durationUs;
                } else {
                    jMax = Math.max(0L, j4);
                }
                long j6 = window.durationUs;
                if (j6 != -9223372036854775807L) {
                    jMax = jMax > j6 ? j6 : jMax;
                    if (jMax2 > jMax) {
                        throw new IllegalClippingException(2);
                    }
                }
                this.startUs = jMax2;
                this.endUs = jMax;
                if (jMax == -9223372036854775807L) {
                    j5 = -9223372036854775807L;
                } else {
                    j5 = jMax - jMax2;
                }
                this.durationUs = j5;
                if (window.isDynamic && (jMax == -9223372036854775807L || (j6 != -9223372036854775807L && jMax == j6))) {
                    z = true;
                }
                this.isDynamic = z;
                return;
            }
            throw new IllegalClippingException(0);
        }
    }

    public ClippingMediaSource(MediaSource mediaSource, long j2, long j4) {
        this(mediaSource, j2, j4, true, false, false);
    }

    private void refreshClippedTimeline(Timeline timeline) {
        long j2;
        long j4;
        timeline.getWindow(0, this.window);
        long positionInFirstPeriodUs = this.window.getPositionInFirstPeriodUs();
        if (this.clippingTimeline == null || this.mediaPeriods.isEmpty() || this.allowDynamicClippingUpdates) {
            long j5 = this.startUs;
            long j6 = this.endUs;
            if (this.relativeToDefaultPosition) {
                long defaultPositionUs = this.window.getDefaultPositionUs();
                j5 += defaultPositionUs;
                j6 += defaultPositionUs;
            }
            this.periodStartUs = positionInFirstPeriodUs + j5;
            this.periodEndUs = this.endUs != Long.MIN_VALUE ? positionInFirstPeriodUs + j6 : Long.MIN_VALUE;
            int size = this.mediaPeriods.size();
            for (int i = 0; i < size; i++) {
                this.mediaPeriods.get(i).updateClipping(this.periodStartUs, this.periodEndUs);
            }
            j2 = j5;
            j4 = j6;
        } else {
            long j8 = this.periodStartUs - positionInFirstPeriodUs;
            j4 = this.endUs != Long.MIN_VALUE ? this.periodEndUs - positionInFirstPeriodUs : Long.MIN_VALUE;
            j2 = j8;
        }
        try {
            a aVar = new a(timeline, j2, j4);
            this.clippingTimeline = aVar;
            refreshSourceInfo(aVar);
        } catch (IllegalClippingException e) {
            this.clippingError = e;
            for (int i2 = 0; i2 < this.mediaPeriods.size(); i2++) {
                this.mediaPeriods.get(i2).setClippingError(this.clippingError);
            }
        }
    }

    public ClippingMediaSource(MediaSource mediaSource, long j2) {
        this(mediaSource, 0L, j2, true, false, true);
    }

    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j2) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(((WrappingMediaSource) this).mediaSource.createPeriod(mediaPeriodId, allocator, j2), this.enableInitialDiscontinuity, this.periodStartUs, this.periodEndUs);
        this.mediaPeriods.add(clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    public void maybeThrowSourceInfoRefreshError() throws IOException {
        IllegalClippingException illegalClippingException = this.clippingError;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    public void onChildSourceInfoRefreshed(Timeline timeline) {
        if (this.clippingError != null) {
            return;
        }
        refreshClippedTimeline(timeline);
    }

    public void releasePeriod(MediaPeriod mediaPeriod) {
        Assertions.checkState(this.mediaPeriods.remove(mediaPeriod));
        ((WrappingMediaSource) this).mediaSource.releasePeriod(((ClippingMediaPeriod) mediaPeriod).mediaPeriod);
        if (!this.mediaPeriods.isEmpty() || this.allowDynamicClippingUpdates) {
            return;
        }
        refreshClippedTimeline(((ForwardingTimeline) ((a) Assertions.checkNotNull(this.clippingTimeline))).timeline);
    }

    public ClippingMediaSource(MediaSource mediaSource, long j2, long j4, boolean z, boolean z2, boolean z3) {
        super((MediaSource) Assertions.checkNotNull(mediaSource));
        Assertions.checkArgument(j2 >= 0);
        this.startUs = j2;
        this.endUs = j4;
        this.enableInitialDiscontinuity = z;
        this.allowDynamicClippingUpdates = z2;
        this.relativeToDefaultPosition = z3;
        this.mediaPeriods = new ArrayList<>();
        this.window = new Timeline.Window();
    }

    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        if (getMediaItem().clippingConfiguration.equals(mediaItem.clippingConfiguration) && ((WrappingMediaSource) this).mediaSource.canUpdateMediaItem(mediaItem)) {
            return true;
        }
        return false;
    }

    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.clippingError = null;
        this.clippingTimeline = null;
    }
}
