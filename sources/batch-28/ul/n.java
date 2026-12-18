package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: IntegerDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class n extends org.fourthline.cling.model.types.a<Integer> {
    public int b;

    public boolean d(Class cls) {
        return cls == Integer.TYPE || Integer.class.isAssignableFrom(cls);
    }

    public int i() {
        return this.b;
    }

    /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
    public boolean f(Integer num) {
        return num == null || (num.intValue() >= k() && num.intValue() <= j());
    }

    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public Integer c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            Integer numValueOf = Integer.valueOf(Integer.parseInt(str.trim()));
            if (f(numValueOf)) {
                return numValueOf;
            }
            throw new InvalidValueException("Not a " + i() + " byte(s) integer: " + str);
        } catch (NumberFormatException e) {
            if (str.equals("NOT_IMPLEMENTED")) {
                return Integer.valueOf(j());
            }
            throw new InvalidValueException("Can't convert string to number: " + str, e);
        }
    }

    public n(int i) {
        this.b = i;
    }

    public int j() {
        int i = i();
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    return Integer.MAX_VALUE;
                }
                throw new IllegalArgumentException("Invalid integer byte size: " + i());
            }
            return 32767;
        }
        return 127;
    }

    public int k() {
        int i = i();
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    return Integer.MIN_VALUE;
                }
                throw new IllegalArgumentException("Invalid integer byte size: " + i());
            }
            return -32768;
        }
        return -128;
    }
}
