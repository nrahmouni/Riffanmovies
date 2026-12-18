package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import java.util.List;
import okio.ByteString;
import rb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class FrameEntity extends Message<FrameEntity, a> {
    public static final ProtoAdapter<FrameEntity> ADAPTER = new b();
    public static final Float DEFAULT_ALPHA = Float.valueOf(0.0f);
    public static final String DEFAULT_CLIPPATH = "";
    private static final long serialVersionUID = 0;
    public final Float alpha;
    public final String clipPath;
    public final Layout layout;
    public final List<ShapeEntity> shapes;
    public final Transform transform;

    public static final class a extends Message.a<FrameEntity, a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Float f85d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Layout f86e;
        public Transform f;
        public String g;
        public List<ShapeEntity> h = com.squareup.wire.internal.a.g();

        public a g(Float f) {
            this.f85d = f;
            return this;
        }

        /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
        public FrameEntity c() {
            return new FrameEntity(this.f85d, this.f86e, this.f, this.g, this.h, super.d());
        }

        public a i(String str) {
            this.g = str;
            return this;
        }

        public a j(Layout layout) {
            this.f86e = layout;
            return this;
        }

        public a k(Transform transform) {
            this.f = transform;
            return this;
        }
    }

    public static final class b extends ProtoAdapter<FrameEntity> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, FrameEntity.class);
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public FrameEntity e(rb.b bVar) throws IOException {
            a aVar = new a();
            long jC = bVar.c();
            while (true) {
                int iF = bVar.f();
                if (iF == -1) {
                    bVar.d(jC);
                    return aVar.c();
                }
                if (iF == 1) {
                    aVar.g((Float) ProtoAdapter.o.e(bVar));
                } else if (iF == 2) {
                    aVar.j((Layout) Layout.ADAPTER.e(bVar));
                } else if (iF == 3) {
                    aVar.k((Transform) Transform.ADAPTER.e(bVar));
                } else if (iF == 4) {
                    aVar.i((String) ProtoAdapter.q.e(bVar));
                } else if (iF != 5) {
                    FieldEncoding fieldEncodingG = bVar.g();
                    aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                } else {
                    aVar.h.add((ShapeEntity) ShapeEntity.ADAPTER.e(bVar));
                }
            }
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(c cVar, FrameEntity frameEntity) throws IOException {
            Float f = frameEntity.alpha;
            if (f != null) {
                ProtoAdapter.o.k(cVar, 1, f);
            }
            Layout layout = frameEntity.layout;
            if (layout != null) {
                Layout.ADAPTER.k(cVar, 2, layout);
            }
            Transform transform = frameEntity.transform;
            if (transform != null) {
                Transform.ADAPTER.k(cVar, 3, transform);
            }
            String str = frameEntity.clipPath;
            if (str != null) {
                ProtoAdapter.q.k(cVar, 4, str);
            }
            ShapeEntity.ADAPTER.a().k(cVar, 5, frameEntity.shapes);
            cVar.k(frameEntity.unknownFields());
        }

        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(FrameEntity frameEntity) {
            Float f = frameEntity.alpha;
            int iM = f != null ? ProtoAdapter.o.m(1, f) : 0;
            Layout layout = frameEntity.layout;
            int iM2 = iM + (layout != null ? Layout.ADAPTER.m(2, layout) : 0);
            Transform transform = frameEntity.transform;
            int iM3 = iM2 + (transform != null ? Transform.ADAPTER.m(3, transform) : 0);
            String str = frameEntity.clipPath;
            return iM3 + (str != null ? ProtoAdapter.q.m(4, str) : 0) + ShapeEntity.ADAPTER.a().m(5, frameEntity.shapes) + frameEntity.unknownFields().size();
        }
    }

    public FrameEntity(Float f, Layout layout, Transform transform, String str, List<ShapeEntity> list) {
        this(f, layout, transform, str, list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FrameEntity)) {
            return false;
        }
        FrameEntity frameEntity = (FrameEntity) obj;
        return unknownFields().equals(frameEntity.unknownFields()) && com.squareup.wire.internal.a.d(this.alpha, frameEntity.alpha) && com.squareup.wire.internal.a.d(this.layout, frameEntity.layout) && com.squareup.wire.internal.a.d(this.transform, frameEntity.transform) && com.squareup.wire.internal.a.d(this.clipPath, frameEntity.clipPath) && this.shapes.equals(frameEntity.shapes);
    }

    public FrameEntity(Float f, Layout layout, Transform transform, String str, List<ShapeEntity> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.alpha = f;
        this.layout = layout;
        this.transform = transform;
        this.clipPath = str;
        this.shapes = com.squareup.wire.internal.a.e("shapes", list);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Float f = this.alpha;
        int iHashCode2 = (iHashCode + (f != null ? f.hashCode() : 0)) * 37;
        Layout layout = this.layout;
        int iHashCode3 = (iHashCode2 + (layout != null ? layout.hashCode() : 0)) * 37;
        Transform transform = this.transform;
        int iHashCode4 = (iHashCode3 + (transform != null ? transform.hashCode() : 0)) * 37;
        String str = this.clipPath;
        int iHashCode5 = ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 37) + this.shapes.hashCode();
        ((Message) this).hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: newBuilder, reason: from bridge method before code generation */
    public a m5newBuilder() {
        a aVar = new a();
        aVar.f85d = this.alpha;
        aVar.f86e = this.layout;
        aVar.f = this.transform;
        aVar.g = this.clipPath;
        aVar.h = com.squareup.wire.internal.a.a("shapes", this.shapes);
        aVar.b(unknownFields());
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.alpha != null) {
            sb.append(", alpha=");
            sb.append(this.alpha);
        }
        if (this.layout != null) {
            sb.append(", layout=");
            sb.append(this.layout);
        }
        if (this.transform != null) {
            sb.append(", transform=");
            sb.append(this.transform);
        }
        if (this.clipPath != null) {
            sb.append(", clipPath=");
            sb.append(this.clipPath);
        }
        if (!this.shapes.isEmpty()) {
            sb.append(", shapes=");
            sb.append(this.shapes);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "FrameEntity{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
