package io.bidmachine.media3.common;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class y1 implements SimpleBasePlayer.PositionSupplier {
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;
    public final /* synthetic */ float c;

    public /* synthetic */ y1(long j2, long j4, float f) {
        this.a = j2;
        this.b = j4;
        this.c = f;
    }

    public final long get() {
        return SimpleBasePlayer.PositionSupplier.b(this.a, this.b, this.c);
    }
}
