package io.bidmachine.rendering.model;

import java.util.List;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class BrokenCreativeEvent {
    private final double a;
    private final int b;
    private final String c;
    private final long d;
    private final List e;

    public BrokenCreativeEvent(double d, int i, String str, long j, List<BrokenCreativeAlgorithmResult> list) {
        p.g(str, "adElementName");
        p.g(list, "algorithmResults");
        this.a = d;
        this.b = i;
        this.c = str;
        this.d = j;
        this.e = list;
    }

    public final double component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final long component4() {
        return this.d;
    }

    public final List<BrokenCreativeAlgorithmResult> component5() {
        return this.e;
    }

    public final BrokenCreativeEvent copy(double d, int i, String str, long j, List<BrokenCreativeAlgorithmResult> list) {
        p.g(str, "adElementName");
        p.g(list, "algorithmResults");
        return new BrokenCreativeEvent(d, i, str, j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!p.b(BrokenCreativeEvent.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        p.e(obj, "null cannot be cast to non-null type io.bidmachine.rendering.model.BrokenCreativeEvent");
        BrokenCreativeEvent brokenCreativeEvent = (BrokenCreativeEvent) obj;
        return this.a == brokenCreativeEvent.a && this.b == brokenCreativeEvent.b && p.b(this.c, brokenCreativeEvent.c);
    }

    public final String getAdElementName() {
        return this.c;
    }

    public final int getAdPhaseSequence() {
        return this.b;
    }

    public final List<BrokenCreativeAlgorithmResult> getAlgorithmResults() {
        return this.e;
    }

    public final long getDurationMs() {
        return this.d;
    }

    public int hashCode() {
        return (((Double.hashCode(this.a) * 31) + this.b) * 31) + this.c.hashCode();
    }

    public final double isBroken() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("isBroken - ");
        sb.append(this.a);
        sb.append(" (");
        sb.append(this.a == 1.0d);
        sb.append("), adPhaseSequence - ");
        sb.append(this.b);
        sb.append(", adElementName - ");
        sb.append(this.c);
        sb.append(", durationMs - ");
        sb.append(this.d);
        return sb.toString();
    }
}
