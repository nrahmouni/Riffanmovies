package org.fourthline.cling.model.types;

import java.net.URI;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import ul.a0;
import ul.b0;
import ul.c0;
import ul.d0;
import ul.e;
import ul.i;
import ul.k;
import ul.l;
import ul.n;
import ul.t;
import ul.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface Datatype<V> {

    public enum Builtin {
        UI1("ui1", new c0()),
        UI2("ui2", new d0()),
        UI4("ui4", new b0()),
        I1("i1", new n(1)),
        I2("i2", new n(2)),
        I2_SHORT("i2", new t()),
        I4("i4", new n(4)),
        INT("int", new n(4)),
        R4("r4", new l()),
        R8("r8", new k()),
        NUMBER("number", new k()),
        FIXED144("fixed.14.4", new k()),
        FLOAT("float", new k()),
        CHAR("char", new e()),
        STRING("string", new v()),
        DATE("date", new i(new String[]{"yyyy-MM-dd"}, "yyyy-MM-dd")),
        DATETIME("dateTime", new i(new String[]{"yyyy-MM-dd", "yyyy-MM-dd'T'HH:mm:ss"}, "yyyy-MM-dd'T'HH:mm:ss")),
        DATETIME_TZ("dateTime.tz", new i(new String[]{"yyyy-MM-dd", "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd'T'HH:mm:ssZ"}, "yyyy-MM-dd'T'HH:mm:ssZ")),
        TIME("time", new i(new String[]{"HH:mm:ss"}, "HH:mm:ss")),
        TIME_TZ("time.tz", new i(new String[]{"HH:mm:ssZ", "HH:mm:ss"}, "HH:mm:ssZ")),
        BOOLEAN("boolean", new ul.c()),
        BIN_BASE64("bin.base64", new ul.a()),
        BIN_HEX("bin.hex", new ul.b()),
        URI("uri", new a0()),
        UUID("uuid", new v());

        public static Map<String, Builtin> a = new HashMap<String, Builtin>() { // from class: org.fourthline.cling.model.types.Datatype.Builtin.1
            {
                for (Builtin builtin : Builtin.values()) {
                    String descriptorName = builtin.getDescriptorName();
                    Locale locale = Locale.ROOT;
                    if (!containsKey(descriptorName.toLowerCase(locale))) {
                        put(builtin.getDescriptorName().toLowerCase(locale), builtin);
                    }
                }
            }
        };
        private Datatype datatype;
        private String descriptorName;

        public static Builtin getByDescriptorName(String str) {
            if (str == null) {
                return null;
            }
            return a.get(str.toLowerCase(Locale.ROOT));
        }

        public static boolean isNumeric(Builtin builtin) {
            return builtin != null && (builtin.equals(UI1) || builtin.equals(UI2) || builtin.equals(UI4) || builtin.equals(I1) || builtin.equals(I2) || builtin.equals(I4) || builtin.equals(INT));
        }

        public Datatype getDatatype() {
            return this.datatype;
        }

        public String getDescriptorName() {
            return this.descriptorName;
        }

        Builtin(String str, a aVar) {
            aVar.h(this);
            this.descriptorName = str;
            this.datatype = aVar;
        }
    }

    /* JADX WARN: Enum visitor error
    ny4cht.hn6rpj: Init of enum field 'BOOLEAN' uses external variables
    	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:133)
    	at jadx.core.dex.visitors.EnumVisitor.gr6q53(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:80)
    	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:46)
    	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:139)
    	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Default {
        public static final Default BOOLEAN;
        public static final Default BOOLEAN_PRIMITIVE;
        public static final Default BYTES;
        public static final Default CALENDAR;
        public static final Default CHAR;
        public static final Default CHAR_PRIMITIVE;
        public static final Default DOUBLE;
        public static final Default DOUBLE_PRIMTIIVE;
        public static final Default FLOAT;
        public static final Default FLOAT_PRIMITIVE;
        public static final Default INTEGER;
        public static final Default INTEGER_PRIMITIVE;
        public static final Default SHORT;
        public static final Default SHORT_PRIMITIVE;
        public static final Default STRING;
        public static final Default UNSIGNED_INTEGER_FOUR_BYTES;
        public static final Default UNSIGNED_INTEGER_ONE_BYTE;
        public static final Default UNSIGNED_INTEGER_TWO_BYTES;
        public static final Default URI;
        public static final /* synthetic */ Default[] a;
        private Builtin builtinType;
        private Class javaType;

        static {
            Builtin builtin = Builtin.BOOLEAN;
            Default r0 = new Default("BOOLEAN", 0, Boolean.class, builtin);
            BOOLEAN = r0;
            Default r1 = new Default("BOOLEAN_PRIMITIVE", 1, Boolean.TYPE, builtin);
            BOOLEAN_PRIMITIVE = r1;
            Builtin builtin2 = Builtin.I2_SHORT;
            Default r2 = new Default("SHORT", 2, Short.class, builtin2);
            SHORT = r2;
            Default r3 = new Default("SHORT_PRIMITIVE", 3, Short.TYPE, builtin2);
            SHORT_PRIMITIVE = r3;
            Builtin builtin3 = Builtin.I4;
            Default r5 = new Default("INTEGER", 4, Integer.class, builtin3);
            INTEGER = r5;
            Default r7 = new Default("INTEGER_PRIMITIVE", 5, Integer.TYPE, builtin3);
            INTEGER_PRIMITIVE = r7;
            Default r9 = new Default("UNSIGNED_INTEGER_ONE_BYTE", 6, c.class, Builtin.UI1);
            UNSIGNED_INTEGER_ONE_BYTE = r9;
            Default r11 = new Default("UNSIGNED_INTEGER_TWO_BYTES", 7, d.class, Builtin.UI2);
            UNSIGNED_INTEGER_TWO_BYTES = r11;
            Default r13 = new Default("UNSIGNED_INTEGER_FOUR_BYTES", 8, b.class, Builtin.UI4);
            UNSIGNED_INTEGER_FOUR_BYTES = r13;
            Builtin builtin4 = Builtin.R4;
            Default r12 = new Default("FLOAT", 9, Float.class, builtin4);
            FLOAT = r12;
            Default r10 = new Default("FLOAT_PRIMITIVE", 10, Float.TYPE, builtin4);
            FLOAT_PRIMITIVE = r10;
            Builtin builtin5 = Builtin.FLOAT;
            Default r14 = new Default("DOUBLE", 11, Double.class, builtin5);
            DOUBLE = r14;
            Default r15 = new Default("DOUBLE_PRIMTIIVE", 12, Double.TYPE, builtin5);
            DOUBLE_PRIMTIIVE = r15;
            Builtin builtin6 = Builtin.CHAR;
            Default r4 = new Default("CHAR", 13, Character.class, builtin6);
            CHAR = r4;
            Default r16 = new Default("CHAR_PRIMITIVE", 14, Character.TYPE, builtin6);
            CHAR_PRIMITIVE = r16;
            Default r17 = new Default("STRING", 15, String.class, Builtin.STRING);
            STRING = r17;
            Default r18 = new Default("CALENDAR", 16, Calendar.class, Builtin.DATETIME);
            CALENDAR = r18;
            Default r19 = new Default("BYTES", 17, byte[].class, Builtin.BIN_BASE64);
            BYTES = r19;
            Default r20 = new Default("URI", 18, URI.class, Builtin.URI);
            URI = r20;
            a = new Default[]{r0, r1, r2, r3, r5, r7, r9, r11, r13, r12, r10, r14, r15, r4, r16, r17, r18, r19, r20};
        }

        public static Default valueOf(String str) {
            return (Default) Enum.valueOf(Default.class, str);
        }

        public static Default[] values() {
            return (Default[]) a.clone();
        }

        public Builtin getBuiltinType() {
            return this.builtinType;
        }

        public Class getJavaType() {
            return this.javaType;
        }

        @Override // java.lang.Enum
        public String toString() {
            return getJavaType() + " => " + getBuiltinType();
        }

        public Default(String str, int i, Class cls, Builtin builtin) {
            super(str, i);
            this.javaType = cls;
            this.builtinType = builtin;
        }

        public static Default getByJavaType(Class cls) {
            for (Default r3 : values()) {
                if (r3.getJavaType().equals(cls)) {
                    return r3;
                }
            }
            return null;
        }
    }

    String a();

    Builtin b();

    V c(String str) throws InvalidValueException;

    boolean d(Class cls);

    String e(V v) throws InvalidValueException;

    boolean f(V v);
}
