package io.bidmachine.media3.exoplayer.upstream.experimental;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@UnstableApi
public class SlidingPercentileBandwidthStatistic implements BandwidthStatistic {
    public static final int DEFAULT_MAX_SAMPLES_COUNT = 10;
    public static final double DEFAULT_PERCENTILE = 0.5d;
    private long bitrateEstimate;
    private final int maxSampleCount;
    private final double percentile;
    private final ArrayDeque<a> samples;
    private final TreeSet<a> sortedSamples;
    private double weightSum;

    public static class a implements Comparable<a> {
        private final long bitrate;
        private final double weight;

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            return Util.compareLong(this.bitrate, aVar.bitrate);
        }

        public a(long j2, double d) {
            this.bitrate = j2;
            this.weight = d;
        }
    }

    public SlidingPercentileBandwidthStatistic() {
        this(10, 0.5d);
    }

    public SlidingPercentileBandwidthStatistic(int i, double d) {
        Assertions.checkArgument(d >= 0.0d && d <= 1.0d);
        this.maxSampleCount = i;
        this.percentile = d;
        this.samples = new ArrayDeque<>();
        this.sortedSamples = new TreeSet<>();
        this.bitrateEstimate = Long.MIN_VALUE;
    }

    private long calculateBitrateEstimate() {
        if (this.samples.isEmpty()) {
            return Long.MIN_VALUE;
        }
        double d = this.weightSum * this.percentile;
        double d2 = 0.0d;
        long j2 = 0;
        double d3 = 0.0d;
        for (a aVar : this.sortedSamples) {
            double d4 = d2 + (aVar.weight / 2.0d);
            if (d4 >= d) {
                return j2 == 0 ? aVar.bitrate : j2 + ((long) (((aVar.bitrate - j2) * (d - d3)) / (d4 - d3)));
            }
            j2 = aVar.bitrate;
            d2 = (aVar.weight / 2.0d) + d4;
            d3 = d4;
        }
        return j2;
    }

    public void addSample(long j2, long j5) {
        while (this.samples.size() >= this.maxSampleCount) {
            a aVarRemove = this.samples.remove();
            this.sortedSamples.remove(aVarRemove);
            this.weightSum -= aVarRemove.weight;
        }
        double dSqrt = Math.sqrt(j2);
        a aVar = new a((j2 * 8000000) / j5, dSqrt);
        this.samples.add(aVar);
        this.sortedSamples.add(aVar);
        this.weightSum += dSqrt;
        this.bitrateEstimate = calculateBitrateEstimate();
    }

    public long getBandwidthEstimate() {
        return this.bitrateEstimate;
    }

    public void reset() {
        this.samples.clear();
        this.sortedSamples.clear();
        this.weightSum = 0.0d;
        this.bitrateEstimate = Long.MIN_VALUE;
    }
}
