package com.squareup.wire;

import com.squareup.wire.Message;
import com.squareup.wire.Message.a;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.OutputStream;
import java.io.Serializable;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import rb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class Message<M extends Message<M, B>, B extends a<M, B>> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient ProtoAdapter<M> f40e;
    public final transient ByteString f;
    public transient int cachedSerializedSize = 0;
    public transient int hashCode = 0;

    public static abstract class a<M extends Message<M, B>, B extends a<M, B>> {
        public transient ByteString a = ByteString.EMPTY;
        public transient Buffer b;
        public transient c c;

        public abstract M c();

        public final ByteString d() {
            Buffer buffer = this.b;
            if (buffer != null) {
                this.a = buffer.readByteString();
                this.b = null;
                this.c = null;
            }
            return this.a;
        }

        public final a<M, B> e() {
            this.a = ByteString.EMPTY;
            Buffer buffer = this.b;
            if (buffer != null) {
                buffer.clear();
                this.b = null;
            }
            this.c = null;
            return this;
        }

        public final void f() {
            if (this.b == null) {
                Buffer buffer = new Buffer();
                this.b = buffer;
                c cVar = new c(buffer);
                this.c = cVar;
                try {
                    cVar.k(this.a);
                    this.a = ByteString.EMPTY;
                } catch (IOException unused) {
                    throw new AssertionError();
                }
            }
        }

        public final a<M, B> a(int i2, FieldEncoding fieldEncoding, Object obj) {
            f();
            try {
                fieldEncoding.rawProtoAdapter().k(this.c, i2, obj);
                return this;
            } catch (IOException unused) {
                throw new AssertionError();
            }
        }

        public final a<M, B> b(ByteString byteString) {
            if (byteString.size() > 0) {
                f();
                try {
                    this.c.k(byteString);
                } catch (IOException unused) {
                    throw new AssertionError();
                }
            }
            return this;
        }
    }

    public final void encode(BufferedSink bufferedSink) throws IOException {
        this.f40e.h(bufferedSink, this);
    }

    public abstract a<M, B> newBuilder();

    public final ProtoAdapter<M> adapter() {
        return this.f40e;
    }

    public final byte[] encode() {
        return this.f40e.j(this);
    }

    public String toString() {
        return this.f40e.q(this);
    }

    public final ByteString unknownFields() {
        ByteString byteString = this.f;
        return byteString != null ? byteString : ByteString.EMPTY;
    }

    public final Object writeReplace() throws ObjectStreamException {
        return new MessageSerializedForm(encode(), getClass());
    }

    public Message(ProtoAdapter<M> protoAdapter, ByteString byteString) {
        if (protoAdapter != null) {
            if (byteString != null) {
                this.f40e = protoAdapter;
                this.f = byteString;
                return;
            }
            throw new NullPointerException("unknownFields == null");
        }
        throw new NullPointerException("adapter == null");
    }

    public final void encode(OutputStream outputStream) throws IOException {
        this.f40e.g(outputStream, this);
    }

    public final M withoutUnknownFields() {
        return (M) newBuilder().e().c();
    }
}
