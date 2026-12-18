package com.squareup.wire;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class ProtoAdapter<E> {
    public static final ProtoAdapter<Boolean> d;
    public static final ProtoAdapter<Integer> e;
    public static final ProtoAdapter<Integer> f;
    public static final ProtoAdapter<Integer> g;
    public static final ProtoAdapter<Integer> h;
    public static final ProtoAdapter<Integer> i;
    public static final ProtoAdapter<Long> j;
    public static final ProtoAdapter<Long> k;
    public static final ProtoAdapter<Long> l;
    public static final ProtoAdapter<Long> m;
    public static final ProtoAdapter<Long> n;
    public static final ProtoAdapter<Float> o;
    public static final ProtoAdapter<Double> p;
    public static final ProtoAdapter<String> q;
    public static final ProtoAdapter<ByteString> r;
    public final FieldEncoding a;
    public final Class<?> b;
    public ProtoAdapter<List<E>> c;

    public static final class EnumConstantNotFoundException extends IllegalArgumentException {
        public final int value;

        public EnumConstantNotFoundException(int i, Class<?> cls) {
            super("Unknown enum tag " + i + " for " + cls.getCanonicalName());
            this.value = i;
        }
    }

    public class e extends ProtoAdapter<List<E>> {
        public e(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public List<E> e(rb.b bVar) throws IOException {
            return Collections.singletonList(ProtoAdapter.this.e(bVar));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, List<E> list) {
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
        public int l(List<E> list) {
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public void k(rb.c cVar, int i, List<E> list) throws IOException {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ProtoAdapter.this.k(cVar, i, list.get(i2));
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
        public int m(int i, List<E> list) {
            int size = list.size();
            int iM = 0;
            for (int i2 = 0; i2 < size; i2++) {
                iM += ProtoAdapter.this.m(i, list.get(i2));
            }
            return iM;
        }
    }

    public static final class o<K, V> extends ProtoAdapter<Map.Entry<K, V>> {
        public final ProtoAdapter<K> s;
        public final ProtoAdapter<V> t;

        public o(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.s = protoAdapter;
            this.t = protoAdapter2;
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Map.Entry<K, V> e(rb.b bVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Map.Entry<K, V> entry) throws IOException {
            this.s.k(cVar, 1, entry.getKey());
            this.t.k(cVar, 2, entry.getValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Map.Entry<K, V> entry) {
            return this.s.m(1, entry.getKey()) + this.t.m(2, entry.getValue());
        }
    }

    public static final class p<K, V> extends ProtoAdapter<Map<K, V>> {
        public final o<K, V> s;

        public p(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.s = new o<>(protoAdapter, protoAdapter2);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Map<K, V> map) {
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
        public int l(Map<K, V> map) {
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Map<K, V> e(rb.b bVar) throws IOException {
            long jC = bVar.c();
            K kE = null;
            V vE = null;
            while (true) {
                int iF = bVar.f();
                if (iF == -1) {
                    break;
                }
                if (iF != 1) {
                    if (iF == 2) {
                        vE = this.s.t.e(bVar);
                    }
                } else {
                    kE = this.s.s.e(bVar);
                }
            }
            bVar.d(jC);
            if (kE != null) {
                if (vE != null) {
                    return Collections.singletonMap(kE, vE);
                }
                throw new IllegalStateException("Map entry with null value");
            }
            throw new IllegalStateException("Map entry with null key");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public void k(rb.c cVar, int i, Map<K, V> map) throws IOException {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                this.s.k(cVar, i, it.next());
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
        public int m(int i, Map<K, V> map) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            int iM = 0;
            while (it.hasNext()) {
                iM += this.s.m(i, it.next());
            }
            return iM;
        }
    }

    public abstract E e(rb.b bVar) throws IOException;

    public abstract void i(rb.c cVar, E e2) throws IOException;

    public abstract int l(E e2);

    public class a extends ProtoAdapter<Float> {
        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Float f) {
            return 4;
        }

        public a(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Float e(rb.b bVar) throws IOException {
            return Float.valueOf(Float.intBitsToFloat(bVar.i()));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Float f) throws IOException {
            cVar.l(Float.floatToIntBits(f.floatValue()));
        }
    }

    public class b extends ProtoAdapter<Double> {
        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Double d) {
            return 8;
        }

        public b(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Double e(rb.b bVar) throws IOException {
            return Double.valueOf(Double.longBitsToDouble(bVar.j()));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Double d) throws IOException {
            cVar.m(Double.doubleToLongBits(d.doubleValue()));
        }
    }

    public class c extends ProtoAdapter<String> {
        public c(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public String e(rb.b bVar) throws IOException {
            return bVar.k();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, String str) throws IOException {
            cVar.o(str);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(String str) {
            return rb.c.h(str);
        }
    }

    public class d extends ProtoAdapter<ByteString> {
        public d(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public ByteString e(rb.b bVar) throws IOException {
            return bVar.h();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, ByteString byteString) throws IOException {
            cVar.k(byteString);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(ByteString byteString) {
            return byteString.size();
        }
    }

    public class f extends ProtoAdapter<Boolean> {
        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Boolean bool) {
            return 1;
        }

        public f(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Boolean e(rb.b bVar) throws IOException {
            int iL = bVar.l();
            if (iL == 0) {
                return Boolean.FALSE;
            }
            if (iL == 1) {
                return Boolean.TRUE;
            }
            throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(iL)));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Boolean bool) throws IOException {
            cVar.q(bool.booleanValue() ? 1 : 0);
        }
    }

    public class g extends ProtoAdapter<Integer> {
        public g(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Integer e(rb.b bVar) throws IOException {
            return Integer.valueOf(bVar.l());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Integer num) throws IOException {
            cVar.n(num.intValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Integer num) {
            return rb.c.e(num.intValue());
        }
    }

    public class h extends ProtoAdapter<Integer> {
        public h(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Integer e(rb.b bVar) throws IOException {
            return Integer.valueOf(bVar.l());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Integer num) throws IOException {
            cVar.q(num.intValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Integer num) {
            return rb.c.i(num.intValue());
        }
    }

    public class i extends ProtoAdapter<Integer> {
        public i(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Integer e(rb.b bVar) throws IOException {
            return Integer.valueOf(rb.c.a(bVar.l()));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Integer num) throws IOException {
            cVar.q(rb.c.c(num.intValue()));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Integer num) {
            return rb.c.i(rb.c.c(num.intValue()));
        }
    }

    public class j extends ProtoAdapter<Integer> {
        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Integer num) {
            return 4;
        }

        public j(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Integer e(rb.b bVar) throws IOException {
            return Integer.valueOf(bVar.i());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Integer num) throws IOException {
            cVar.l(num.intValue());
        }
    }

    public class k extends ProtoAdapter<Long> {
        public k(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Long e(rb.b bVar) throws IOException {
            return Long.valueOf(bVar.m());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Long l) throws IOException {
            cVar.r(l.longValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Long l) {
            return rb.c.j(l.longValue());
        }
    }

    public class l extends ProtoAdapter<Long> {
        public l(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Long e(rb.b bVar) throws IOException {
            return Long.valueOf(bVar.m());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Long l) throws IOException {
            cVar.r(l.longValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Long l) {
            return rb.c.j(l.longValue());
        }
    }

    public class m extends ProtoAdapter<Long> {
        public m(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Long e(rb.b bVar) throws IOException {
            return Long.valueOf(rb.c.b(bVar.m()));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Long l) throws IOException {
            cVar.r(rb.c.d(l.longValue()));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Long l) {
            return rb.c.j(rb.c.d(l.longValue()));
        }
    }

    public class n extends ProtoAdapter<Long> {
        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Long l) {
            return 8;
        }

        public n(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Long e(rb.b bVar) throws IOException {
            return Long.valueOf(bVar.j());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(rb.c cVar, Long l) throws IOException {
            cVar.m(l.longValue());
        }
    }

    static {
        FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        d = new f(fieldEncoding, Boolean.class);
        e = new g(fieldEncoding, Integer.class);
        f = new h(fieldEncoding, Integer.class);
        g = new i(fieldEncoding, Integer.class);
        FieldEncoding fieldEncoding2 = FieldEncoding.FIXED32;
        j jVar = new j(fieldEncoding2, Integer.class);
        h = jVar;
        i = jVar;
        j = new k(fieldEncoding, Long.class);
        k = new l(fieldEncoding, Long.class);
        l = new m(fieldEncoding, Long.class);
        FieldEncoding fieldEncoding3 = FieldEncoding.FIXED64;
        n nVar = new n(fieldEncoding3, Long.class);
        m = nVar;
        n = nVar;
        o = new a(fieldEncoding2, Float.class);
        p = new b(fieldEncoding3, Double.class);
        FieldEncoding fieldEncoding4 = FieldEncoding.LENGTH_DELIMITED;
        q = new c(fieldEncoding4, String.class);
        r = new d(fieldEncoding4, ByteString.class);
    }

    public static <M> ProtoAdapter<M> n(Class<M> cls) {
        try {
            return (ProtoAdapter) cls.getField("ADAPTER").get(null);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            throw new IllegalArgumentException("failed to access " + cls.getName() + "#ADAPTER", e2);
        }
    }

    public static <E extends rb.e> rb.d<E> o(Class<E> cls) {
        return new rb.d<>(cls);
    }

    public static <K, V> ProtoAdapter<Map<K, V>> p(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
        return new p(protoAdapter, protoAdapter2);
    }

    public final ProtoAdapter<List<E>> a() {
        ProtoAdapter<List<E>> protoAdapter = this.c;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        ProtoAdapter<List<E>> protoAdapterB = b();
        this.c = protoAdapterB;
        return protoAdapterB;
    }

    public final ProtoAdapter<List<E>> b() {
        return new e(this.a, List.class);
    }

    public final E c(InputStream inputStream) throws IOException {
        rb.a.a(inputStream, "stream == null");
        return d(Okio.buffer(Okio.source(inputStream)));
    }

    public final E d(BufferedSource bufferedSource) throws IOException {
        rb.a.a(bufferedSource, "source == null");
        return e(new rb.b(bufferedSource));
    }

    public final E f(byte[] bArr) throws IOException {
        rb.a.a(bArr, "bytes == null");
        return d(new Buffer().write(bArr));
    }

    public final void g(OutputStream outputStream, E e2) throws IOException {
        rb.a.a(e2, "value == null");
        rb.a.a(outputStream, "stream == null");
        BufferedSink bufferedSinkBuffer = Okio.buffer(Okio.sink(outputStream));
        h(bufferedSinkBuffer, e2);
        bufferedSinkBuffer.emit();
    }

    public final void h(BufferedSink bufferedSink, E e2) throws IOException {
        rb.a.a(e2, "value == null");
        rb.a.a(bufferedSink, "sink == null");
        i(new rb.c(bufferedSink), e2);
    }

    public final byte[] j(E e2) {
        rb.a.a(e2, "value == null");
        Buffer buffer = new Buffer();
        try {
            h(buffer, e2);
            return buffer.readByteArray();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public void k(rb.c cVar, int i2, E e2) throws IOException {
        if (e2 == null) {
            return;
        }
        cVar.p(i2, this.a);
        if (this.a == FieldEncoding.LENGTH_DELIMITED) {
            cVar.q(l(e2));
        }
        i(cVar, e2);
    }

    public int m(int i2, E e2) {
        if (e2 == null) {
            return 0;
        }
        int iL = l(e2);
        if (this.a == FieldEncoding.LENGTH_DELIMITED) {
            iL += rb.c.i(iL);
        }
        return iL + rb.c.g(i2);
    }

    public ProtoAdapter(FieldEncoding fieldEncoding, Class<?> cls) {
        this.a = fieldEncoding;
        this.b = cls;
    }

    public String q(E e2) {
        return e2.toString();
    }
}
