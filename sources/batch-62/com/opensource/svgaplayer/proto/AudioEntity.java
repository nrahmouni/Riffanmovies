package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okio.ByteString;
import rb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class AudioEntity extends Message<AudioEntity, a> {
    public static final String DEFAULT_AUDIOKEY = "";
    private static final long serialVersionUID = 0;
    public final String audioKey;
    public final Integer endFrame;
    public final Integer startFrame;
    public final Integer startTime;
    public final Integer totalTime;
    public static final ProtoAdapter<AudioEntity> ADAPTER = new b();
    public static final Integer DEFAULT_STARTFRAME = 0;
    public static final Integer DEFAULT_ENDFRAME = 0;
    public static final Integer DEFAULT_STARTTIME = 0;
    public static final Integer DEFAULT_TOTALTIME = 0;

    public static final class a extends Message.a<AudioEntity, a> {
        public String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f28e;
        public Integer f;
        public Integer g;
        public Integer h;

        public a g(String str) {
            this.d = str;
            return this;
        }

        @Override // com.squareup.wire.Message.a
        /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
        public AudioEntity c() {
            return new AudioEntity(this.d, this.f28e, this.f, this.g, this.h, super.d());
        }

        public a i(Integer num) {
            this.f = num;
            return this;
        }

        public a j(Integer num) {
            this.f28e = num;
            return this;
        }

        public a k(Integer num) {
            this.g = num;
            return this;
        }

        public a l(Integer num) {
            this.h = num;
            return this;
        }
    }

    public static final class b extends ProtoAdapter<AudioEntity> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioEntity.class);
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public AudioEntity e(rb.b bVar) throws IOException {
            a aVar = new a();
            long jC = bVar.c();
            while (true) {
                int iF = bVar.f();
                if (iF == -1) {
                    bVar.d(jC);
                    return aVar.c();
                }
                if (iF == 1) {
                    aVar.g((String) ProtoAdapter.q.e(bVar));
                } else if (iF == 2) {
                    aVar.j((Integer) ProtoAdapter.e.e(bVar));
                } else if (iF == 3) {
                    aVar.i((Integer) ProtoAdapter.e.e(bVar));
                } else if (iF == 4) {
                    aVar.k((Integer) ProtoAdapter.e.e(bVar));
                } else if (iF != 5) {
                    FieldEncoding fieldEncodingG = bVar.g();
                    aVar.a(iF, fieldEncodingG, fieldEncodingG.rawProtoAdapter().e(bVar));
                } else {
                    aVar.l((Integer) ProtoAdapter.e.e(bVar));
                }
            }
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void i(c cVar, AudioEntity audioEntity) throws IOException {
            String str = audioEntity.audioKey;
            if (str != null) {
                ProtoAdapter.q.k(cVar, 1, str);
            }
            Integer num = audioEntity.startFrame;
            if (num != null) {
                ProtoAdapter.e.k(cVar, 2, num);
            }
            Integer num2 = audioEntity.endFrame;
            if (num2 != null) {
                ProtoAdapter.e.k(cVar, 3, num2);
            }
            Integer num3 = audioEntity.startTime;
            if (num3 != null) {
                ProtoAdapter.e.k(cVar, 4, num3);
            }
            Integer num4 = audioEntity.totalTime;
            if (num4 != null) {
                ProtoAdapter.e.k(cVar, 5, num4);
            }
            cVar.k(audioEntity.unknownFields());
        }

        /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
        public int l(AudioEntity audioEntity) {
            String str = audioEntity.audioKey;
            int iM = str != null ? ProtoAdapter.q.m(1, str) : 0;
            Integer num = audioEntity.startFrame;
            int iM2 = iM + (num != null ? ProtoAdapter.e.m(2, num) : 0);
            Integer num2 = audioEntity.endFrame;
            int iM3 = iM2 + (num2 != null ? ProtoAdapter.e.m(3, num2) : 0);
            Integer num3 = audioEntity.startTime;
            int iM4 = iM3 + (num3 != null ? ProtoAdapter.e.m(4, num3) : 0);
            Integer num4 = audioEntity.totalTime;
            return iM4 + (num4 != null ? ProtoAdapter.e.m(5, num4) : 0) + audioEntity.unknownFields().size();
        }
    }

    public AudioEntity(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this(str, num, num2, num3, num4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioEntity)) {
            return false;
        }
        AudioEntity audioEntity = (AudioEntity) obj;
        return unknownFields().equals(audioEntity.unknownFields()) && com.squareup.wire.internal.a.d(this.audioKey, audioEntity.audioKey) && com.squareup.wire.internal.a.d(this.startFrame, audioEntity.startFrame) && com.squareup.wire.internal.a.d(this.endFrame, audioEntity.endFrame) && com.squareup.wire.internal.a.d(this.startTime, audioEntity.startTime) && com.squareup.wire.internal.a.d(this.totalTime, audioEntity.totalTime);
    }

    public AudioEntity(String str, Integer num, Integer num2, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.audioKey = str;
        this.startFrame = num;
        this.endFrame = num2;
        this.startTime = num3;
        this.totalTime = num4;
    }

    public int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        String str = this.audioKey;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        Integer num = this.startFrame;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.endFrame;
        int iHashCode4 = (iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 37;
        Integer num3 = this.startTime;
        int iHashCode5 = (iHashCode4 + (num3 != null ? num3.hashCode() : 0)) * 37;
        Integer num4 = this.totalTime;
        int iHashCode6 = iHashCode5 + (num4 != null ? num4.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public a newBuilder() {
        a aVar = new a();
        aVar.d = this.audioKey;
        aVar.f28e = this.startFrame;
        aVar.f = this.endFrame;
        aVar.g = this.startTime;
        aVar.h = this.totalTime;
        aVar.b(unknownFields());
        return aVar;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.audioKey != null) {
            sb.append(", audioKey=");
            sb.append(this.audioKey);
        }
        if (this.startFrame != null) {
            sb.append(", startFrame=");
            sb.append(this.startFrame);
        }
        if (this.endFrame != null) {
            sb.append(", endFrame=");
            sb.append(this.endFrame);
        }
        if (this.startTime != null) {
            sb.append(", startTime=");
            sb.append(this.startTime);
        }
        if (this.totalTime != null) {
            sb.append(", totalTime=");
            sb.append(this.totalTime);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "AudioEntity{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
