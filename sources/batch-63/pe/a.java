package pe;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.extractor.text.CuesWithTiming;

/* JADX INFO: compiled from: CuesResolver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface a {
    boolean addCues(CuesWithTiming cuesWithTiming, long j2);

    void clear();

    void discardCuesBeforeTimeUs(long j2);

    ImmutableList<Cue> getCuesAtTimeUs(long j2);

    long getNextCueChangeTimeUs(long j2);

    long getPreviousCueChangeTimeUs(long j2);
}
