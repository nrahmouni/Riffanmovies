package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okio.ByteString;
import rb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class MovieParams extends Message<MovieParams, a> {
    public static final ProtoAdapter<MovieParams> ADAPTER = new b();
    public static final Integer DEFAULT_FPS;
    public static final Integer DEFAULT_FRAMES;
    public static final Float DEFAULT_VIEWBOXHEIGHT;
    public static final Float DEFAULT_VIEWBOXWIDTH;
    private static final long serialVersionUID = 0;
    public final Integer fps;
    public final Integer frames;
    public final Float viewBoxHeight;
    public final Float viewBoxWidth;

    public static final class a extends Message.a<MovieParams, a> {
        public Float d;
        public Float e;
        public Integer f;
        public Integer g;

        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public MovieParams c() {
            return new MovieParams(this.d, this.e, this.f, this.g, super.d());
        }

        public a h(Integer num) {
            this.f = num;
            return this;
        }

        public a i(Integer num) {
            this.g = num;
            return this;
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

    public static final class b extends ProtoAdapter<MovieParams> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, MovieParams.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public MovieParams e(rb.b bVar) throws IOException {
            a aVar = new a();
            long jC = bVar.c();
            while (true) {
                int iF = bVar.f();
                if (iF == -1) {
                    bVar.d(jC);
                    return aVar.c();
                }
                if (iF == 1) {
                    aVar.k(ProtoAdapter.o.e(bVar));
                } else if (iF == 2) {
                    aVar.j(ProtoAdapter.o.e(bVar));
                } else if (iF == 3) {
                    aVar.h(ProtoAdapter.e.e(bVar));
                } else if (iF != 4) {
                    FieldEncoding fieldEncodingG = bVar.g();
                    aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                } else {
                    aVar.i(ProtoAdapter.e.e(bVar));
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(c cVar, MovieParams movieParams) throws IOException {
            Float f = movieParams.viewBoxWidth;
            if (f != null) {
                ProtoAdapter.o.k(cVar, 1, f);
            }
            Float f2 = movieParams.viewBoxHeight;
            if (f2 != null) {
                ProtoAdapter.o.k(cVar, 2, f2);
            }
            Integer num = movieParams.fps;
            if (num != null) {
                ProtoAdapter.e.k(cVar, 3, num);
            }
            Integer num2 = movieParams.frames;
            if (num2 != null) {
                ProtoAdapter.e.k(cVar, 4, num2);
            }
            cVar.k(movieParams.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(MovieParams movieParams) {
            Float f = movieParams.viewBoxWidth;
            int iM = f != null ? ProtoAdapter.o.m(1, f) : 0;
            Float f2 = movieParams.viewBoxHeight;
            int iM2 = iM + (f2 != null ? ProtoAdapter.o.m(2, f2) : 0);
            Integer num = movieParams.fps;
            int iM3 = iM2 + (num != null ? ProtoAdapter.e.m(3, num) : 0);
            Integer num2 = movieParams.frames;
            return iM3 + (num2 != null ? ProtoAdapter.e.m(4, num2) : 0) + movieParams.unknownFields().size();
        }
    }

    public MovieParams(Float f, Float f2, Integer num, Integer num2) {
        this(f, f2, num, num2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MovieParams)) {
            return false;
        }
        MovieParams movieParams = (MovieParams) obj;
        return unknownFields().equals(movieParams.unknownFields()) && com.squareup.wire.internal.a.d(this.viewBoxWidth, movieParams.viewBoxWidth) && com.squareup.wire.internal.a.d(this.viewBoxHeight, movieParams.viewBoxHeight) && com.squareup.wire.internal.a.d(this.fps, movieParams.fps) && com.squareup.wire.internal.a.d(this.frames, movieParams.frames);
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        DEFAULT_VIEWBOXWIDTH = fValueOf;
        DEFAULT_VIEWBOXHEIGHT = fValueOf;
        DEFAULT_FPS = 0;
        DEFAULT_FRAMES = 0;
    }

    public MovieParams(Float f, Float f2, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.viewBoxWidth = f;
        this.viewBoxHeight = f2;
        this.fps = num;
        this.frames = num2;
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Float f = this.viewBoxWidth;
        int iHashCode2 = (iHashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.viewBoxHeight;
        int iHashCode3 = (iHashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Integer num = this.fps;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.frames;
        int iHashCode5 = iHashCode4 + (num2 != null ? num2.hashCode() : 0);
        ((Message) this).hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
    public a m5newBuilder() {
        a aVar = new a();
        aVar.d = this.viewBoxWidth;
        aVar.e = this.viewBoxHeight;
        aVar.f = this.fps;
        aVar.g = this.frames;
        aVar.b(unknownFields());
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.viewBoxWidth != null) {
            sb.append(", viewBoxWidth=");
            sb.append(this.viewBoxWidth);
        }
        if (this.viewBoxHeight != null) {
            sb.append(", viewBoxHeight=");
            sb.append(this.viewBoxHeight);
        }
        if (this.fps != null) {
            sb.append(", fps=");
            sb.append(this.fps);
        }
        if (this.frames != null) {
            sb.append(", frames=");
            sb.append(this.frames);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "MovieParams{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
