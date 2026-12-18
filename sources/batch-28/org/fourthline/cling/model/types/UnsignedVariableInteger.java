package org.fourthline.cling.model.types;

import java.util.logging.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class UnsignedVariableInteger {
    public static final Logger b = Logger.getLogger(UnsignedVariableInteger.class.getName());
    public long a;

    public enum Bits {
        EIGHT(255),
        SIXTEEN(65535),
        TWENTYFOUR(16777215),
        THIRTYTWO(4294967295L);

        private long maxValue;

        public long getMaxValue() {
            return this.maxValue;
        }

        Bits(long j) {
            this.maxValue = j;
        }
    }

    public UnsignedVariableInteger() {
    }

    public abstract Bits a();

    public int b() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a == ((UnsignedVariableInteger) obj).a;
    }

    public UnsignedVariableInteger(long j) throws NumberFormatException {
        f(j);
    }

    public Long c() {
        return Long.valueOf(this.a);
    }

    public UnsignedVariableInteger d(boolean z) {
        if (this.a + 1 > a().getMaxValue()) {
            this.a = z ? 1L : 0L;
        } else {
            this.a++;
        }
        return this;
    }

    public int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return Long.toString(this.a);
    }

    public void e(long j) throws NumberFormatException {
        if (j >= b() && j <= a().getMaxValue()) {
            return;
        }
        throw new NumberFormatException("Value must be between " + b() + " and " + a().getMaxValue() + ": " + j);
    }

    public UnsignedVariableInteger f(long j) {
        e(j);
        this.a = j;
        return this;
    }

    public UnsignedVariableInteger(String str) throws NumberFormatException {
        if (str.startsWith("-")) {
            b.warning("Invalid negative integer value '" + str + "', assuming value 0!");
            str = "0";
        }
        f(Long.parseLong(str.trim()));
    }
}
