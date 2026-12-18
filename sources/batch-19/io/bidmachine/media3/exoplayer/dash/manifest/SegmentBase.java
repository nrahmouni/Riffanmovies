package io.bidmachine.media3.exoplayer.dash.manifest;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import m5.a;
import te.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@UnstableApi
public abstract class SegmentBase {

    @Nullable
    public final RangedUri initialization;
    public final long presentationTimeOffset;
    public final long timescale;

    public static abstract class MultiSegmentBase extends SegmentBase {

        @VisibleForTesting
        public final long availabilityTimeOffsetUs;
        public final long duration;
        private final long periodStartUnixTimeUs;

        @Nullable
        public final List<SegmentTimelineElement> segmentTimeline;
        public final long startNumber;
        private final long timeShiftBufferDepthUs;

        public MultiSegmentBase(@Nullable RangedUri rangedUri, long j2, long j4, long j5, long j6, @Nullable List<SegmentTimelineElement> list, long j8, long j10, long j11) {
            super(rangedUri, j2, j4);
            this.startNumber = j5;
            this.duration = j6;
            this.segmentTimeline = list;
            this.availabilityTimeOffsetUs = j8;
            this.timeShiftBufferDepthUs = j10;
            this.periodStartUnixTimeUs = j11;
        }

        public abstract long getSegmentCount(long j2);

        public abstract RangedUri getSegmentUrl(Representation representation, long j2);

        public long getFirstSegmentNum() {
            return this.startNumber;
        }

        public long getNextSegmentAvailableTimeUs(long j2, long j4) {
            if (this.segmentTimeline != null) {
                return -9223372036854775807L;
            }
            long firstAvailableSegmentNum = getFirstAvailableSegmentNum(j2, j4) + getAvailableSegmentCount(j2, j4);
            return (getSegmentTimeUs(firstAvailableSegmentNum) + getSegmentDurationUs(firstAvailableSegmentNum, j2)) - this.availabilityTimeOffsetUs;
        }

        public final long getSegmentDurationUs(long j2, long j4) {
            List<SegmentTimelineElement> list = this.segmentTimeline;
            if (list != null) {
                return (list.get((int) (j2 - this.startNumber)).duration * i.MAX_MATCHING_FRAME_DIFFERENCE_NS) / this.timescale;
            }
            long segmentCount = getSegmentCount(j4);
            return (segmentCount == -1 || j2 != (getFirstSegmentNum() + segmentCount) - 1) ? (this.duration * i.MAX_MATCHING_FRAME_DIFFERENCE_NS) / this.timescale : j4 - getSegmentTimeUs(j2);
        }

        public final long getSegmentTimeUs(long j2) {
            List<SegmentTimelineElement> list = this.segmentTimeline;
            return Util.scaleLargeTimestamp(list != null ? list.get((int) (j2 - this.startNumber)).startTime - this.presentationTimeOffset : (j2 - this.startNumber) * this.duration, i.MAX_MATCHING_FRAME_DIFFERENCE_NS, this.timescale);
        }

        public boolean isExplicit() {
            return this.segmentTimeline != null;
        }

        public long getAvailableSegmentCount(long j2, long j4) {
            long segmentCount = getSegmentCount(j2);
            if (segmentCount != -1) {
                return segmentCount;
            }
            return (int) (getSegmentNum((j4 - this.periodStartUnixTimeUs) + this.availabilityTimeOffsetUs, j2) - getFirstAvailableSegmentNum(j2, j4));
        }

        public long getFirstAvailableSegmentNum(long j2, long j4) {
            if (getSegmentCount(j2) == -1) {
                long j5 = this.timeShiftBufferDepthUs;
                if (j5 != -9223372036854775807L) {
                    return Math.max(getFirstSegmentNum(), getSegmentNum((j4 - this.periodStartUnixTimeUs) - j5, j2));
                }
            }
            return getFirstSegmentNum();
        }

        public long getSegmentNum(long j2, long j4) {
            long firstSegmentNum = getFirstSegmentNum();
            long segmentCount = getSegmentCount(j4);
            if (segmentCount == 0) {
                return firstSegmentNum;
            }
            if (this.segmentTimeline == null) {
                long j5 = this.startNumber + (j2 / ((this.duration * i.MAX_MATCHING_FRAME_DIFFERENCE_NS) / this.timescale));
                if (j5 >= firstSegmentNum) {
                    if (segmentCount == -1) {
                        return j5;
                    }
                    return Math.min(j5, (firstSegmentNum + segmentCount) - 1);
                }
                return firstSegmentNum;
            }
            long j6 = (segmentCount + firstSegmentNum) - 1;
            long j8 = firstSegmentNum;
            while (j8 <= j6) {
                long j10 = ((j6 - j8) / 2) + j8;
                long segmentTimeUs = getSegmentTimeUs(j10);
                if (segmentTimeUs < j2) {
                    j8 = j10 + 1;
                } else if (segmentTimeUs > j2) {
                    j6 = j10 - 1;
                } else {
                    return j10;
                }
            }
            if (j8 == firstSegmentNum) {
                return j8;
            }
            return j6;
        }
    }

    public static final class SegmentList extends MultiSegmentBase {

        @Nullable
        public final List<RangedUri> mediaSegments;

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public boolean isExplicit() {
            return true;
        }

        public SegmentList(RangedUri rangedUri, long j2, long j4, long j5, long j6, @Nullable List<SegmentTimelineElement> list, long j8, @Nullable List<RangedUri> list2, long j10, long j11) {
            super(rangedUri, j2, j4, j5, j6, list, j8, j10, j11);
            this.mediaSegments = list2;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public long getSegmentCount(long j2) {
            return this.mediaSegments.size();
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public RangedUri getSegmentUrl(Representation representation, long j2) {
            return this.mediaSegments.get((int) (j2 - this.startNumber));
        }
    }

    public static final class SegmentTemplate extends MultiSegmentBase {
        public final long endNumber;

        @Nullable
        public final UrlTemplate initializationTemplate;

        @Nullable
        public final UrlTemplate mediaTemplate;

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public RangedUri getSegmentUrl(Representation representation, long j2) {
            List<SegmentTimelineElement> list = this.segmentTimeline;
            long j4 = list != null ? list.get((int) (j2 - this.startNumber)).startTime : (j2 - this.startNumber) * this.duration;
            UrlTemplate urlTemplate = this.mediaTemplate;
            Format format = representation.format;
            return new RangedUri(urlTemplate.buildUri(format.id, j2, format.bitrate, j4), 0L, -1L);
        }

        public SegmentTemplate(RangedUri rangedUri, long j2, long j4, long j5, long j6, long j8, @Nullable List<SegmentTimelineElement> list, long j10, @Nullable UrlTemplate urlTemplate, @Nullable UrlTemplate urlTemplate2, long j11, long j12) {
            super(rangedUri, j2, j4, j5, j8, list, j10, j11, j12);
            this.initializationTemplate = urlTemplate;
            this.mediaTemplate = urlTemplate2;
            this.endNumber = j6;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.SegmentBase
        @Nullable
        public RangedUri getInitialization(Representation representation) {
            UrlTemplate urlTemplate = this.initializationTemplate;
            if (urlTemplate == null) {
                return super.getInitialization(representation);
            }
            Format format = representation.format;
            return new RangedUri(urlTemplate.buildUri(format.id, 0L, format.bitrate, 0L), 0L, -1L);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public long getSegmentCount(long j2) {
            List<SegmentTimelineElement> list = this.segmentTimeline;
            if (list != null) {
                return list.size();
            }
            long j4 = this.endNumber;
            if (j4 != -1) {
                return (j4 - this.startNumber) + 1;
            }
            if (j2 != -9223372036854775807L) {
                return a.a(BigInteger.valueOf(j2).multiply(BigInteger.valueOf(this.timescale)), BigInteger.valueOf(this.duration).multiply(BigInteger.valueOf(i.MAX_MATCHING_FRAME_DIFFERENCE_NS)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }
    }

    public static final class SegmentTimelineElement {
        public final long duration;
        public final long startTime;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SegmentTimelineElement.class != obj.getClass()) {
                return false;
            }
            SegmentTimelineElement segmentTimelineElement = (SegmentTimelineElement) obj;
            return this.startTime == segmentTimelineElement.startTime && this.duration == segmentTimelineElement.duration;
        }

        public int hashCode() {
            return (((int) this.startTime) * 31) + ((int) this.duration);
        }

        public SegmentTimelineElement(long j2, long j4) {
            this.startTime = j2;
            this.duration = j4;
        }
    }

    public static class SingleSegmentBase extends SegmentBase {
        public final long indexLength;
        public final long indexStart;

        public SingleSegmentBase(@Nullable RangedUri rangedUri, long j2, long j4, long j5, long j6) {
            super(rangedUri, j2, j4);
            this.indexStart = j5;
            this.indexLength = j6;
        }

        @Nullable
        public RangedUri getIndex() {
            long j2 = this.indexLength;
            if (j2 <= 0) {
                return null;
            }
            return new RangedUri(null, this.indexStart, j2);
        }

        public SingleSegmentBase() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }

    @Nullable
    public RangedUri getInitialization(Representation representation) {
        return this.initialization;
    }

    public long getPresentationTimeOffsetUs() {
        return Util.scaleLargeTimestamp(this.presentationTimeOffset, i.MAX_MATCHING_FRAME_DIFFERENCE_NS, this.timescale);
    }

    public SegmentBase(@Nullable RangedUri rangedUri, long j2, long j4) {
        this.initialization = rangedUri;
        this.timescale = j2;
        this.presentationTimeOffset = j4;
    }
}
