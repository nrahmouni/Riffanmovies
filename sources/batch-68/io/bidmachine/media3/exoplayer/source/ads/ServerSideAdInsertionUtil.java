package io.bidmachine.media3.exoplayer.source.ads;

import androidx.annotation.CheckResult;
import io.bidmachine.media3.common.AdPlaybackState;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@UnstableApi
public final class ServerSideAdInsertionUtil {
    private ServerSideAdInsertionUtil() {
    }

    @CheckResult
    public static AdPlaybackState addAdGroupToAdPlaybackState(AdPlaybackState adPlaybackState, long j2, long j3, long... jArr) {
        long mediaPeriodPositionUsForContent = getMediaPeriodPositionUsForContent(j2, -1, adPlaybackState);
        int i = adPlaybackState.removedAdGroupCount;
        while (i < adPlaybackState.adGroupCount && adPlaybackState.getAdGroup(i).timeUs != Long.MIN_VALUE && adPlaybackState.getAdGroup(i).timeUs <= mediaPeriodPositionUsForContent) {
            i++;
        }
        AdPlaybackState adPlaybackStateWithContentResumeOffsetUs = adPlaybackState.withNewAdGroup(i, mediaPeriodPositionUsForContent).withIsServerSideInserted(i, true).withAdCount(i, jArr.length).withAdDurationsUs(i, jArr).withContentResumeOffsetUs(i, j3);
        AdPlaybackState adPlaybackStateWithSkippedAd = adPlaybackStateWithContentResumeOffsetUs;
        for (int i3 = 0; i3 < jArr.length && jArr[i3] == 0; i3++) {
            adPlaybackStateWithSkippedAd = adPlaybackStateWithSkippedAd.withSkippedAd(i, i3);
        }
        return correctFollowingAdGroupTimes(adPlaybackStateWithSkippedAd, i, Util.sum(jArr), j3);
    }

    private static AdPlaybackState correctFollowingAdGroupTimes(AdPlaybackState adPlaybackState, int i, long j2, long j3) {
        long j4 = (-j2) + j3;
        while (true) {
            i++;
            if (i >= adPlaybackState.adGroupCount) {
                return adPlaybackState;
            }
            long j5 = adPlaybackState.getAdGroup(i).timeUs;
            if (j5 != Long.MIN_VALUE) {
                adPlaybackState = adPlaybackState.withAdGroupTimeUs(i, j5 + j4);
            }
        }
    }

    public static long getMediaPeriodPositionUsForContent(long j2, int i, AdPlaybackState adPlaybackState) {
        if (i == -1) {
            i = adPlaybackState.adGroupCount;
        }
        long j3 = 0;
        for (int i3 = adPlaybackState.removedAdGroupCount; i3 < i; i3++) {
            AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i3);
            long j4 = adGroup.timeUs;
            if (j4 == Long.MIN_VALUE || j4 > j2 - j3) {
                break;
            }
            for (int i4 = 0; i4 < getAdCountInGroup(adPlaybackState, i3); i4++) {
                j3 += adGroup.durationsUs[i4];
            }
            long j5 = adGroup.contentResumeOffsetUs;
            j3 -= j5;
            long j7 = adGroup.timeUs;
            long j8 = j2 - j3;
            if (j5 + j7 > j8) {
                return Math.max(j7, j8);
            }
        }
        return j2 - j3;
    }

    public static long getStreamPositionUs(Player player, AdPlaybackState adPlaybackState) {
        Timeline currentTimeline = player.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -9223372036854775807L;
        }
        Timeline.Period period = currentTimeline.getPeriod(player.getCurrentPeriodIndex(), new Timeline.Period());
        if (!Util.areEqual(period.getAdsId(), adPlaybackState.adsId)) {
            return -9223372036854775807L;
        }
        if (!player.isPlayingAd()) {
            return getStreamPositionUsForContent(Util.msToUs(player.getCurrentPosition()) - period.getPositionInWindowUs(), -1, adPlaybackState);
        }
        return getStreamPositionUsForAd(Util.msToUs(player.getCurrentPosition()), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), adPlaybackState);
    }

    public static long getStreamPositionUsForContent(long j2, int i, AdPlaybackState adPlaybackState) {
        if (i == -1) {
            i = adPlaybackState.adGroupCount;
        }
        long j3 = 0;
        for (int i3 = adPlaybackState.removedAdGroupCount; i3 < i; i3++) {
            AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i3);
            long j4 = adGroup.timeUs;
            if (j4 == Long.MIN_VALUE || j4 > j2) {
                break;
            }
            long j5 = j4 + j3;
            for (int i4 = 0; i4 < getAdCountInGroup(adPlaybackState, i3); i4++) {
                j3 += adGroup.durationsUs[i4];
            }
            long j7 = adGroup.contentResumeOffsetUs;
            j3 -= j7;
            if (adGroup.timeUs + j7 > j2) {
                return Math.max(j5, j2 + j3);
            }
        }
        return j2 + j3;
    }

    public static int getAdCountInGroup(AdPlaybackState adPlaybackState, int i) {
        int i3 = adPlaybackState.getAdGroup(i).count;
        if (i3 == -1) {
            return 0;
        }
        return i3;
    }

    public static long getMediaPeriodPositionUs(long j2, MediaSource.MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        if (mediaPeriodId.isAd()) {
            return getMediaPeriodPositionUsForAd(j2, mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup, adPlaybackState);
        }
        return getMediaPeriodPositionUsForContent(j2, mediaPeriodId.nextAdGroupIndex, adPlaybackState);
    }

    public static long getMediaPeriodPositionUsForAd(long j2, int i, int i3, AdPlaybackState adPlaybackState) {
        int i4;
        AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i);
        long j3 = j2 - adGroup.timeUs;
        int i5 = adPlaybackState.removedAdGroupCount;
        while (true) {
            i4 = 0;
            if (i5 >= i) {
                break;
            }
            AdPlaybackState.AdGroup adGroup2 = adPlaybackState.getAdGroup(i5);
            while (i4 < getAdCountInGroup(adPlaybackState, i5)) {
                j3 -= adGroup2.durationsUs[i4];
                i4++;
            }
            j3 += adGroup2.contentResumeOffsetUs;
            i5++;
        }
        if (i3 < getAdCountInGroup(adPlaybackState, i)) {
            while (i4 < i3) {
                j3 -= adGroup.durationsUs[i4];
                i4++;
            }
        }
        return j3;
    }

    public static long getStreamPositionUsForAd(long j2, int i, int i3, AdPlaybackState adPlaybackState) {
        int i4;
        AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i);
        long j3 = j2 + adGroup.timeUs;
        int i5 = adPlaybackState.removedAdGroupCount;
        while (true) {
            i4 = 0;
            if (i5 >= i) {
                break;
            }
            AdPlaybackState.AdGroup adGroup2 = adPlaybackState.getAdGroup(i5);
            while (i4 < getAdCountInGroup(adPlaybackState, i5)) {
                j3 += adGroup2.durationsUs[i4];
                i4++;
            }
            j3 -= adGroup2.contentResumeOffsetUs;
            i5++;
        }
        if (i3 < getAdCountInGroup(adPlaybackState, i)) {
            while (i4 < i3) {
                j3 += adGroup.durationsUs[i4];
                i4++;
            }
        }
        return j3;
    }

    public static long getStreamPositionUs(long j2, MediaSource.MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        if (mediaPeriodId.isAd()) {
            return getStreamPositionUsForAd(j2, mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup, adPlaybackState);
        }
        return getStreamPositionUsForContent(j2, mediaPeriodId.nextAdGroupIndex, adPlaybackState);
    }
}
