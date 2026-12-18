package io.bidmachine.media3.exoplayer.upstream;

import io.bidmachine.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import re.d;
import re.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@UnstableApi
public class SlidingPercentile {
    private static final int MAX_RECYCLED_SAMPLES = 5;
    private static final int SORT_ORDER_BY_INDEX = 1;
    private static final int SORT_ORDER_BY_VALUE = 0;
    private static final int SORT_ORDER_NONE = -1;
    private final int maxWeight;
    private int nextSampleIndex;
    private int recycledSampleCount;
    private int totalWeight;
    private static final Comparator<b> INDEX_COMPARATOR = new d();
    private static final Comparator<b> VALUE_COMPARATOR = new e();
    private final b[] recycledSamples = new b[5];
    private final ArrayList<b> samples = new ArrayList<>();
    private int currentSortOrder = -1;

    public static class b {
        public int index;
        public float value;
        public int weight;

        private b() {
        }
    }

    private void ensureSortedByIndex() {
        if (this.currentSortOrder != 1) {
            Collections.sort(this.samples, INDEX_COMPARATOR);
            this.currentSortOrder = 1;
        }
    }

    private void ensureSortedByValue() {
        if (this.currentSortOrder != 0) {
            Collections.sort(this.samples, VALUE_COMPARATOR);
            this.currentSortOrder = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(b bVar, b bVar2) {
        return bVar.index - bVar2.index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$1(b bVar, b bVar2) {
        return Float.compare(bVar.value, bVar2.value);
    }

    public void reset() {
        this.samples.clear();
        this.currentSortOrder = -1;
        this.nextSampleIndex = 0;
        this.totalWeight = 0;
    }

    public SlidingPercentile(int i) {
        this.maxWeight = i;
    }

    public void addSample(int i, float f) {
        b bVar;
        ensureSortedByIndex();
        int i2 = this.recycledSampleCount;
        if (i2 > 0) {
            b[] bVarArr = this.recycledSamples;
            int i3 = i2 - 1;
            this.recycledSampleCount = i3;
            bVar = bVarArr[i3];
        } else {
            bVar = new b();
        }
        int i5 = this.nextSampleIndex;
        this.nextSampleIndex = i5 + 1;
        bVar.index = i5;
        bVar.weight = i;
        bVar.value = f;
        this.samples.add(bVar);
        this.totalWeight += i;
        while (true) {
            int i6 = this.totalWeight;
            int i7 = this.maxWeight;
            if (i6 > i7) {
                int i10 = i6 - i7;
                b bVar2 = this.samples.get(0);
                int i11 = bVar2.weight;
                if (i11 <= i10) {
                    this.totalWeight -= i11;
                    this.samples.remove(0);
                    int i12 = this.recycledSampleCount;
                    if (i12 < 5) {
                        b[] bVarArr2 = this.recycledSamples;
                        this.recycledSampleCount = i12 + 1;
                        bVarArr2[i12] = bVar2;
                    }
                } else {
                    bVar2.weight = i11 - i10;
                    this.totalWeight -= i10;
                }
            } else {
                return;
            }
        }
    }

    public float getPercentile(float f) {
        ensureSortedByValue();
        float f2 = f * this.totalWeight;
        int i = 0;
        for (int i2 = 0; i2 < this.samples.size(); i2++) {
            b bVar = this.samples.get(i2);
            i += bVar.weight;
            if (i >= f2) {
                return bVar.value;
            }
        }
        if (this.samples.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<b> arrayList = this.samples;
        return arrayList.get(arrayList.size() - 1).value;
    }
}
