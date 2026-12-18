package com.opensource.svgaplayer.proto;

import com.squareup.picasso.Dispatcher;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okio.ByteString;
import rb.c;
import rb.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ShapeEntity extends Message<ShapeEntity, a> {
    public static final ProtoAdapter<ShapeEntity> ADAPTER = new b();
    public static final ShapeType DEFAULT_TYPE = ShapeType.SHAPE;
    private static final long serialVersionUID = 0;
    public final EllipseArgs ellipse;
    public final RectArgs rect;
    public final ShapeArgs shape;
    public final ShapeStyle styles;
    public final Transform transform;
    public final ShapeType type;

    public static final class EllipseArgs extends Message<EllipseArgs, a> {
        public static final ProtoAdapter<EllipseArgs> ADAPTER = new b();
        public static final Float DEFAULT_RADIUSX;
        public static final Float DEFAULT_RADIUSY;
        public static final Float DEFAULT_X;
        public static final Float DEFAULT_Y;
        private static final long serialVersionUID = 0;
        public final Float radiusX;
        public final Float radiusY;
        public final Float x;
        public final Float y;

        public static final class a extends Message.a<EllipseArgs, a> {
            public Float d;
            public Float e;
            public Float f;
            public Float g;

            /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
            public EllipseArgs c() {
                return new EllipseArgs(this.d, this.e, this.f, this.g, super.d());
            }

            public a h(Float f) {
                this.f = f;
                return this;
            }

            public a i(Float f) {
                this.g = f;
                return this;
            }

            public a j(Float f) {
                this.d = f;
                return this;
            }

            public a k(Float f) {
                this.e = f;
                return this;
            }
        }

        public static final class b extends ProtoAdapter<EllipseArgs> {
            public b() {
                super(FieldEncoding.LENGTH_DELIMITED, EllipseArgs.class);
            }

            /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
            public EllipseArgs e(rb.b bVar) throws IOException {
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
                        aVar.h((Float) ProtoAdapter.o.e(bVar));
                    } else if (iF != 4) {
                        FieldEncoding fieldEncodingG = bVar.g();
                        aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                    } else {
                        aVar.i((Float) ProtoAdapter.o.e(bVar));
                    }
                }
            }

            /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
            public void i(c cVar, EllipseArgs ellipseArgs) throws IOException {
                Float f = ellipseArgs.x;
                if (f != null) {
                    ProtoAdapter.o.k(cVar, 1, f);
                }
                Float f2 = ellipseArgs.y;
                if (f2 != null) {
                    ProtoAdapter.o.k(cVar, 2, f2);
                }
                Float f3 = ellipseArgs.radiusX;
                if (f3 != null) {
                    ProtoAdapter.o.k(cVar, 3, f3);
                }
                Float f4 = ellipseArgs.radiusY;
                if (f4 != null) {
                    ProtoAdapter.o.k(cVar, 4, f4);
                }
                cVar.k(ellipseArgs.unknownFields());
            }

            /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
            public int l(EllipseArgs ellipseArgs) {
                Float f = ellipseArgs.x;
                int iM = f != null ? ProtoAdapter.o.m(1, f) : 0;
                Float f2 = ellipseArgs.y;
                int iM2 = iM + (f2 != null ? ProtoAdapter.o.m(2, f2) : 0);
                Float f3 = ellipseArgs.radiusX;
                int iM3 = iM2 + (f3 != null ? ProtoAdapter.o.m(3, f3) : 0);
                Float f4 = ellipseArgs.radiusY;
                return iM3 + (f4 != null ? ProtoAdapter.o.m(4, f4) : 0) + ellipseArgs.unknownFields().size();
            }
        }

        public EllipseArgs(Float f, Float f2, Float f3, Float f4) {
            this(f, f2, f3, f4, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EllipseArgs)) {
                return false;
            }
            EllipseArgs ellipseArgs = (EllipseArgs) obj;
            return unknownFields().equals(ellipseArgs.unknownFields()) && com.squareup.wire.internal.a.d(this.x, ellipseArgs.x) && com.squareup.wire.internal.a.d(this.y, ellipseArgs.y) && com.squareup.wire.internal.a.d(this.radiusX, ellipseArgs.radiusX) && com.squareup.wire.internal.a.d(this.radiusY, ellipseArgs.radiusY);
        }

        static {
            Float fValueOf = Float.valueOf(0.0f);
            DEFAULT_X = fValueOf;
            DEFAULT_Y = fValueOf;
            DEFAULT_RADIUSX = fValueOf;
            DEFAULT_RADIUSY = fValueOf;
        }

        public EllipseArgs(Float f, Float f2, Float f3, Float f4, ByteString byteString) {
            super(ADAPTER, byteString);
            this.x = f;
            this.y = f2;
            this.radiusX = f3;
            this.radiusY = f4;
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
            Float f3 = this.radiusX;
            int iHashCode4 = (iHashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
            Float f4 = this.radiusY;
            int iHashCode5 = iHashCode4 + (f4 != null ? f4.hashCode() : 0);
            ((Message) this).hashCode = iHashCode5;
            return iHashCode5;
        }

        /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
        public a m9newBuilder() {
            a aVar = new a();
            aVar.d = this.x;
            aVar.e = this.y;
            aVar.f = this.radiusX;
            aVar.g = this.radiusY;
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
            if (this.radiusX != null) {
                sb.append(", radiusX=");
                sb.append(this.radiusX);
            }
            if (this.radiusY != null) {
                sb.append(", radiusY=");
                sb.append(this.radiusY);
            }
            StringBuilder sbReplace = sb.replace(0, 2, "EllipseArgs{");
            sbReplace.append('}');
            return sbReplace.toString();
        }
    }

    public static final class RectArgs extends Message<RectArgs, a> {
        public static final ProtoAdapter<RectArgs> ADAPTER = new b();
        public static final Float DEFAULT_CORNERRADIUS;
        public static final Float DEFAULT_HEIGHT;
        public static final Float DEFAULT_WIDTH;
        public static final Float DEFAULT_X;
        public static final Float DEFAULT_Y;
        private static final long serialVersionUID = 0;
        public final Float cornerRadius;
        public final Float height;
        public final Float width;
        public final Float x;
        public final Float y;

        public static final class a extends Message.a<RectArgs, a> {
            public Float d;
            public Float e;
            public Float f;
            public Float g;
            public Float h;

            /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
            public RectArgs c() {
                return new RectArgs(this.d, this.e, this.f, this.g, this.h, super.d());
            }

            public a h(Float f) {
                this.h = f;
                return this;
            }

            public a i(Float f) {
                this.g = f;
                return this;
            }

            public a j(Float f) {
                this.f = f;
                return this;
            }

            public a k(Float f) {
                this.d = f;
                return this;
            }

            public a l(Float f) {
                this.e = f;
                return this;
            }
        }

        public static final class b extends ProtoAdapter<RectArgs> {
            public b() {
                super(FieldEncoding.LENGTH_DELIMITED, RectArgs.class);
            }

            /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
            public RectArgs e(rb.b bVar) throws IOException {
                a aVar = new a();
                long jC = bVar.c();
                while (true) {
                    int iF = bVar.f();
                    if (iF == -1) {
                        bVar.d(jC);
                        return aVar.c();
                    }
                    if (iF == 1) {
                        aVar.k((Float) ProtoAdapter.o.e(bVar));
                    } else if (iF == 2) {
                        aVar.l((Float) ProtoAdapter.o.e(bVar));
                    } else if (iF == 3) {
                        aVar.j((Float) ProtoAdapter.o.e(bVar));
                    } else if (iF == 4) {
                        aVar.i((Float) ProtoAdapter.o.e(bVar));
                    } else if (iF != 5) {
                        FieldEncoding fieldEncodingG = bVar.g();
                        aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                    } else {
                        aVar.h((Float) ProtoAdapter.o.e(bVar));
                    }
                }
            }

            /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
            public void i(c cVar, RectArgs rectArgs) throws IOException {
                Float f = rectArgs.x;
                if (f != null) {
                    ProtoAdapter.o.k(cVar, 1, f);
                }
                Float f2 = rectArgs.y;
                if (f2 != null) {
                    ProtoAdapter.o.k(cVar, 2, f2);
                }
                Float f3 = rectArgs.width;
                if (f3 != null) {
                    ProtoAdapter.o.k(cVar, 3, f3);
                }
                Float f4 = rectArgs.height;
                if (f4 != null) {
                    ProtoAdapter.o.k(cVar, 4, f4);
                }
                Float f5 = rectArgs.cornerRadius;
                if (f5 != null) {
                    ProtoAdapter.o.k(cVar, 5, f5);
                }
                cVar.k(rectArgs.unknownFields());
            }

            /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
            public int l(RectArgs rectArgs) {
                Float f = rectArgs.x;
                int iM = f != null ? ProtoAdapter.o.m(1, f) : 0;
                Float f2 = rectArgs.y;
                int iM2 = iM + (f2 != null ? ProtoAdapter.o.m(2, f2) : 0);
                Float f3 = rectArgs.width;
                int iM3 = iM2 + (f3 != null ? ProtoAdapter.o.m(3, f3) : 0);
                Float f4 = rectArgs.height;
                int iM4 = iM3 + (f4 != null ? ProtoAdapter.o.m(4, f4) : 0);
                Float f5 = rectArgs.cornerRadius;
                return iM4 + (f5 != null ? ProtoAdapter.o.m(5, f5) : 0) + rectArgs.unknownFields().size();
            }
        }

        public RectArgs(Float f, Float f2, Float f3, Float f4, Float f5) {
            this(f, f2, f3, f4, f5, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RectArgs)) {
                return false;
            }
            RectArgs rectArgs = (RectArgs) obj;
            return unknownFields().equals(rectArgs.unknownFields()) && com.squareup.wire.internal.a.d(this.x, rectArgs.x) && com.squareup.wire.internal.a.d(this.y, rectArgs.y) && com.squareup.wire.internal.a.d(this.width, rectArgs.width) && com.squareup.wire.internal.a.d(this.height, rectArgs.height) && com.squareup.wire.internal.a.d(this.cornerRadius, rectArgs.cornerRadius);
        }

        static {
            Float fValueOf = Float.valueOf(0.0f);
            DEFAULT_X = fValueOf;
            DEFAULT_Y = fValueOf;
            DEFAULT_WIDTH = fValueOf;
            DEFAULT_HEIGHT = fValueOf;
            DEFAULT_CORNERRADIUS = fValueOf;
        }

        public RectArgs(Float f, Float f2, Float f3, Float f4, Float f5, ByteString byteString) {
            super(ADAPTER, byteString);
            this.x = f;
            this.y = f2;
            this.width = f3;
            this.height = f4;
            this.cornerRadius = f5;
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
            int iHashCode5 = (iHashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
            Float f5 = this.cornerRadius;
            int iHashCode6 = iHashCode5 + (f5 != null ? f5.hashCode() : 0);
            ((Message) this).hashCode = iHashCode6;
            return iHashCode6;
        }

        /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
        public a m10newBuilder() {
            a aVar = new a();
            aVar.d = this.x;
            aVar.e = this.y;
            aVar.f = this.width;
            aVar.g = this.height;
            aVar.h = this.cornerRadius;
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
            if (this.cornerRadius != null) {
                sb.append(", cornerRadius=");
                sb.append(this.cornerRadius);
            }
            StringBuilder sbReplace = sb.replace(0, 2, "RectArgs{");
            sbReplace.append('}');
            return sbReplace.toString();
        }
    }

    public static final class ShapeArgs extends Message<ShapeArgs, a> {
        public static final ProtoAdapter<ShapeArgs> ADAPTER = new b();
        public static final String DEFAULT_D = "";
        private static final long serialVersionUID = 0;
        public final String d;

        public static final class a extends Message.a<ShapeArgs, a> {
            public String d;

            /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
            public ShapeArgs c() {
                return new ShapeArgs(this.d, super.d());
            }

            public a h(String str) {
                this.d = str;
                return this;
            }
        }

        public static final class b extends ProtoAdapter<ShapeArgs> {
            public b() {
                super(FieldEncoding.LENGTH_DELIMITED, ShapeArgs.class);
            }

            /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
            public ShapeArgs e(rb.b bVar) throws IOException {
                a aVar = new a();
                long jC = bVar.c();
                while (true) {
                    int iF = bVar.f();
                    if (iF == -1) {
                        bVar.d(jC);
                        return aVar.c();
                    }
                    if (iF != 1) {
                        FieldEncoding fieldEncodingG = bVar.g();
                        aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                    } else {
                        aVar.h((String) ProtoAdapter.q.e(bVar));
                    }
                }
            }

            /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
            public void i(c cVar, ShapeArgs shapeArgs) throws IOException {
                String str = shapeArgs.d;
                if (str != null) {
                    ProtoAdapter.q.k(cVar, 1, str);
                }
                cVar.k(shapeArgs.unknownFields());
            }

            /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
            public int l(ShapeArgs shapeArgs) {
                String str = shapeArgs.d;
                return (str != null ? ProtoAdapter.q.m(1, str) : 0) + shapeArgs.unknownFields().size();
            }
        }

        public ShapeArgs(String str) {
            this(str, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShapeArgs)) {
                return false;
            }
            ShapeArgs shapeArgs = (ShapeArgs) obj;
            return unknownFields().equals(shapeArgs.unknownFields()) && com.squareup.wire.internal.a.d(this.d, shapeArgs.d);
        }

        public ShapeArgs(String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.d = str;
        }

        public int hashCode() {
            int i = ((Message) this).hashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            String str = this.d;
            int iHashCode2 = iHashCode + (str != null ? str.hashCode() : 0);
            ((Message) this).hashCode = iHashCode2;
            return iHashCode2;
        }

        /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
        public a m11newBuilder() {
            a aVar = new a();
            aVar.d = this.d;
            aVar.b(unknownFields());
            return aVar;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.d != null) {
                sb.append(", d=");
                sb.append(this.d);
            }
            StringBuilder sbReplace = sb.replace(0, 2, "ShapeArgs{");
            sbReplace.append('}');
            return sbReplace.toString();
        }
    }

    public static final class ShapeStyle extends Message<ShapeStyle, a> {
        public static final ProtoAdapter<ShapeStyle> ADAPTER = new b();
        public static final LineCap DEFAULT_LINECAP;
        public static final Float DEFAULT_LINEDASHI;
        public static final Float DEFAULT_LINEDASHII;
        public static final Float DEFAULT_LINEDASHIII;
        public static final LineJoin DEFAULT_LINEJOIN;
        public static final Float DEFAULT_MITERLIMIT;
        public static final Float DEFAULT_STROKEWIDTH;
        private static final long serialVersionUID = 0;
        public final RGBAColor fill;
        public final LineCap lineCap;
        public final Float lineDashI;
        public final Float lineDashII;
        public final Float lineDashIII;
        public final LineJoin lineJoin;
        public final Float miterLimit;
        public final RGBAColor stroke;
        public final Float strokeWidth;

        public enum LineCap implements e {
            LineCap_BUTT(0),
            LineCap_ROUND(1),
            LineCap_SQUARE(2);

            public static final ProtoAdapter<LineCap> ADAPTER = ProtoAdapter.o(LineCap.class);
            private final int value;

            public static LineCap fromValue(int i) {
                if (i == 0) {
                    return LineCap_BUTT;
                }
                if (i == 1) {
                    return LineCap_ROUND;
                }
                if (i != 2) {
                    return null;
                }
                return LineCap_SQUARE;
            }

            public int getValue() {
                return this.value;
            }

            LineCap(int i) {
                this.value = i;
            }
        }

        public enum LineJoin implements e {
            LineJoin_MITER(0),
            LineJoin_ROUND(1),
            LineJoin_BEVEL(2);

            public static final ProtoAdapter<LineJoin> ADAPTER = ProtoAdapter.o(LineJoin.class);
            private final int value;

            public static LineJoin fromValue(int i) {
                if (i == 0) {
                    return LineJoin_MITER;
                }
                if (i == 1) {
                    return LineJoin_ROUND;
                }
                if (i != 2) {
                    return null;
                }
                return LineJoin_BEVEL;
            }

            public int getValue() {
                return this.value;
            }

            LineJoin(int i) {
                this.value = i;
            }
        }

        public static final class RGBAColor extends Message<RGBAColor, a> {
            public static final ProtoAdapter<RGBAColor> ADAPTER = new b();
            public static final Float DEFAULT_A;
            public static final Float DEFAULT_B;
            public static final Float DEFAULT_G;
            public static final Float DEFAULT_R;
            private static final long serialVersionUID = 0;
            public final Float a;
            public final Float b;
            public final Float g;
            public final Float r;

            public static final class a extends Message.a<RGBAColor, a> {
                public Float d;
                public Float e;
                public Float f;
                public Float g;

                public a g(Float f) {
                    this.g = f;
                    return this;
                }

                public a h(Float f) {
                    this.f = f;
                    return this;
                }

                /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
                public RGBAColor c() {
                    return new RGBAColor(this.d, this.e, this.f, this.g, super.d());
                }

                public a j(Float f) {
                    this.e = f;
                    return this;
                }

                public a k(Float f) {
                    this.d = f;
                    return this;
                }
            }

            public static final class b extends ProtoAdapter<RGBAColor> {
                public b() {
                    super(FieldEncoding.LENGTH_DELIMITED, RGBAColor.class);
                }

                /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
                public RGBAColor e(rb.b bVar) throws IOException {
                    a aVar = new a();
                    long jC = bVar.c();
                    while (true) {
                        int iF = bVar.f();
                        if (iF == -1) {
                            bVar.d(jC);
                            return aVar.c();
                        }
                        if (iF == 1) {
                            aVar.k((Float) ProtoAdapter.o.e(bVar));
                        } else if (iF == 2) {
                            aVar.j((Float) ProtoAdapter.o.e(bVar));
                        } else if (iF == 3) {
                            aVar.h((Float) ProtoAdapter.o.e(bVar));
                        } else if (iF != 4) {
                            FieldEncoding fieldEncodingG = bVar.g();
                            aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                        } else {
                            aVar.g((Float) ProtoAdapter.o.e(bVar));
                        }
                    }
                }

                /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
                public void i(c cVar, RGBAColor rGBAColor) throws IOException {
                    Float f = rGBAColor.r;
                    if (f != null) {
                        ProtoAdapter.o.k(cVar, 1, f);
                    }
                    Float f2 = rGBAColor.g;
                    if (f2 != null) {
                        ProtoAdapter.o.k(cVar, 2, f2);
                    }
                    Float f3 = rGBAColor.b;
                    if (f3 != null) {
                        ProtoAdapter.o.k(cVar, 3, f3);
                    }
                    Float f4 = rGBAColor.a;
                    if (f4 != null) {
                        ProtoAdapter.o.k(cVar, 4, f4);
                    }
                    cVar.k(rGBAColor.unknownFields());
                }

                /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
                public int l(RGBAColor rGBAColor) {
                    Float f = rGBAColor.r;
                    int iM = f != null ? ProtoAdapter.o.m(1, f) : 0;
                    Float f2 = rGBAColor.g;
                    int iM2 = iM + (f2 != null ? ProtoAdapter.o.m(2, f2) : 0);
                    Float f3 = rGBAColor.b;
                    int iM3 = iM2 + (f3 != null ? ProtoAdapter.o.m(3, f3) : 0);
                    Float f4 = rGBAColor.a;
                    return iM3 + (f4 != null ? ProtoAdapter.o.m(4, f4) : 0) + rGBAColor.unknownFields().size();
                }
            }

            public RGBAColor(Float f, Float f2, Float f3, Float f4) {
                this(f, f2, f3, f4, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RGBAColor)) {
                    return false;
                }
                RGBAColor rGBAColor = (RGBAColor) obj;
                return unknownFields().equals(rGBAColor.unknownFields()) && com.squareup.wire.internal.a.d(this.r, rGBAColor.r) && com.squareup.wire.internal.a.d(this.g, rGBAColor.g) && com.squareup.wire.internal.a.d(this.b, rGBAColor.b) && com.squareup.wire.internal.a.d(this.a, rGBAColor.a);
            }

            static {
                Float fValueOf = Float.valueOf(0.0f);
                DEFAULT_R = fValueOf;
                DEFAULT_G = fValueOf;
                DEFAULT_B = fValueOf;
                DEFAULT_A = fValueOf;
            }

            public RGBAColor(Float f, Float f2, Float f3, Float f4, ByteString byteString) {
                super(ADAPTER, byteString);
                this.r = f;
                this.g = f2;
                this.b = f3;
                this.a = f4;
            }

            public int hashCode() {
                int i = ((Message) this).hashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = unknownFields().hashCode() * 37;
                Float f = this.r;
                int iHashCode2 = (iHashCode + (f != null ? f.hashCode() : 0)) * 37;
                Float f2 = this.g;
                int iHashCode3 = (iHashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
                Float f3 = this.b;
                int iHashCode4 = (iHashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
                Float f4 = this.a;
                int iHashCode5 = iHashCode4 + (f4 != null ? f4.hashCode() : 0);
                ((Message) this).hashCode = iHashCode5;
                return iHashCode5;
            }

            /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
            public a m13newBuilder() {
                a aVar = new a();
                aVar.d = this.r;
                aVar.e = this.g;
                aVar.f = this.b;
                aVar.g = this.a;
                aVar.b(unknownFields());
                return aVar;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                if (this.r != null) {
                    sb.append(", r=");
                    sb.append(this.r);
                }
                if (this.g != null) {
                    sb.append(", g=");
                    sb.append(this.g);
                }
                if (this.b != null) {
                    sb.append(", b=");
                    sb.append(this.b);
                }
                if (this.a != null) {
                    sb.append(", a=");
                    sb.append(this.a);
                }
                StringBuilder sbReplace = sb.replace(0, 2, "RGBAColor{");
                sbReplace.append('}');
                return sbReplace.toString();
            }
        }

        public static final class a extends Message.a<ShapeStyle, a> {
            public RGBAColor d;
            public RGBAColor e;
            public Float f;
            public LineCap g;
            public LineJoin h;
            public Float i;
            public Float j;
            public Float k;
            public Float l;

            /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
            public ShapeStyle c() {
                return new ShapeStyle(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, super.d());
            }

            public a h(RGBAColor rGBAColor) {
                this.d = rGBAColor;
                return this;
            }

            public a i(LineCap lineCap) {
                this.g = lineCap;
                return this;
            }

            public a j(Float f) {
                this.j = f;
                return this;
            }

            public a k(Float f) {
                this.k = f;
                return this;
            }

            public a l(Float f) {
                this.l = f;
                return this;
            }

            public a m(LineJoin lineJoin) {
                this.h = lineJoin;
                return this;
            }

            public a n(Float f) {
                this.i = f;
                return this;
            }

            public a o(RGBAColor rGBAColor) {
                this.e = rGBAColor;
                return this;
            }

            public a p(Float f) {
                this.f = f;
                return this;
            }
        }

        public static final class b extends ProtoAdapter<ShapeStyle> {
            public b() {
                super(FieldEncoding.LENGTH_DELIMITED, ShapeStyle.class);
            }

            /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
            public ShapeStyle e(rb.b bVar) throws IOException {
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
                            aVar.h((RGBAColor) RGBAColor.ADAPTER.e(bVar));
                            break;
                        case 2:
                            aVar.o((RGBAColor) RGBAColor.ADAPTER.e(bVar));
                            break;
                        case 3:
                            aVar.p((Float) ProtoAdapter.o.e(bVar));
                            break;
                        case 4:
                            try {
                                aVar.i((LineCap) LineCap.ADAPTER.e(bVar));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                aVar.a(iF, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                            break;
                        case Dispatcher.HUNTER_RETRY /* 5 */:
                            try {
                                aVar.m((LineJoin) LineJoin.ADAPTER.e(bVar));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                aVar.a(iF, FieldEncoding.VARINT, Long.valueOf(e2.value));
                            }
                            break;
                        case Dispatcher.HUNTER_DECODE_FAILED /* 6 */:
                            aVar.n((Float) ProtoAdapter.o.e(bVar));
                            break;
                        case Dispatcher.HUNTER_DELAY_NEXT_BATCH /* 7 */:
                            aVar.j((Float) ProtoAdapter.o.e(bVar));
                            break;
                        case 8:
                            aVar.k((Float) ProtoAdapter.o.e(bVar));
                            break;
                        case Dispatcher.NETWORK_STATE_CHANGE /* 9 */:
                            aVar.l((Float) ProtoAdapter.o.e(bVar));
                            break;
                        default:
                            FieldEncoding fieldEncodingG = bVar.g();
                            aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                            break;
                    }
                }
            }

            /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
            public void i(c cVar, ShapeStyle shapeStyle) throws IOException {
                RGBAColor rGBAColor = shapeStyle.fill;
                if (rGBAColor != null) {
                    RGBAColor.ADAPTER.k(cVar, 1, rGBAColor);
                }
                RGBAColor rGBAColor2 = shapeStyle.stroke;
                if (rGBAColor2 != null) {
                    RGBAColor.ADAPTER.k(cVar, 2, rGBAColor2);
                }
                Float f = shapeStyle.strokeWidth;
                if (f != null) {
                    ProtoAdapter.o.k(cVar, 3, f);
                }
                LineCap lineCap = shapeStyle.lineCap;
                if (lineCap != null) {
                    LineCap.ADAPTER.k(cVar, 4, lineCap);
                }
                LineJoin lineJoin = shapeStyle.lineJoin;
                if (lineJoin != null) {
                    LineJoin.ADAPTER.k(cVar, 5, lineJoin);
                }
                Float f2 = shapeStyle.miterLimit;
                if (f2 != null) {
                    ProtoAdapter.o.k(cVar, 6, f2);
                }
                Float f3 = shapeStyle.lineDashI;
                if (f3 != null) {
                    ProtoAdapter.o.k(cVar, 7, f3);
                }
                Float f4 = shapeStyle.lineDashII;
                if (f4 != null) {
                    ProtoAdapter.o.k(cVar, 8, f4);
                }
                Float f5 = shapeStyle.lineDashIII;
                if (f5 != null) {
                    ProtoAdapter.o.k(cVar, 9, f5);
                }
                cVar.k(shapeStyle.unknownFields());
            }

            /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
            public int l(ShapeStyle shapeStyle) {
                RGBAColor rGBAColor = shapeStyle.fill;
                int iM = rGBAColor != null ? RGBAColor.ADAPTER.m(1, rGBAColor) : 0;
                RGBAColor rGBAColor2 = shapeStyle.stroke;
                int iM2 = iM + (rGBAColor2 != null ? RGBAColor.ADAPTER.m(2, rGBAColor2) : 0);
                Float f = shapeStyle.strokeWidth;
                int iM3 = iM2 + (f != null ? ProtoAdapter.o.m(3, f) : 0);
                LineCap lineCap = shapeStyle.lineCap;
                int iM4 = iM3 + (lineCap != null ? LineCap.ADAPTER.m(4, lineCap) : 0);
                LineJoin lineJoin = shapeStyle.lineJoin;
                int iM5 = iM4 + (lineJoin != null ? LineJoin.ADAPTER.m(5, lineJoin) : 0);
                Float f2 = shapeStyle.miterLimit;
                int iM6 = iM5 + (f2 != null ? ProtoAdapter.o.m(6, f2) : 0);
                Float f3 = shapeStyle.lineDashI;
                int iM7 = iM6 + (f3 != null ? ProtoAdapter.o.m(7, f3) : 0);
                Float f4 = shapeStyle.lineDashII;
                int iM8 = iM7 + (f4 != null ? ProtoAdapter.o.m(8, f4) : 0);
                Float f5 = shapeStyle.lineDashIII;
                return iM8 + (f5 != null ? ProtoAdapter.o.m(9, f5) : 0) + shapeStyle.unknownFields().size();
            }
        }

        public ShapeStyle(RGBAColor rGBAColor, RGBAColor rGBAColor2, Float f, LineCap lineCap, LineJoin lineJoin, Float f2, Float f3, Float f4, Float f5) {
            this(rGBAColor, rGBAColor2, f, lineCap, lineJoin, f2, f3, f4, f5, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShapeStyle)) {
                return false;
            }
            ShapeStyle shapeStyle = (ShapeStyle) obj;
            return unknownFields().equals(shapeStyle.unknownFields()) && com.squareup.wire.internal.a.d(this.fill, shapeStyle.fill) && com.squareup.wire.internal.a.d(this.stroke, shapeStyle.stroke) && com.squareup.wire.internal.a.d(this.strokeWidth, shapeStyle.strokeWidth) && com.squareup.wire.internal.a.d(this.lineCap, shapeStyle.lineCap) && com.squareup.wire.internal.a.d(this.lineJoin, shapeStyle.lineJoin) && com.squareup.wire.internal.a.d(this.miterLimit, shapeStyle.miterLimit) && com.squareup.wire.internal.a.d(this.lineDashI, shapeStyle.lineDashI) && com.squareup.wire.internal.a.d(this.lineDashII, shapeStyle.lineDashII) && com.squareup.wire.internal.a.d(this.lineDashIII, shapeStyle.lineDashIII);
        }

        static {
            Float fValueOf = Float.valueOf(0.0f);
            DEFAULT_STROKEWIDTH = fValueOf;
            DEFAULT_LINECAP = LineCap.LineCap_BUTT;
            DEFAULT_LINEJOIN = LineJoin.LineJoin_MITER;
            DEFAULT_MITERLIMIT = fValueOf;
            DEFAULT_LINEDASHI = fValueOf;
            DEFAULT_LINEDASHII = fValueOf;
            DEFAULT_LINEDASHIII = fValueOf;
        }

        public ShapeStyle(RGBAColor rGBAColor, RGBAColor rGBAColor2, Float f, LineCap lineCap, LineJoin lineJoin, Float f2, Float f3, Float f4, Float f5, ByteString byteString) {
            super(ADAPTER, byteString);
            this.fill = rGBAColor;
            this.stroke = rGBAColor2;
            this.strokeWidth = f;
            this.lineCap = lineCap;
            this.lineJoin = lineJoin;
            this.miterLimit = f2;
            this.lineDashI = f3;
            this.lineDashII = f4;
            this.lineDashIII = f5;
        }

        public int hashCode() {
            int i = ((Message) this).hashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            RGBAColor rGBAColor = this.fill;
            int iHashCode2 = (iHashCode + (rGBAColor != null ? rGBAColor.hashCode() : 0)) * 37;
            RGBAColor rGBAColor2 = this.stroke;
            int iHashCode3 = (iHashCode2 + (rGBAColor2 != null ? rGBAColor2.hashCode() : 0)) * 37;
            Float f = this.strokeWidth;
            int iHashCode4 = (iHashCode3 + (f != null ? f.hashCode() : 0)) * 37;
            LineCap lineCap = this.lineCap;
            int iHashCode5 = (iHashCode4 + (lineCap != null ? lineCap.hashCode() : 0)) * 37;
            LineJoin lineJoin = this.lineJoin;
            int iHashCode6 = (iHashCode5 + (lineJoin != null ? lineJoin.hashCode() : 0)) * 37;
            Float f2 = this.miterLimit;
            int iHashCode7 = (iHashCode6 + (f2 != null ? f2.hashCode() : 0)) * 37;
            Float f3 = this.lineDashI;
            int iHashCode8 = (iHashCode7 + (f3 != null ? f3.hashCode() : 0)) * 37;
            Float f4 = this.lineDashII;
            int iHashCode9 = (iHashCode8 + (f4 != null ? f4.hashCode() : 0)) * 37;
            Float f5 = this.lineDashIII;
            int iHashCode10 = iHashCode9 + (f5 != null ? f5.hashCode() : 0);
            ((Message) this).hashCode = iHashCode10;
            return iHashCode10;
        }

        /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
        public a m12newBuilder() {
            a aVar = new a();
            aVar.d = this.fill;
            aVar.e = this.stroke;
            aVar.f = this.strokeWidth;
            aVar.g = this.lineCap;
            aVar.h = this.lineJoin;
            aVar.i = this.miterLimit;
            aVar.j = this.lineDashI;
            aVar.k = this.lineDashII;
            aVar.l = this.lineDashIII;
            aVar.b(unknownFields());
            return aVar;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.fill != null) {
                sb.append(", fill=");
                sb.append(this.fill);
            }
            if (this.stroke != null) {
                sb.append(", stroke=");
                sb.append(this.stroke);
            }
            if (this.strokeWidth != null) {
                sb.append(", strokeWidth=");
                sb.append(this.strokeWidth);
            }
            if (this.lineCap != null) {
                sb.append(", lineCap=");
                sb.append(this.lineCap);
            }
            if (this.lineJoin != null) {
                sb.append(", lineJoin=");
                sb.append(this.lineJoin);
            }
            if (this.miterLimit != null) {
                sb.append(", miterLimit=");
                sb.append(this.miterLimit);
            }
            if (this.lineDashI != null) {
                sb.append(", lineDashI=");
                sb.append(this.lineDashI);
            }
            if (this.lineDashII != null) {
                sb.append(", lineDashII=");
                sb.append(this.lineDashII);
            }
            if (this.lineDashIII != null) {
                sb.append(", lineDashIII=");
                sb.append(this.lineDashIII);
            }
            StringBuilder sbReplace = sb.replace(0, 2, "ShapeStyle{");
            sbReplace.append('}');
            return sbReplace.toString();
        }
    }

    public enum ShapeType implements e {
        SHAPE(0),
        RECT(1),
        ELLIPSE(2),
        KEEP(3);

        public static final ProtoAdapter<ShapeType> ADAPTER = ProtoAdapter.o(ShapeType.class);
        private final int value;

        public static ShapeType fromValue(int i) {
            if (i == 0) {
                return SHAPE;
            }
            if (i == 1) {
                return RECT;
            }
            if (i == 2) {
                return ELLIPSE;
            }
            if (i != 3) {
                return null;
            }
            return KEEP;
        }

        public int getValue() {
            return this.value;
        }

        ShapeType(int i) {
            this.value = i;
        }
    }

    public static final class a extends Message.a<ShapeEntity, a> {
        public ShapeType d;
        public ShapeStyle e;
        public Transform f;
        public ShapeArgs g;
        public RectArgs h;
        public EllipseArgs i;

        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public ShapeEntity c() {
            return new ShapeEntity(this.d, this.e, this.f, this.g, this.h, this.i, super.d());
        }

        public a h(EllipseArgs ellipseArgs) {
            this.i = ellipseArgs;
            this.g = null;
            this.h = null;
            return this;
        }

        public a i(RectArgs rectArgs) {
            this.h = rectArgs;
            this.g = null;
            this.i = null;
            return this;
        }

        public a j(ShapeArgs shapeArgs) {
            this.g = shapeArgs;
            this.h = null;
            this.i = null;
            return this;
        }

        public a k(ShapeStyle shapeStyle) {
            this.e = shapeStyle;
            return this;
        }

        public a l(Transform transform) {
            this.f = transform;
            return this;
        }

        public a m(ShapeType shapeType) {
            this.d = shapeType;
            return this;
        }
    }

    public static final class b extends ProtoAdapter<ShapeEntity> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity.class);
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public ShapeEntity e(rb.b bVar) throws IOException {
            a aVar = new a();
            long jC = bVar.c();
            while (true) {
                int iF = bVar.f();
                if (iF == -1) {
                    bVar.d(jC);
                    return aVar.c();
                }
                if (iF == 1) {
                    try {
                        aVar.m((ShapeType) ShapeType.ADAPTER.e(bVar));
                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                        aVar.a(iF, FieldEncoding.VARINT, Long.valueOf(e.value));
                    }
                } else if (iF == 2) {
                    aVar.j((ShapeArgs) ShapeArgs.ADAPTER.e(bVar));
                } else if (iF == 3) {
                    aVar.i((RectArgs) RectArgs.ADAPTER.e(bVar));
                } else if (iF == 4) {
                    aVar.h((EllipseArgs) EllipseArgs.ADAPTER.e(bVar));
                } else if (iF == 10) {
                    aVar.k((ShapeStyle) ShapeStyle.ADAPTER.e(bVar));
                } else if (iF != 11) {
                    FieldEncoding fieldEncodingG = bVar.g();
                    aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                } else {
                    aVar.l((Transform) Transform.ADAPTER.e(bVar));
                }
            }
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(c cVar, ShapeEntity shapeEntity) throws IOException {
            ShapeType shapeType = shapeEntity.type;
            if (shapeType != null) {
                ShapeType.ADAPTER.k(cVar, 1, shapeType);
            }
            ShapeStyle shapeStyle = shapeEntity.styles;
            if (shapeStyle != null) {
                ShapeStyle.ADAPTER.k(cVar, 10, shapeStyle);
            }
            Transform transform = shapeEntity.transform;
            if (transform != null) {
                Transform.ADAPTER.k(cVar, 11, transform);
            }
            ShapeArgs shapeArgs = shapeEntity.shape;
            if (shapeArgs != null) {
                ShapeArgs.ADAPTER.k(cVar, 2, shapeArgs);
            }
            RectArgs rectArgs = shapeEntity.rect;
            if (rectArgs != null) {
                RectArgs.ADAPTER.k(cVar, 3, rectArgs);
            }
            EllipseArgs ellipseArgs = shapeEntity.ellipse;
            if (ellipseArgs != null) {
                EllipseArgs.ADAPTER.k(cVar, 4, ellipseArgs);
            }
            cVar.k(shapeEntity.unknownFields());
        }

        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(ShapeEntity shapeEntity) {
            ShapeType shapeType = shapeEntity.type;
            int iM = shapeType != null ? ShapeType.ADAPTER.m(1, shapeType) : 0;
            ShapeStyle shapeStyle = shapeEntity.styles;
            int iM2 = iM + (shapeStyle != null ? ShapeStyle.ADAPTER.m(10, shapeStyle) : 0);
            Transform transform = shapeEntity.transform;
            int iM3 = iM2 + (transform != null ? Transform.ADAPTER.m(11, transform) : 0);
            ShapeArgs shapeArgs = shapeEntity.shape;
            int iM4 = iM3 + (shapeArgs != null ? ShapeArgs.ADAPTER.m(2, shapeArgs) : 0);
            RectArgs rectArgs = shapeEntity.rect;
            int iM5 = iM4 + (rectArgs != null ? RectArgs.ADAPTER.m(3, rectArgs) : 0);
            EllipseArgs ellipseArgs = shapeEntity.ellipse;
            return iM5 + (ellipseArgs != null ? EllipseArgs.ADAPTER.m(4, ellipseArgs) : 0) + shapeEntity.unknownFields().size();
        }
    }

    public ShapeEntity(ShapeType shapeType, ShapeStyle shapeStyle, Transform transform, ShapeArgs shapeArgs, RectArgs rectArgs, EllipseArgs ellipseArgs) {
        this(shapeType, shapeStyle, transform, shapeArgs, rectArgs, ellipseArgs, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShapeEntity)) {
            return false;
        }
        ShapeEntity shapeEntity = (ShapeEntity) obj;
        return unknownFields().equals(shapeEntity.unknownFields()) && com.squareup.wire.internal.a.d(this.type, shapeEntity.type) && com.squareup.wire.internal.a.d(this.styles, shapeEntity.styles) && com.squareup.wire.internal.a.d(this.transform, shapeEntity.transform) && com.squareup.wire.internal.a.d(this.shape, shapeEntity.shape) && com.squareup.wire.internal.a.d(this.rect, shapeEntity.rect) && com.squareup.wire.internal.a.d(this.ellipse, shapeEntity.ellipse);
    }

    public ShapeEntity(ShapeType shapeType, ShapeStyle shapeStyle, Transform transform, ShapeArgs shapeArgs, RectArgs rectArgs, EllipseArgs ellipseArgs, ByteString byteString) {
        super(ADAPTER, byteString);
        if (com.squareup.wire.internal.a.c(shapeArgs, rectArgs, ellipseArgs) > 1) {
            throw new IllegalArgumentException("at most one of shape, rect, ellipse may be non-null");
        }
        this.type = shapeType;
        this.styles = shapeStyle;
        this.transform = transform;
        this.shape = shapeArgs;
        this.rect = rectArgs;
        this.ellipse = ellipseArgs;
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ShapeType shapeType = this.type;
        int iHashCode2 = (iHashCode + (shapeType != null ? shapeType.hashCode() : 0)) * 37;
        ShapeStyle shapeStyle = this.styles;
        int iHashCode3 = (iHashCode2 + (shapeStyle != null ? shapeStyle.hashCode() : 0)) * 37;
        Transform transform = this.transform;
        int iHashCode4 = (iHashCode3 + (transform != null ? transform.hashCode() : 0)) * 37;
        ShapeArgs shapeArgs = this.shape;
        int iHashCode5 = (iHashCode4 + (shapeArgs != null ? shapeArgs.hashCode() : 0)) * 37;
        RectArgs rectArgs = this.rect;
        int iHashCode6 = (iHashCode5 + (rectArgs != null ? rectArgs.hashCode() : 0)) * 37;
        EllipseArgs ellipseArgs = this.ellipse;
        int iHashCode7 = iHashCode6 + (ellipseArgs != null ? ellipseArgs.hashCode() : 0);
        ((Message) this).hashCode = iHashCode7;
        return iHashCode7;
    }

    /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
    public a m8newBuilder() {
        a aVar = new a();
        aVar.d = this.type;
        aVar.e = this.styles;
        aVar.f = this.transform;
        aVar.g = this.shape;
        aVar.h = this.rect;
        aVar.i = this.ellipse;
        aVar.b(unknownFields());
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (this.styles != null) {
            sb.append(", styles=");
            sb.append(this.styles);
        }
        if (this.transform != null) {
            sb.append(", transform=");
            sb.append(this.transform);
        }
        if (this.shape != null) {
            sb.append(", shape=");
            sb.append(this.shape);
        }
        if (this.rect != null) {
            sb.append(", rect=");
            sb.append(this.rect);
        }
        if (this.ellipse != null) {
            sb.append(", ellipse=");
            sb.append(this.ellipse);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "ShapeEntity{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
