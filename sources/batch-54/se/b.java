package se;

import io.bidmachine.media3.common.util.Clock;
import io.bidmachine.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import java.util.Deque;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class b implements SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction {
    public final /* synthetic */ long a;
    public final /* synthetic */ Clock b;

    public /* synthetic */ b(long j4, Clock clock) {
        this.a = j4;
        this.b = clock;
    }

    public final boolean shouldEvictSample(Deque deque) {
        return SlidingWeightedAverageBandwidthStatistic.a(this.a, this.b, deque);
    }
}
