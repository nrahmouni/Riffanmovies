package io.bidmachine.media3.extractor.text;

import io.bidmachine.media3.common.util.Consumer;
import io.bidmachine.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@UnstableApi
public class LegacySubtitleUtil {
    private LegacySubtitleUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b */
    public static void toCuesWithTiming(Subtitle subtitle, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) {
        boolean z;
        int startIndex = getStartIndex(subtitle, outputOptions.startTimeUs);
        if (outputOptions.startTimeUs == -9223372036854775807L || startIndex >= subtitle.getEventTimeCount()) {
            z = false;
        } else {
            List cues = subtitle.getCues(outputOptions.startTimeUs);
            long eventTime = subtitle.getEventTime(startIndex);
            if (cues.isEmpty()) {
                z = false;
            } else {
                long j2 = outputOptions.startTimeUs;
                if (j2 < eventTime) {
                    consumer.accept(new CuesWithTiming(cues, j2, eventTime - j2));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i = startIndex; i < subtitle.getEventTimeCount(); i++) {
            outputSubtitleEvent(subtitle, i, consumer);
        }
        if (outputOptions.outputAllCues) {
            if (z) {
                startIndex--;
            }
            for (int i3 = 0; i3 < startIndex; i3++) {
                outputSubtitleEvent(subtitle, i3, consumer);
            }
            if (z) {
                consumer.accept(new CuesWithTiming(subtitle.getCues(outputOptions.startTimeUs), subtitle.getEventTime(startIndex), outputOptions.startTimeUs - subtitle.getEventTime(startIndex)));
            }
        }
    }

    private static void outputSubtitleEvent(Subtitle subtitle, int i, Consumer<CuesWithTiming> consumer) {
        long eventTime = subtitle.getEventTime(i);
        List cues = subtitle.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i != subtitle.getEventTimeCount() - 1) {
            long eventTime2 = subtitle.getEventTime(i + 1) - subtitle.getEventTime(i);
            if (eventTime2 > 0) {
                consumer.accept(new CuesWithTiming(cues, eventTime, eventTime2));
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    private static int getStartIndex(Subtitle subtitle, long j2) {
        if (j2 == -9223372036854775807L) {
            return 0;
        }
        int nextEventTimeIndex = subtitle.getNextEventTimeIndex(j2);
        if (nextEventTimeIndex == -1) {
            nextEventTimeIndex = subtitle.getEventTimeCount();
        }
        if (nextEventTimeIndex > 0 && subtitle.getEventTime(nextEventTimeIndex - 1) == j2) {
            return nextEventTimeIndex - 1;
        }
        return nextEventTimeIndex;
    }
}
