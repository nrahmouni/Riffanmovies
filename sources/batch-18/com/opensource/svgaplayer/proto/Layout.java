package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okio.ByteString;
import rb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Layout extends Message<Layout, a> {
    public static final ProtoAdapter<Layout> ADAPTER = new b();
    public static final Float DEFAULT_HEIGHT;
    public static final Float DEFAULT_WIDTH;
    public static final Float DEFAULT_X;
    public static final Float DEFAULT_Y;
    private static final long serialVersionUID = 0;
    public final Float height;
    public final Float width;
    public final Float x;
    public final Float y;

    public static final class a extends Message.a<Layout, a> {
        public Float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Float f15e;
        public Float f;
        public Float g;

        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public Layout c() {
            return new Layout(this.d, this.f15e, this.f, this.g, super.d());
        }

        public a h(Float f) {
            this.g = f;
            return this;
        }

        public a i(Float f) {
            this.f = f;
            return this;
        }

        public a j(Float f) {
            this.d = f;
            return this;
        }

        public a k(Float f) {
            this.f15e = f;
            return this;
        }
    }

    public static final class b extends ProtoAdapter<Layout> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, Layout.class);
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Layout e(rb.b bVar) throws IOException {
            a aVar = new a();
            long jC = bVar.c();
            while (true) {
                int iF = bVar.f();
                if (iF == -1) {
                    bVar.d(jC);
                    return aVar.c();
                }
                if (iF == 1) {
                    aVar.j((Float) ProtoAdapter.o.e(bVar));
                } else if (iF == 2) {
                    aVar.k((Float) ProtoAdapter.o.e(bVar));
                } else if (iF == 3) {
                    aVar.i((Float) ProtoAdapter.o.e(bVar));
                } else if (iF != 4) {
                    FieldEncoding fieldEncodingG = bVar.g();
                    aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                } else {
                    aVar.h((Float) ProtoAdapter.o.e(bVar));
                }
            }
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(c cVar, Layout layout) throws IOException {
            Float f = layout.x;
            if (f != null) {
                ProtoAdapter.o.k(cVar, 1, f);
            }
            Float f2 = layout.y;
            if (f2 != null) {
                ProtoAdapter.o.k(cVar, 2, f2);
            }
            Float f3 = layout.width;
            if (f3 != null) {
                ProtoAdapter.o.k(cVar, 3, f3);
            }
            Float f4 = layout.height;
            if (f4 != null) {
                ProtoAdapter.o.k(cVar, 4, f4);
            }
            cVar.k(layout.unknownFields());
        }

        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Layout layout) {
            Float f = layout.x;
            int iM = f != null ? ProtoAdapter.o.m(1, f) : 0;
            Float f2 = layout.y;
            int iM2 = iM + (f2 != null ? ProtoAdapter.o.m(2, f2) : 0);
            Float f3 = layout.width;
            int iM3 = iM2 + (f3 != null ? ProtoAdapter.o.m(3, f3) : 0);
            Float f4 = layout.height;
            return iM3 + (f4 != null ? ProtoAdapter.o.m(4, f4) : 0) + layout.unknownFields().size();
        }
    }

    public Layout(Float f, Float f2, Float f3, Float f4) {
        this(f, f2, f3, f4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Layout)) {
            return false;
        }
        Layout layout = (Layout) obj;
        return unknownFields().equals(layout.unknownFields()) && com.squareup.wire.internal.a.d(this.x, layout.x) && com.squareup.wire.internal.a.d(this.y, layout.y) && com.squareup.wire.internal.a.d(this.width, layout.width) && com.squareup.wire.internal.a.d(this.height, layout.height);
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        DEFAULT_X = fValueOf;
        DEFAULT_Y = fValueOf;
        DEFAULT_WIDTH = fValueOf;
        DEFAULT_HEIGHT = fValueOf;
    }

    public Layout(Float f, Float f2, Float f3, Float f4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Float f = this.x;
        int iHashCode2 = (iHashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.y;
        int iHashCode3 = (iHashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.width;
        int iHashCode4 = (iHashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.height;
        int iHashCode5 = iHashCode4 + (f4 != null ? f4.hashCode() : 0);
        ((Message) this).hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
    public a m0newBuilder() {
        a aVar = new a();
        aVar.d = this.x;
        aVar.f15e = this.y;
        aVar.f = this.width;
        aVar.g = this.height;
        aVar.b(unknownFields());
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.x != null) {
            sb.append(", x=");
            sb.append(this.x);
        }
        if (this.y != null) {
            sb.append(", y=");
            sb.append(this.y);
        }
        if (this.width != null) {
            sb.append(", width=");
            sb.append(this.width);
        }
        if (this.height != null) {
            sb.append(", height=");
            sb.append(this.height);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "Layout{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
