package io.bidmachine.media3.extractor.text;

import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@UnstableApi
public interface Subtitle {
    List<Cue> getCues(long j2);

    long getEventTime(int i);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j2);
}
