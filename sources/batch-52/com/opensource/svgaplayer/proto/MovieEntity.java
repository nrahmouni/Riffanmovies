package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import okio.ByteString;
import rb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class MovieEntity extends Message<MovieEntity, a> {
    public static final ProtoAdapter<MovieEntity> ADAPTER = new b();
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    public final List<AudioEntity> audios;
    public final Map<String, ByteString> images;
    public final MovieParams params;
    public final List<SpriteEntity> sprites;
    public final String version;

    public static final class a extends Message.a<MovieEntity, a> {
        public String d;
        public MovieParams e;
        public Map<String, ByteString> f = com.squareup.wire.internal.a.h();
        public List<SpriteEntity> g = com.squareup.wire.internal.a.g();
        public List<AudioEntity> h = com.squareup.wire.internal.a.g();

        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public MovieEntity c() {
            return new MovieEntity(this.d, this.e, this.f, this.g, this.h, super.d());
        }

        public a h(MovieParams movieParams) {
            this.e = movieParams;
            return this;
        }

        public a i(String str) {
            this.d = str;
            return this;
        }
    }

    public static final class b extends ProtoAdapter<MovieEntity> {
        public final ProtoAdapter<Map<String, ByteString>> s;

        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, MovieEntity.class);
            this.s = ProtoAdapter.p(ProtoAdapter.q, ProtoAdapter.r);
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public MovieEntity e(rb.b bVar) throws IOException {
            a aVar = new a();
            long jC = bVar.c();
            while (true) {
                int iF = bVar.f();
                if (iF == -1) {
                    bVar.d(jC);
                    return aVar.c();
                }
                if (iF == 1) {
                    aVar.i((String) ProtoAdapter.q.e(bVar));
                } else if (iF == 2) {
                    aVar.h((MovieParams) MovieParams.ADAPTER.e(bVar));
                } else if (iF == 3) {
                    aVar.f.putAll((Map) this.s.e(bVar));
                } else if (iF == 4) {
                    aVar.g.add((SpriteEntity) SpriteEntity.ADAPTER.e(bVar));
                } else if (iF != 5) {
                    FieldEncoding fieldEncodingG = bVar.g();
                    aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                } else {
                    aVar.h.add((AudioEntity) AudioEntity.ADAPTER.e(bVar));
                }
            }
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(c cVar, MovieEntity movieEntity) throws IOException {
            String str = movieEntity.version;
            if (str != null) {
                ProtoAdapter.q.k(cVar, 1, str);
            }
            MovieParams movieParams = movieEntity.params;
            if (movieParams != null) {
                MovieParams.ADAPTER.k(cVar, 2, movieParams);
            }
            this.s.k(cVar, 3, movieEntity.images);
            SpriteEntity.ADAPTER.a().k(cVar, 4, movieEntity.sprites);
            AudioEntity.ADAPTER.a().k(cVar, 5, movieEntity.audios);
            cVar.k(movieEntity.unknownFields());
        }

        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(MovieEntity movieEntity) {
            String str = movieEntity.version;
            int iM = str != null ? ProtoAdapter.q.m(1, str) : 0;
            MovieParams movieParams = movieEntity.params;
            return iM + (movieParams != null ? MovieParams.ADAPTER.m(2, movieParams) : 0) + this.s.m(3, movieEntity.images) + SpriteEntity.ADAPTER.a().m(4, movieEntity.sprites) + AudioEntity.ADAPTER.a().m(5, movieEntity.audios) + movieEntity.unknownFields().size();
        }
    }

    public MovieEntity(String str, MovieParams movieParams, Map<String, ByteString> map, List<SpriteEntity> list, List<AudioEntity> list2) {
        this(str, movieParams, map, list, list2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MovieEntity)) {
            return false;
        }
        MovieEntity movieEntity = (MovieEntity) obj;
        return unknownFields().equals(movieEntity.unknownFields()) && com.squareup.wire.internal.a.d(this.version, movieEntity.version) && com.squareup.wire.internal.a.d(this.params, movieEntity.params) && this.images.equals(movieEntity.images) && this.sprites.equals(movieEntity.sprites) && this.audios.equals(movieEntity.audios);
    }

    public MovieEntity(String str, MovieParams movieParams, Map<String, ByteString> map, List<SpriteEntity> list, List<AudioEntity> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = str;
        this.params = movieParams;
        this.images = com.squareup.wire.internal.a.f("images", map);
        this.sprites = com.squareup.wire.internal.a.e("sprites", list);
        this.audios = com.squareup.wire.internal.a.e("audios", list2);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        MovieParams movieParams = this.params;
        int iHashCode3 = ((((((iHashCode2 + (movieParams != null ? movieParams.hashCode() : 0)) * 37) + this.images.hashCode()) * 37) + this.sprites.hashCode()) * 37) + this.audios.hashCode();
        ((Message) this).hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
    public a m10newBuilder() {
        a aVar = new a();
        aVar.d = this.version;
        aVar.e = this.params;
        aVar.f = com.squareup.wire.internal.a.b("images", this.images);
        aVar.g = com.squareup.wire.internal.a.a("sprites", this.sprites);
        aVar.h = com.squareup.wire.internal.a.a("audios", this.audios);
        aVar.b(unknownFields());
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.params != null) {
            sb.append(", params=");
            sb.append(this.params);
        }
        if (!this.images.isEmpty()) {
            sb.append(", images=");
            sb.append(this.images);
        }
        if (!this.sprites.isEmpty()) {
            sb.append(", sprites=");
            sb.append(this.sprites);
        }
        if (!this.audios.isEmpty()) {
            sb.append(", audios=");
            sb.append(this.audios);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "MovieEntity{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
