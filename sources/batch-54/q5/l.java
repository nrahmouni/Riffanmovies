package q5;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;

/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class l extends h {
    public static final Class<?>[] b = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};
    public Object a;

    public l(Boolean bool) {
        x(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (this.a == null) {
            return lVar.a == null;
        }
        if (t(this) && t(lVar)) {
            return q().longValue() == lVar.q().longValue();
        }
        Object obj2 = this.a;
        if (!(obj2 instanceof Number) || !(lVar.a instanceof Number)) {
            return obj2.equals(lVar.a);
        }
        double dDoubleValue = q().doubleValue();
        double dDoubleValue2 = lVar.q().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public static boolean t(l lVar) {
        Object obj = lVar.a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public static boolean v(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : b) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (t(this)) {
            jDoubleToLongBits = q().longValue();
        } else {
            Object obj = this.a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(q().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public Boolean m() {
        return (Boolean) this.a;
    }

    public Number q() {
        Object obj = this.a;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }

    public boolean s() {
        return this.a instanceof Boolean;
    }

    public boolean u() {
        return this.a instanceof Number;
    }

    public boolean w() {
        return this.a instanceof String;
    }

    public void x(Object obj) {
        if (obj instanceof Character) {
            this.a = String.valueOf(((Character) obj).charValue());
        } else {
            s5.a.a((obj instanceof Number) || v(obj));
            this.a = obj;
        }
    }

    public l(Number number) {
        x(number);
    }

    public boolean l() {
        if (s()) {
            return m().booleanValue();
        }
        return Boolean.parseBoolean(r());
    }

    public double n() {
        if (u()) {
            return q().doubleValue();
        }
        return Double.parseDouble(r());
    }

    public int o() {
        if (u()) {
            return q().intValue();
        }
        return Integer.parseInt(r());
    }

    public long p() {
        if (u()) {
            return q().longValue();
        }
        return Long.parseLong(r());
    }

    public String r() {
        if (u()) {
            return q().toString();
        }
        if (s()) {
            return m().toString();
        }
        return (String) this.a;
    }

    public l(String str) {
        x(str);
    }
}
