package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class TypeAdapters {
    public static final q5.o<String> A;
    public static final q5.o<BigDecimal> B;
    public static final q5.o<BigInteger> C;
    public static final q5.p D;
    public static final q5.o<StringBuilder> E;
    public static final q5.p F;
    public static final q5.o<StringBuffer> G;
    public static final q5.p H;
    public static final q5.o<URL> I;
    public static final q5.p J;
    public static final q5.o<URI> K;
    public static final q5.p L;
    public static final q5.o<InetAddress> M;
    public static final q5.p N;
    public static final q5.o<UUID> O;
    public static final q5.p P;
    public static final q5.o<Currency> Q;
    public static final q5.p R;
    public static final q5.p S;
    public static final q5.o<Calendar> T;
    public static final q5.p U;
    public static final q5.o<Locale> V;
    public static final q5.p W;
    public static final q5.o<q5.h> X;
    public static final q5.p Y;
    public static final q5.p Z;
    public static final q5.o<Class> a;
    public static final q5.p b;
    public static final q5.o<BitSet> c;
    public static final q5.p d;
    public static final q5.o<Boolean> e;
    public static final q5.o<Boolean> f;
    public static final q5.p g;
    public static final q5.o<Number> h;
    public static final q5.p i;
    public static final q5.o<Number> j;
    public static final q5.p k;
    public static final q5.o<Number> l;
    public static final q5.p m;
    public static final q5.o<AtomicInteger> n;
    public static final q5.p o;
    public static final q5.o<AtomicBoolean> p;
    public static final q5.p q;
    public static final q5.o<AtomicIntegerArray> r;
    public static final q5.p s;
    public static final q5.o<Number> t;
    public static final q5.o<Number> u;
    public static final q5.o<Number> v;
    public static final q5.o<Number> w;
    public static final q5.p x;
    public static final q5.o<Character> y;
    public static final q5.p z;

    public static class a extends q5.o<AtomicIntegerArray> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public AtomicIntegerArray b(JsonReader jsonReader) throws IOException {
            ArrayList arrayList = new ArrayList();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(jsonReader.nextInt()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            jsonReader.endArray();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
            jsonWriter.beginArray();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.value(atomicIntegerArray.get(i));
            }
            jsonWriter.endArray();
        }
    }

    public static class b0 extends q5.o<AtomicInteger> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public AtomicInteger b(JsonReader jsonReader) throws IOException {
            try {
                return new AtomicInteger(jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, AtomicInteger atomicInteger) throws IOException {
            jsonWriter.value(atomicInteger.get());
        }
    }

    public static class c0 extends q5.o<AtomicBoolean> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public AtomicBoolean b(JsonReader jsonReader) throws IOException {
            return new AtomicBoolean(jsonReader.nextBoolean());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, AtomicBoolean atomicBoolean) throws IOException {
            jsonWriter.value(atomicBoolean.get());
        }
    }

    public static final class d0<T extends Enum<T>> extends q5.o<T> {
        public final Map<String, T> a = new HashMap();
        public final Map<T, String> b = new HashMap();

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, T t) throws IOException {
            jsonWriter.value(t == null ? null : this.b.get(t));
        }

        public d0(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    r5.c cVar = (r5.c) cls.getField(strName).getAnnotation(r5.c.class);
                    if (cVar != null) {
                        strName = cVar.value();
                        for (String str : cVar.alternate()) {
                            this.a.put(str, t);
                        }
                    }
                    this.a.put(strName, t);
                    this.b.put(t, strName);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public T b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return this.a.get(jsonReader.nextString());
        }
    }

    public static class f extends q5.o<Character> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Character ch) throws IOException {
            jsonWriter.value(ch == null ? null : String.valueOf(ch));
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Character b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            if (strNextString.length() == 1) {
                return Character.valueOf(strNextString.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strNextString);
        }
    }

    public static class j extends q5.o<StringBuilder> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, StringBuilder sb) throws IOException {
            jsonWriter.value(sb == null ? null : sb.toString());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public StringBuilder b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return new StringBuilder(jsonReader.nextString());
        }
    }

    public static class k extends q5.o<Class> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Class b(JsonReader jsonReader) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    public static class l extends q5.o<StringBuffer> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
            jsonWriter.value(stringBuffer == null ? null : stringBuffer.toString());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public StringBuffer b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return new StringBuffer(jsonReader.nextString());
        }
    }

    public static class m extends q5.o<URL> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, URL url) throws IOException {
            jsonWriter.value(url == null ? null : url.toExternalForm());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public URL b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            if ("null".equals(strNextString)) {
                return null;
            }
            return new URL(strNextString);
        }
    }

    public static class n extends q5.o<URI> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, URI uri) throws IOException {
            jsonWriter.value(uri == null ? null : uri.toASCIIString());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public URI b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                String strNextString = jsonReader.nextString();
                if ("null".equals(strNextString)) {
                    return null;
                }
                return new URI(strNextString);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }
    }

    public static class o extends q5.o<InetAddress> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, InetAddress inetAddress) throws IOException {
            jsonWriter.value(inetAddress == null ? null : inetAddress.getHostAddress());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public InetAddress b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return InetAddress.getByName(jsonReader.nextString());
        }
    }

    public static class p extends q5.o<UUID> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, UUID uuid) throws IOException {
            jsonWriter.value(uuid == null ? null : uuid.toString());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public UUID b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return UUID.fromString(jsonReader.nextString());
        }
    }

    public static class r extends q5.o<Calendar> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Calendar calendar) throws IOException {
            if (calendar == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("year");
            jsonWriter.value(calendar.get(1));
            jsonWriter.name("month");
            jsonWriter.value(calendar.get(2));
            jsonWriter.name("dayOfMonth");
            jsonWriter.value(calendar.get(5));
            jsonWriter.name("hourOfDay");
            jsonWriter.value(calendar.get(11));
            jsonWriter.name("minute");
            jsonWriter.value(calendar.get(12));
            jsonWriter.name("second");
            jsonWriter.value(calendar.get(13));
            jsonWriter.endObject();
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Calendar b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (jsonReader.peek() != JsonToken.END_OBJECT) {
                String strNextName = jsonReader.nextName();
                int iNextInt = jsonReader.nextInt();
                if ("year".equals(strNextName)) {
                    i = iNextInt;
                } else if ("month".equals(strNextName)) {
                    i2 = iNextInt;
                } else if ("dayOfMonth".equals(strNextName)) {
                    i3 = iNextInt;
                } else if ("hourOfDay".equals(strNextName)) {
                    i4 = iNextInt;
                } else if ("minute".equals(strNextName)) {
                    i5 = iNextInt;
                } else if ("second".equals(strNextName)) {
                    i6 = iNextInt;
                }
            }
            jsonReader.endObject();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }
    }

    public static class s extends q5.o<Locale> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Locale locale) throws IOException {
            jsonWriter.value(locale == null ? null : locale.toString());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Locale b(JsonReader jsonReader) throws IOException {
            String strNextToken;
            String strNextToken2;
            String strNextToken3 = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.nextString(), "_");
            if (stringTokenizer.hasMoreElements()) {
                strNextToken = stringTokenizer.nextToken();
            } else {
                strNextToken = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                strNextToken2 = stringTokenizer.nextToken();
            } else {
                strNextToken2 = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                strNextToken3 = stringTokenizer.nextToken();
            }
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            if (strNextToken3 == null) {
                return new Locale(strNextToken, strNextToken2);
            }
            return new Locale(strNextToken, strNextToken2, strNextToken3);
        }
    }

    public static class t extends q5.o<q5.h> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public q5.h b(JsonReader jsonReader) throws IOException {
            switch (v.a[jsonReader.peek().ordinal()]) {
                case 1:
                    return new q5.l(new LazilyParsedNumber(jsonReader.nextString()));
                case 2:
                    return new q5.l(Boolean.valueOf(jsonReader.nextBoolean()));
                case 3:
                    return new q5.l(jsonReader.nextString());
                case 4:
                    jsonReader.nextNull();
                    return q5.i.a;
                case 5:
                    q5.e eVar = new q5.e();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        eVar.l(b(jsonReader));
                    }
                    jsonReader.endArray();
                    return eVar;
                case 6:
                    q5.j jVar = new q5.j();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        jVar.l(jsonReader.nextName(), b(jsonReader));
                    }
                    jsonReader.endObject();
                    return jVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, q5.h hVar) throws IOException {
            if (hVar == null || hVar.h()) {
                jsonWriter.nullValue();
                return;
            }
            if (hVar.j()) {
                q5.l lVarF = hVar.f();
                if (lVarF.u()) {
                    jsonWriter.value(lVarF.q());
                    return;
                } else if (lVarF.s()) {
                    jsonWriter.value(lVarF.l());
                    return;
                } else {
                    jsonWriter.value(lVarF.r());
                    return;
                }
            }
            if (hVar.g()) {
                jsonWriter.beginArray();
                Iterator it = hVar.c().iterator();
                while (it.hasNext()) {
                    d(jsonWriter, (q5.h) it.next());
                }
                jsonWriter.endArray();
                return;
            }
            if (!hVar.i()) {
                throw new IllegalArgumentException("Couldn't write " + hVar.getClass());
            }
            jsonWriter.beginObject();
            for (Map.Entry entry : hVar.e().entrySet()) {
                jsonWriter.name((String) entry.getKey());
                d(jsonWriter, (q5.h) entry.getValue());
            }
            jsonWriter.endObject();
        }
    }

    public static class u extends q5.o<BitSet> {
        /* JADX WARN: Code duplicated, block: B:15:0x002e */
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public BitSet b(JsonReader jsonReader) throws IOException {
            BitSet bitSet = new BitSet();
            jsonReader.beginArray();
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = 0;
            while (jsonTokenPeek != JsonToken.END_ARRAY) {
                int i2 = v.a[jsonTokenPeek.ordinal()];
                boolean zNextBoolean = true;
                if (i2 != 1) {
                    if (i2 == 2) {
                        zNextBoolean = jsonReader.nextBoolean();
                    } else {
                        if (i2 != 3) {
                            throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenPeek);
                        }
                        String strNextString = jsonReader.nextString();
                        try {
                            if (Integer.parseInt(strNextString) == 0) {
                                zNextBoolean = false;
                            }
                        } catch (NumberFormatException unused) {
                            throw new JsonSyntaxException("Error: Expecting: bitset number value (1, 0), Found: " + strNextString);
                        }
                    }
                } else if (jsonReader.nextInt() == 0) {
                    zNextBoolean = false;
                }
                if (zNextBoolean) {
                    bitSet.set(i);
                }
                i++;
                jsonTokenPeek = jsonReader.peek();
            }
            jsonReader.endArray();
            return bitSet;
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
            jsonWriter.beginArray();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.value(bitSet.get(i) ? 1L : 0L);
            }
            jsonWriter.endArray();
        }
    }

    public static class x extends q5.o<Boolean> {
        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.value(bool == null ? "null" : bool.toString());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Boolean b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return Boolean.valueOf(jsonReader.nextString());
        }
    }

    public static class a0 extends q5.o<Number> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Integer.valueOf(jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    public static class b extends q5.o<Number> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Long.valueOf(jsonReader.nextLong());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    public static class c extends q5.o<Number> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return Float.valueOf((float) jsonReader.nextDouble());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    public static class d extends q5.o<Number> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return Double.valueOf(jsonReader.nextDouble());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    public static class e extends q5.o<Number> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Number b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = v.a[jsonTokenPeek.ordinal()];
            if (i != 1 && i != 3) {
                if (i == 4) {
                    jsonReader.nextNull();
                    return null;
                }
                throw new JsonSyntaxException("Expecting number, got: " + jsonTokenPeek);
            }
            return new LazilyParsedNumber(jsonReader.nextString());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    public static class g extends q5.o<String> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public String b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            if (jsonTokenPeek == JsonToken.BOOLEAN) {
                return Boolean.toString(jsonReader.nextBoolean());
            }
            return jsonReader.nextString();
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, String str) throws IOException {
            jsonWriter.value(str);
        }
    }

    public static class h extends q5.o<BigDecimal> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public BigDecimal b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return new BigDecimal(jsonReader.nextString());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, BigDecimal bigDecimal) throws IOException {
            jsonWriter.value(bigDecimal);
        }
    }

    public static class i extends q5.o<BigInteger> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public BigInteger b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return new BigInteger(jsonReader.nextString());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, BigInteger bigInteger) throws IOException {
            jsonWriter.value(bigInteger);
        }
    }

    public static class q extends q5.o<Currency> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Currency b(JsonReader jsonReader) throws IOException {
            return Currency.getInstance(jsonReader.nextString());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Currency currency) throws IOException {
            jsonWriter.value(currency.getCurrencyCode());
        }
    }

    public static /* synthetic */ class v {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static class w extends q5.o<Boolean> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Boolean b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            if (jsonTokenPeek == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString()));
            }
            return Boolean.valueOf(jsonReader.nextBoolean());
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.value(bool);
        }
    }

    public static class y extends q5.o<Number> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Byte.valueOf((byte) jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    public static class z extends q5.o<Number> {
        @Override // q5.o
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Short.valueOf((short) jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // q5.o
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    static {
        q5.o<Class> oVarA = new k().a();
        a = oVarA;
        b = b(Class.class, oVarA);
        q5.o<BitSet> oVarA2 = new u().a();
        c = oVarA2;
        d = b(BitSet.class, oVarA2);
        w wVar = new w();
        e = wVar;
        f = new x();
        g = a(Boolean.TYPE, Boolean.class, wVar);
        y yVar = new y();
        h = yVar;
        i = a(Byte.TYPE, Byte.class, yVar);
        z zVar = new z();
        j = zVar;
        k = a(Short.TYPE, Short.class, zVar);
        a0 a0Var = new a0();
        l = a0Var;
        m = a(Integer.TYPE, Integer.class, a0Var);
        q5.o<AtomicInteger> oVarA3 = new b0().a();
        n = oVarA3;
        o = b(AtomicInteger.class, oVarA3);
        q5.o<AtomicBoolean> oVarA4 = new c0().a();
        p = oVarA4;
        q = b(AtomicBoolean.class, oVarA4);
        q5.o<AtomicIntegerArray> oVarA5 = new a().a();
        r = oVarA5;
        s = b(AtomicIntegerArray.class, oVarA5);
        t = new b();
        u = new c();
        v = new d();
        e eVar = new e();
        w = eVar;
        x = b(Number.class, eVar);
        f fVar = new f();
        y = fVar;
        z = a(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        A = gVar;
        B = new h();
        C = new i();
        D = b(String.class, gVar);
        j jVar = new j();
        E = jVar;
        F = b(StringBuilder.class, jVar);
        l lVar = new l();
        G = lVar;
        H = b(StringBuffer.class, lVar);
        m mVar = new m();
        I = mVar;
        J = b(URL.class, mVar);
        n nVar = new n();
        K = nVar;
        L = b(URI.class, nVar);
        o oVar = new o();
        M = oVar;
        N = e(InetAddress.class, oVar);
        p pVar = new p();
        O = pVar;
        P = b(UUID.class, pVar);
        q5.o<Currency> oVarA6 = new q().a();
        Q = oVarA6;
        R = b(Currency.class, oVarA6);
        S = new q5.p() { // from class: com.google.gson.internal.bind.TypeAdapters.26

            /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$26$a */
            public class a extends q5.o<Timestamp> {
                public final /* synthetic */ q5.o a;

                public a(q5.o oVar) {
                    this.a = oVar;
                }

                @Override // q5.o
                /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
                public Timestamp b(JsonReader jsonReader) throws IOException {
                    Date date = (Date) this.a.b(jsonReader);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }

                @Override // q5.o
                /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
                public void d(JsonWriter jsonWriter, Timestamp timestamp) throws IOException {
                    this.a.d(jsonWriter, timestamp);
                }
            }

            @Override // q5.p
            public <T> q5.o<T> a(Gson gson, v5.a<T> aVar) {
                if (aVar.c() != Timestamp.class) {
                    return null;
                }
                return new a(gson.getAdapter(Date.class));
            }
        };
        r rVar = new r();
        T = rVar;
        U = d(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        V = sVar;
        W = b(Locale.class, sVar);
        t tVar = new t();
        X = tVar;
        Y = e(q5.h.class, tVar);
        Z = new q5.p() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // q5.p
            public <T> q5.o<T> a(Gson gson, v5.a<T> aVar) {
                Class clsC = aVar.c();
                if (!Enum.class.isAssignableFrom(clsC) || clsC == Enum.class) {
                    return null;
                }
                if (!clsC.isEnum()) {
                    clsC = clsC.getSuperclass();
                }
                return new d0(clsC);
            }
        };
    }

    public static <TT> q5.p a(final Class<TT> cls, final Class<TT> cls2, final q5.o<? super TT> oVar) {
        return new q5.p() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + oVar + "]";
            }

            @Override // q5.p
            public <T> q5.o<T> a(Gson gson, v5.a<T> aVar) {
                Class clsC = aVar.c();
                if (clsC != cls && clsC != cls2) {
                    return null;
                }
                return oVar;
            }
        };
    }

    public static <TT> q5.p b(final Class<TT> cls, final q5.o<TT> oVar) {
        return new q5.p() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + oVar + "]";
            }

            @Override // q5.p
            public <T> q5.o<T> a(Gson gson, v5.a<T> aVar) {
                if (aVar.c() == cls) {
                    return oVar;
                }
                return null;
            }
        };
    }

    public static <TT> q5.p c(final v5.a<TT> aVar, final q5.o<TT> oVar) {
        return new q5.p() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // q5.p
            public <T> q5.o<T> a(Gson gson, v5.a<T> aVar2) {
                if (aVar2.equals(aVar)) {
                    return oVar;
                }
                return null;
            }
        };
    }

    public static <TT> q5.p d(final Class<TT> cls, final Class<? extends TT> cls2, final q5.o<? super TT> oVar) {
        return new q5.p() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + oVar + "]";
            }

            @Override // q5.p
            public <T> q5.o<T> a(Gson gson, v5.a<T> aVar) {
                Class clsC = aVar.c();
                if (clsC != cls && clsC != cls2) {
                    return null;
                }
                return oVar;
            }
        };
    }

    public static <T1> q5.p e(final Class<T1> cls, final q5.o<T1> oVar) {
        return new q5.p() { // from class: com.google.gson.internal.bind.TypeAdapters.35

            /* JADX INFO: Add missing generic type declarations: [T1] */
            /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$35$a */
            public class a<T1> extends q5.o<T1> {
                public final /* synthetic */ Class a;

                public a(Class cls) {
                    this.a = cls;
                }

                @Override // q5.o
                public T1 b(JsonReader jsonReader) throws IOException {
                    T1 t1 = (T1) oVar.b(jsonReader);
                    if (t1 == null || this.a.isInstance(t1)) {
                        return t1;
                    }
                    throw new JsonSyntaxException("Expected a " + this.a.getName() + " but was " + t1.getClass().getName());
                }

                @Override // q5.o
                public void d(JsonWriter jsonWriter, T1 t1) throws IOException {
                    oVar.d(jsonWriter, t1);
                }
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + oVar + "]";
            }

            @Override // q5.p
            public <T2> q5.o<T2> a(Gson gson, v5.a<T2> aVar) {
                Class<?> clsC = aVar.c();
                if (!cls.isAssignableFrom(clsC)) {
                    return null;
                }
                return new a(clsC);
            }
        };
    }
}
