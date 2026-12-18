package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okio.ByteString;
import rb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Transform extends Message<Transform, a> {
    public static final ProtoAdapter<Transform> ADAPTER = new b();
    public static final Float DEFAULT_A;
    public static final Float DEFAULT_B;
    public static final Float DEFAULT_C;
    public static final Float DEFAULT_D;
    public static final Float DEFAULT_TX;
    public static final Float DEFAULT_TY;
    private static final long serialVersionUID = 0;
    public final Float a;
    public final Float b;
    public final Float c;
    public final Float d;
    public final Float tx;
    public final Float ty;

    public static final class a extends Message.a<Transform, a> {
        public Float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Float f16e;
        public Float f;
        public Float g;
        public Float h;
        public Float i;

        public a g(Float f) {
            this.d = f;
            return this;
        }

        public a h(Float f) {
            this.f16e = f;
            return this;
        }

        /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
        public Transform c() {
            return new Transform(this.d, this.f16e, this.f, this.g, this.h, this.i, super.d());
        }

        public a j(Float f) {
            this.f = f;
            return this;
        }

        public a k(Float f) {
            this.g = f;
            return this;
        }

        public a l(Float f) {
            this.h = f;
            return this;
        }

        public a m(Float f) {
            this.i = f;
            return this;
        }
    }

    public static final class b extends ProtoAdapter<Transform> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Transform e(rb.b bVar) throws IOException {
            a aVar = new a();
            long jC = bVar.c();
            while (true) {
                int iF = bVar.f();
                if (iF == -1) {
                    bVar.d(jC);
                    return aVar.c();
                }
                switch (iF) {
                    case 1:
                        aVar.g((Float) ProtoAdapter.o.e(bVar));
                        break;
                    case 2:
                        aVar.h((Float) ProtoAdapter.o.e(bVar));
                        break;
                    case 3:
                        aVar.j((Float) ProtoAdapter.o.e(bVar));
                        break;
                    case 4:
                        aVar.k((Float) ProtoAdapter.o.e(bVar));
                        break;
                    case 5:
                        aVar.l((Float) ProtoAdapter.o.e(bVar));
                        break;
                    case 6:
                        aVar.m((Float) ProtoAdapter.o.e(bVar));
                        break;
                    default:
                        FieldEncoding fieldEncodingG = bVar.g();
                        aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                        break;
                }
            }
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(c cVar, Transform transform) throws IOException {
            Float f = transform.a;
            if (f != null) {
                ProtoAdapter.o.k(cVar, 1, f);
            }
            Float f2 = transform.b;
            if (f2 != null) {
                ProtoAdapter.o.k(cVar, 2, f2);
            }
            Float f3 = transform.c;
            if (f3 != null) {
                ProtoAdapter.o.k(cVar, 3, f3);
            }
            Float f4 = transform.d;
            if (f4 != null) {
                ProtoAdapter.o.k(cVar, 4, f4);
            }
            Float f5 = transform.tx;
            if (f5 != null) {
                ProtoAdapter.o.k(cVar, 5, f5);
            }
            Float f6 = transform.ty;
            if (f6 != null) {
                ProtoAdapter.o.k(cVar, 6, f6);
            }
            cVar.k(transform.unknownFields());
        }

        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(Transform transform) {
            Float f = transform.a;
            int iM = f != null ? ProtoAdapter.o.m(1, f) : 0;
            Float f2 = transform.b;
            int iM2 = iM + (f2 != null ? ProtoAdapter.o.m(2, f2) : 0);
            Float f3 = transform.c;
            int iM3 = iM2 + (f3 != null ? ProtoAdapter.o.m(3, f3) : 0);
            Float f4 = transform.d;
            int iM4 = iM3 + (f4 != null ? ProtoAdapter.o.m(4, f4) : 0);
            Float f5 = transform.tx;
            int iM5 = iM4 + (f5 != null ? ProtoAdapter.o.m(5, f5) : 0);
            Float f6 = transform.ty;
            return iM5 + (f6 != null ? ProtoAdapter.o.m(6, f6) : 0) + transform.unknownFields().size();
        }
    }

    public Transform(Float f, Float f2, Float f3, Float f4, Float f5, Float f6) {
        this(f, f2, f3, f4, f5, f6, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Transform)) {
            return false;
        }
        Transform transform = (Transform) obj;
        return unknownFields().equals(transform.unknownFields()) && com.squareup.wire.internal.a.d(this.a, transform.a) && com.squareup.wire.internal.a.d(this.b, transform.b) && com.squareup.wire.internal.a.d(this.c, transform.c) && com.squareup.wire.internal.a.d(this.d, transform.d) && com.squareup.wire.internal.a.d(this.tx, transform.tx) && com.squareup.wire.internal.a.d(this.ty, transform.ty);
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        DEFAULT_A = fValueOf;
        DEFAULT_B = fValueOf;
        DEFAULT_C = fValueOf;
        DEFAULT_D = fValueOf;
        DEFAULT_TX = fValueOf;
        DEFAULT_TY = fValueOf;
    }

    public Transform(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.tx = f5;
        this.ty = f6;
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Float f = this.a;
        int iHashCode2 = (iHashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.b;
        int iHashCode3 = (iHashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.c;
        int iHashCode4 = (iHashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.d;
        int iHashCode5 = (iHashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.tx;
        int iHashCode6 = (iHashCode5 + (f5 != null ? f5.hashCode() : 0)) * 37;
        Float f6 = this.ty;
        int iHashCode7 = iHashCode6 + (f6 != null ? f6.hashCode() : 0);
        ((Message) this).hashCode = iHashCode7;
        return iHashCode7;
    }

    /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
    public a m1newBuilder() {
        a aVar = new a();
        aVar.d = this.a;
        aVar.f16e = this.b;
        aVar.f = this.c;
        aVar.g = this.d;
        aVar.h = this.tx;
        aVar.i = this.ty;
        aVar.b(unknownFields());
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.a != null) {
            sb.append(", a=");
            sb.append(this.a);
        }
        if (this.b != null) {
            sb.append(", b=");
            sb.append(this.b);
        }
        if (this.c != null) {
            sb.append(", c=");
            sb.append(this.c);
        }
        if (this.d != null) {
            sb.append(", d=");
            sb.append(this.d);
        }
        if (this.tx != null) {
            sb.append(", tx=");
            sb.append(this.tx);
        }
        if (this.ty != null) {
            sb.append(", ty=");
            sb.append(this.ty);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "Transform{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
