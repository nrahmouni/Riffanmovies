package gi;

import kotlin.time.DurationUnit;
import wh.p;

/* JADX INFO: compiled from: DurationUnitJvm.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e {
    public static final double a(double d2, DurationUnit durationUnit, DurationUnit durationUnit2) {
        p.g(durationUnit, "sourceUnit");
        p.g(durationUnit2, "targetUnit");
        long jConvert = durationUnit2.getTimeUnit$kotlin_stdlib().convert(1L, durationUnit.getTimeUnit$kotlin_stdlib());
        return jConvert > 0 ? d2 * jConvert : d2 / durationUnit.getTimeUnit$kotlin_stdlib().convert(1L, durationUnit2.getTimeUnit$kotlin_stdlib());
    }

    public static final long b(long j, DurationUnit durationUnit, DurationUnit durationUnit2) {
        p.g(durationUnit, "sourceUnit");
        p.g(durationUnit2, "targetUnit");
        return durationUnit2.getTimeUnit$kotlin_stdlib().convert(j, durationUnit.getTimeUnit$kotlin_stdlib());
    }

    public static final long c(long j, DurationUnit durationUnit, DurationUnit durationUnit2) {
        p.g(durationUnit, "sourceUnit");
        p.g(durationUnit2, "targetUnit");
        return durationUnit2.getTimeUnit$kotlin_stdlib().convert(j, durationUnit.getTimeUnit$kotlin_stdlib());
    }
}
