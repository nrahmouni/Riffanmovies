package bb;

import com.opensource.svgaplayer.proto.AudioEntity;
import wh.p;

/* JADX INFO: compiled from: SVGAAudioEntity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public final String a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11c;
    public final int d;
    public final int e;
    public Integer f;
    public Integer g;

    public a(AudioEntity audioEntity) {
        p.h(audioEntity, "audioItem");
        this.a = audioEntity.audioKey;
        Integer num = audioEntity.startFrame;
        this.b = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.endFrame;
        this.f11c = num2 != null ? num2.intValue() : 0;
        Integer num3 = audioEntity.startTime;
        this.d = num3 != null ? num3.intValue() : 0;
        Integer num4 = audioEntity.totalTime;
        this.e = num4 != null ? num4.intValue() : 0;
    }

    public final int a() {
        return this.f11c;
    }

    public final Integer b() {
        return this.g;
    }

    public final Integer c() {
        return this.f;
    }

    public final int d() {
        return this.b;
    }

    public final void e(Integer num) {
        this.g = num;
    }

    public final void f(Integer num) {
        this.f = num;
    }
}
