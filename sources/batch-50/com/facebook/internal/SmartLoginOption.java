package com.facebook.internal;

import java.util.Arrays;
import java.util.EnumSet;

/* JADX INFO: compiled from: SmartLoginOption.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum SmartLoginOption {
    None(0),
    Enabled(1),
    RequireConfirm(2);

    public static final a Companion = new a(null);
    public static final EnumSet<SmartLoginOption> a;
    private final long value;

    /* JADX INFO: compiled from: SmartLoginOption.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final EnumSet<SmartLoginOption> a(long j) {
            EnumSet<SmartLoginOption> enumSetNoneOf = EnumSet.noneOf(SmartLoginOption.class);
            for (SmartLoginOption smartLoginOption : SmartLoginOption.a) {
                if ((smartLoginOption.getValue() & j) != 0) {
                    enumSetNoneOf.add(smartLoginOption);
                }
            }
            wh.p.f(enumSetNoneOf, "result");
            return enumSetNoneOf;
        }
    }

    public static final EnumSet<SmartLoginOption> parseOptions(long j) {
        return Companion.a(j);
    }

    static {
        EnumSet<SmartLoginOption> enumSetAllOf = EnumSet.allOf(SmartLoginOption.class);
        wh.p.f(enumSetAllOf, "allOf(SmartLoginOption::class.java)");
        a = enumSetAllOf;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static SmartLoginOption[] valuesCustom() {
        SmartLoginOption[] smartLoginOptionArrValuesCustom = values();
        return (SmartLoginOption[]) Arrays.copyOf(smartLoginOptionArrValuesCustom, smartLoginOptionArrValuesCustom.length);
    }

    public final long getValue() {
        return this.value;
    }

    SmartLoginOption(long j) {
        this.value = j;
    }
}
