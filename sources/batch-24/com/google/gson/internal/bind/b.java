package com.google.gson.internal.bind;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import q5.e;
import q5.h;
import q5.i;
import q5.j;
import q5.l;

/* JADX INFO: compiled from: JsonTreeWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b extends JsonWriter {
    public static final Writer d = new a();
    public static final l e = new l("closed");
    public final List<h> a;
    public String b;
    public h c;

    /* JADX INFO: compiled from: JsonTreeWriter.java */
    public static class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
    }

    public JsonWriter value(String str) throws IOException {
        if (str == null) {
            return nullValue();
        }
        i(new l(str));
        return this;
    }

    public b() {
        super(d);
        this.a = new ArrayList();
        this.c = i.a;
    }

    public JsonWriter beginArray() throws IOException {
        e eVar = new e();
        i(eVar);
        this.a.add(eVar);
        return this;
    }

    public JsonWriter beginObject() throws IOException {
        j jVar = new j();
        i(jVar);
        this.a.add(jVar);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.a.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.a.add(e);
    }

    public h d() {
        if (this.a.isEmpty()) {
            return this.c;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.a);
    }

    public JsonWriter endArray() throws IOException {
        if (this.a.isEmpty() || this.b != null) {
            throw new IllegalStateException();
        }
        if (!(h() instanceof e)) {
            throw new IllegalStateException();
        }
        List<h> list = this.a;
        list.remove(list.size() - 1);
        return this;
    }

    public JsonWriter endObject() throws IOException {
        if (this.a.isEmpty() || this.b != null) {
            throw new IllegalStateException();
        }
        if (!(h() instanceof j)) {
            throw new IllegalStateException();
        }
        List<h> list = this.a;
        list.remove(list.size() - 1);
        return this;
    }

    public final h h() {
        List<h> list = this.a;
        return list.get(list.size() - 1);
    }

    public final void i(h hVar) {
        if (this.b != null) {
            if (!hVar.h() || getSerializeNulls()) {
                ((j) h()).l(this.b, hVar);
            }
            this.b = null;
            return;
        }
        if (this.a.isEmpty()) {
            this.c = hVar;
            return;
        }
        h hVarH = h();
        if (!(hVarH instanceof e)) {
            throw new IllegalStateException();
        }
        ((e) hVarH).l(hVar);
    }

    public JsonWriter name(String str) throws IOException {
        if (this.a.isEmpty() || this.b != null) {
            throw new IllegalStateException();
        }
        if (!(h() instanceof j)) {
            throw new IllegalStateException();
        }
        this.b = str;
        return this;
    }

    public JsonWriter nullValue() throws IOException {
        i(i.a);
        return this;
    }

    public JsonWriter value(boolean z) throws IOException {
        i(new l(Boolean.valueOf(z)));
        return this;
    }

    public JsonWriter value(Boolean bool) throws IOException {
        if (bool == null) {
            return nullValue();
        }
        i(new l(bool));
        return this;
    }

    public JsonWriter value(double d2) throws IOException {
        if (!isLenient() && (Double.isNaN(d2) || Double.isInfinite(d2))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d2);
        }
        i(new l(Double.valueOf(d2)));
        return this;
    }

    public JsonWriter value(long j) throws IOException {
        i(new l(Long.valueOf(j)));
        return this;
    }

    public JsonWriter value(Number number) throws IOException {
        if (number == null) {
            return nullValue();
        }
        if (!isLenient()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        i(new l(number));
        return this;
    }
}
