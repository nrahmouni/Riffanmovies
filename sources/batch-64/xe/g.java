package xe;

import io.bidmachine.media3.common.util.ParsableByteArray;

/* JADX INFO: compiled from: StreamNameChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g implements a {
    public final String name;

    @Override // xe.a
    public int getType() {
        return 1852994675;
    }

    public static g parseFrom(ParsableByteArray parsableByteArray) {
        return new g(parsableByteArray.readString(parsableByteArray.bytesLeft()));
    }

    private g(String str) {
        this.name = str;
    }
}
